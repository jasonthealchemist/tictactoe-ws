package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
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
                request.getPlayerName().trim(),
                request.getSymbol(),
                request.getLocation(),
                request.getDatesave());

        validateIdsDoNotCollide(move);
        validateCellIsFree(move);

        playerRepository.addGameIfAbsent(move.getPlayerid(), move.getGameid());
        gameRepository.saveMove(move);

        return new ApiResponse(ErrorMessages.RECORD_SAVED);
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
                throw new InvalidRequestException(ErrorMessages.RECORD_NOT_SAVED);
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
            list.add(GameMapper.toMoveResponse(move));
        }
        return new ListResponse<>(list, ErrorMessages.RECORDS_FOUND);
    }

    @Override
    public ListResponse<GameIdResponse> getAllGames() {
        List<GameIdResponse> list = new ArrayList<>();
        for (String gameid : gameRepository.findAllGameIds()) {
            GameIdResponse game = new GameIdResponse(gameid);
            List<PlayerOptionResponse> players = new ArrayList<>();
            for (GameMove move : gameRepository.findMoves(gameid)) {
                boolean alreadyAdded = players.stream()
                        .anyMatch(player -> player.getPlayerid().equals(move.getPlayerid()));
                if (!alreadyAdded) {
                    players.add(new PlayerOptionResponse(move.getPlayerid(), move.getPlayerName()));
                }
            }
            game.setPlayers(players);
            list.add(game);
        }
        return new ListResponse<>(list, ErrorMessages.RECORDS_FOUND);
    }

    private void validateIdsDoNotCollide(GameMove move) {
        String gameid = move.getGameid();
        String playerid = move.getPlayerid();

        if (gameid.equals(playerid)
                || gameRepository.gameExists(playerid)
                || playerRepository.playerExists(gameid)) {
            throw new InvalidRequestException(ErrorMessages.RECORD_NOT_SAVED);
        }
    }
}
