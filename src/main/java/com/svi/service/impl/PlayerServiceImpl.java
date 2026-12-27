package com.svi.service.impl;

import com.svi.enums.SuccessMessage;
import com.svi.dto.response.GameSummaryResponse;
import com.svi.dto.response.ListResponse;
import com.svi.dto.response.MetadataResponse;
import com.svi.exceptions.RecordNotFoundException;
import com.svi.mapper.GameMapper;
import com.svi.model.GameMove;
import com.svi.repository.GameRepository;
import com.svi.repository.PlayerRepository;
import com.svi.service.PlayerService;
import com.svi.utils.IdValidator;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;
    private final GameRepository gameRepository;

    protected PlayerServiceImpl() {
        this.playerRepository = null;
        this.gameRepository = null;
    }

    @Inject
    public PlayerServiceImpl(PlayerRepository playerRepository, GameRepository gameRepository) {
        this.playerRepository = playerRepository;
        this.gameRepository = gameRepository;
    }

    @Override
    public ListResponse<GameSummaryResponse> getGames(String playerid, int page, int size) {
        IdValidator.requireValid(playerid);
        List<String> gameIds = playerRepository.findGameIds(playerid);
        int total = gameIds.size();
        int effectiveSize = size <= 0 ? total : size;
        int totalPages = effectiveSize == 0 ? 0 : (total + effectiveSize - 1) / effectiveSize;
        long from = (long) (page - 1) * effectiveSize;

        List<GameSummaryResponse> list = new ArrayList<>();
        for (int i = 0; i < effectiveSize; i++) {
            long index = total - 1 - (from + i);
            if (index < 0) {
                break;
            }
            list.add(summarize(gameIds.get((int) index), (int) index + 1, playerid));
        }

        MetadataResponse metadata = new MetadataResponse(page, effectiveSize, total, totalPages);
        return new ListResponse<>(list, metadata, SuccessMessage.RECORDS_FOUND.getMessage());
    }

    private GameSummaryResponse summarize(String gameid, int gameNumber, String selectedPlayerId) {
        try {
            List<GameMove> moves = gameRepository.findMoves(gameid);
            for (GameMove move : moves) {
                move.setPlayerName(playerRepository.findPlayerName(move.getPlayerid()));
            }
            GameSummaryResponse summary = GameMapper.toSummary(gameid, gameNumber, moves);
            String ownSymbol = moves.stream().filter(m -> m.getPlayerid().equalsIgnoreCase(selectedPlayerId))
                    .map(m -> m.getSymbol().name()).findFirst().orElse("");
            String opponentSymbol = "X".equals(ownSymbol) ? "O" : "X";
            String opponentName = moves.stream().filter(m -> m.getSymbol().name().equals(opponentSymbol))
                    .map(GameMove::getPlayerName).findFirst().orElse("—");
            summary.setOpponent(opponentName);
            String winner = winnerOf(moves);
            summary.setResult(winner == null ? "INCOMPLETE" : winner.isEmpty() ? "DRAW"
                    : winner.equals(ownSymbol) ? "WIN VS " + opponentName : "LOST TO " + opponentName);
            return summary;
        } catch (RecordNotFoundException e) {
            GameSummaryResponse s = new GameSummaryResponse();
            s.setGameid(gameid);
            s.setGameNumber(gameNumber);
            return s;
        }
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
}
