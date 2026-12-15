package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.model.GameMove;
import com.svi.repository.GameRepository;
import com.svi.repository.PlayerRepository;
import com.svi.service.GameService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

@ApplicationScoped
public class GameServiceImpl implements GameService {

    @Inject
    private GameRepository gameRepository;

    @Inject
    private PlayerRepository playerRepository;

    @Override
    public ApiResponse saveMove(SaveMoveRequest request) {
        GameMove move = new GameMove(
                request.getGameid(),
                request.getPlayerid(),
                request.getPlayerName().trim(),
                request.getSymbol(),
                request.getLocation(),
                request.getDatesave());

        playerRepository.addGameIfAbsent(move.getPlayerid(), move.getGameid()); // <playerid>.txt
        gameRepository.saveMove(move);                                          // <gameid>.txt

        return new ApiResponse(ErrorMessages.RECORD_SAVED);
    }
}