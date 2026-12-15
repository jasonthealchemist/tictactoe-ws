package com.svi.service.impl;

import com.svi.dto.request.UpdatePlayerRequest;
import com.svi.dto.response.PlayerResponse;
import com.svi.dto.response.UpdatePlayerResponse;
import com.svi.service.PlayerService;

import javax.enterprise.context.ApplicationScoped;
import javax.servlet.ServletContext;
import javax.ws.rs.core.Context;

@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {



    @Override
    public PlayerResponse getPlayer(String playerName) {
        String logicName =  "This is the playerName = " + playerName;

        return new PlayerResponse(logicName);
    }

    @Override
    public UpdatePlayerResponse updatePlayer(UpdatePlayerRequest updatePlayerRequest) {

        String originalName = "Original Name: " + updatePlayerRequest.getPlayerName();
        String updatedName = "Updated Name: updatedName";

        return new UpdatePlayerResponse(originalName, updatedName);
    }
}
