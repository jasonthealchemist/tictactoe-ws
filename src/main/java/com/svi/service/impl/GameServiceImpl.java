package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameIdResponse;
import com.svi.dto.response.GameMoveResponse;
import com.svi.dto.response.ListResponse;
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

    protected GameServiceImpl() { // required by CDI for the @ApplicationScoped proxy
        this.gameRepository = null;
        this.playerRepository = null;
    }

    @Inject
    public GameServiceImpl(GameRepository gameRepository, PlayerRepository playerRepository) {
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
    }

    @Override
    public ApiResponse saveMove(SaveMoveRequest request) {
        GameMove move = new GameMove(
                request.getGameid().toLowerCase(),
                request.getPlayerid().toLowerCase(),
                request.getPlayerName() == null ? "" : request.getPlayerName().trim(),
                request.getSymbol(),
                request.getLocation(),
                request.getDatesave(),
                request.getRoom() == null ? "" : request.getRoom().trim());

        playerRepository.addGameIfAbsent(move.getPlayerid(), move.getGameid()); // <playerid>.txt
        gameRepository.saveMove(move);                                          // <gameid>.txt

        return new ApiResponse(ErrorMessages.RECORD_SAVED);
    }

    @Override
    public ListResponse<GameMoveResponse> getGame(String gameid) {
        IdValidator.requireValid(gameid);
        List<GameMove> moves = new ArrayList<>(gameRepository.findMoves(gameid));
        moves.sort(Comparator.comparing(GameMove::getDatesave)); // ascending; stable for equal times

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
            list.add(new GameIdResponse(gameid));
        }
        return new ListResponse<>(list, ErrorMessages.RECORDS_FOUND);
    }
}
