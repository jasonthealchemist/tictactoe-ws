package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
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

    protected PlayerServiceImpl() { // required by CDI for the @ApplicationScoped proxy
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
        List<String> gameIds = playerRepository.findGameIds(playerid); // 404 if no player file
        int total = gameIds.size();
        int effectiveSize = size <= 0 ? total : size; // 0 = return all games
        int totalPages = effectiveSize == 0 ? 0 : (total + effectiveSize - 1) / effectiveSize;
        long from = (long) (page - 1) * effectiveSize;

        // newest game first; gameNumber is the game's position in the player's file (1, 2, 3, ...)
        List<GameSummaryResponse> list = new ArrayList<>();
        for (int i = 0; i < effectiveSize; i++) {
            long index = total - 1 - (from + i);
            if (index < 0) {
                break;
            }
            list.add(summarize(gameIds.get((int) index), (int) index + 1));
        }

        MetadataResponse metadata = new MetadataResponse(page, effectiveSize, total, totalPages);
        return new ListResponse<>(list, metadata, ErrorMessages.RECORDS_FOUND);
    }

    private GameSummaryResponse summarize(String gameid, int gameNumber) {
        try {
            List<GameMove> moves = gameRepository.findMoves(gameid);
            return GameMapper.toSummary(gameid, gameNumber, moves);
        } catch (RecordNotFoundException e) {
            // the game file was deleted while the app was running: still list the game
            GameSummaryResponse s = new GameSummaryResponse();
            s.setGameid(gameid);
            s.setGameNumber(gameNumber);
            return s;
        }
    }
}
