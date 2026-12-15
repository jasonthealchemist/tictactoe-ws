package com.svi.service;

import com.svi.dto.request.UpdatePlayerRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.PlayerResponse;
import com.svi.dto.response.UpdatePlayerResponse;

import java.util.List;

public interface PlayerService {

    PlayerResponse getPlayer(String playerName);

    UpdatePlayerResponse updatePlayer(UpdatePlayerRequest updatePlayerRequest);

}
