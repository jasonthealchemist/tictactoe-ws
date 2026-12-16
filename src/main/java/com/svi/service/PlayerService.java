package com.svi.service;

import com.svi.dto.response.GameSummaryResponse;
import com.svi.dto.response.ListResponse;

public interface PlayerService {

    ListResponse<GameSummaryResponse> getGames(String playerid, int page, int size);
}
