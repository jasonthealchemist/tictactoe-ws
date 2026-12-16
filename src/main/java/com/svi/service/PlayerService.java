package com.svi.service;

import com.svi.dto.response.GameSummaryResponse;
import com.svi.dto.response.ListResponse;

public interface PlayerService {

    /** @param size page size, or 0 to return all of the player's games */
    ListResponse<GameSummaryResponse> getGames(String playerid, int page, int size);
}
