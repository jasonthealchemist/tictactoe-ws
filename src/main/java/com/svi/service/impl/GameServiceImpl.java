package com.svi.service.impl;

import com.svi.enums.ErrorMessage;
import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameIdResponse;
import com.svi.dto.response.GameMoveResponse;
import com.svi.dto.response.ListResponse;
import com.svi.dto.response.PlayerOptionResponse;
import com.svi.exceptions.InvalidRequestException;
import com.svi.exceptions.RecordNotFoundException;
import com.svi.mapper.GameMapper;
import com.svi.model.GameMove;
import com.svi.repository.GameRepository;
import com.svi.repository.PlayerRepository;
import com.svi.service.GameService;
import com.svi.utils.IdValidator;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@ApplicationScoped
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;

    protected GameServiceImpl() {
        this.gameRepository = null;
        this.playerRepository = null;
    }

    @Inject
    public GameServiceImpl(GameRepository gameRepository, PlayerRepository playerRepository) {
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
    }

    @Override
    public synchronized ApiResponse saveMove(SaveMoveRequest request) {
        GameMove move = new GameMove(
                request.getGameid().toLowerCase(),
                request.getPlayerid().toLowerCase(),
                "",
                request.getSymbol(),
                request.getLocation(),
                request.getDatesave());

        validateIdsDoNotCollide(move);
        validateCellIsFree(move);

        playerRepository.addGameIfAbsent(move.getPlayerid(), move.getGameid());
        gameRepository.saveMove(move);

        return new ApiResponse(SuccessMessage.RECORD_SAVED.getMessage());
    }

    private void validateCellIsFree(GameMove move) {
        List<GameMove> moves;

        try {
            moves = gameRepository.findMoves(move.getGameid());
        } catch (RecordNotFoundException e) {
            return;
        }

        for (GameMove saved : moves) {
            if (saved.getLocation() == move.getLocation()) {
                throw new InvalidRequestException(ErrorMessage.RECORD_NOT_SAVED.getMessage());
            }
        }
    }

    @Override
    public ListResponse<GameMoveResponse> getGame(String gameid) {
        IdValidator.requireValid(gameid);
        List<GameMove> moves = new ArrayList<>(gameRepository.findMoves(gameid));
        moves.sort(Comparator.comparing(GameMove::getDatesave));

        List<GameMoveResponse> list = new ArrayList<>();
        for (GameMove move : moves) {
            move.setPlayerName(playerName(move));
            list.add(GameMapper.toMoveResponse(move));
        }
        return new ListResponse<>(list, SuccessMessage.RECORDS_FOUND.getMessage());
    }

    @Override
    public ListResponse<GameIdResponse> getAllGames() {
        List<GameIdResponse> list = new ArrayList<>();
        for (String gameid : gameRepository.findAllGameIds()) {
            GameIdResponse game = new GameIdResponse(gameid);
            List<GameMove> moves = new ArrayList<>(gameRepository.findMoves(gameid));
            moves.sort(Comparator.comparing(GameMove::getDatesave));
            List<PlayerOptionResponse> players = new ArrayList<>();
            for (GameMove move : moves) {
                String name = playerName(move);
                boolean alreadyAdded = players.stream()
                        .anyMatch(player -> player.getPlayerid().equals(move.getPlayerid()));
                if (!alreadyAdded) {
                    players.add(new PlayerOptionResponse(move.getPlayerid(), name));
                }
                if ("X".equals(move.getSymbol().name()) && game.getPlayerX() == null) {
                    game.setPlayerX(name);
                }
                if ("O".equals(move.getSymbol().name()) && game.getPlayerO() == null) {
                    game.setPlayerO(name);
                }
            }
            game.setPlayers(players);
            game.setTotalMoves(moves.size());
            if (!moves.isEmpty()) {
                game.setDatestart(moves.get(0).getDatesave());
            }
            String winner = winnerOf(moves);
            game.setResult(winner == null ? "INCOMPLETE" : winner.isEmpty() ? "DRAW" : winner + " WON");
            list.add(game);
        }
        return new ListResponse<>(list, SuccessMessage.RECORDS_FOUND.getMessage());
    }

    private String playerName(GameMove move) {
        String name = playerRepository.findPlayerName(move.getPlayerid());
        return "Player".equals(name) ? "Player " + move.getSymbol().name() : name;
    }

    private String winnerOf(List<GameMove> moves) {
        String[] board = new String[9];
        for (GameMove move : moves) {
            board[move.getLocation()] = move.getSymbol().name();
        }
        int[][] lines = {
                {0, 1, 2},
                {3, 4, 5},
                {6, 7, 8},
                {0, 3, 6},
                {1, 4, 7},
                {2, 5, 8},
                {0, 4, 8},
                {2, 4, 6}
        };
        for (int[] line : lines) {
            if (board[line[0]] != null
                    && board[line[0]].equals(board[line[1]])
                    && board[line[1]].equals(board[line[2]])) {
                return board[line[0]];
            }
        }
        for (String cell : board) {
            if (cell == null) {
                return null;
            }
        }
        return "";
    }

    private void validateIdsDoNotCollide(GameMove move) {
        String gameid = move.getGameid();
        String playerid = move.getPlayerid();

        if (gameid.equals(playerid)
                || gameRepository.gameExists(playerid)
                || playerRepository.playerExists(gameid)) {
            throw new InvalidRequestException(ErrorMessage.RECORD_NOT_SAVED.getMessage());
        }
    }
}
