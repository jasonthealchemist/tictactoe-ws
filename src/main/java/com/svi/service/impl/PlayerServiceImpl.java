package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
import com.svi.dto.response.GameIdResponse;
import com.svi.dto.response.ListResponse;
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

    protected PlayerServiceImpl() { // required by CDI for the @ApplicationScoped proxy
        this.playerRepository = null;
    }

    @Inject
    public PlayerServiceImpl(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public ListResponse<GameIdResponse> getGames(String playerid) {
        IdValidator.requireValid(playerid);
        List<String> gameIds = playerRepository.findGameIds(playerid); // 404 if no player file

        List<GameIdResponse> list = new ArrayList<>();
        for (String gameid : gameIds) {
            list.add(new GameIdResponse(gameid));
        }
        return new ListResponse<>(list, ErrorMessages.RECORDS_FOUND);
    }
}
