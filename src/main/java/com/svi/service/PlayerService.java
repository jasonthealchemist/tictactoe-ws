package com.svi.service;

import com.svi.dto.response.GameIdResponse;
import com.svi.dto.response.ListResponse;

public interface PlayerService {

    ListResponse<GameIdResponse> getGames(String playerid);
}
