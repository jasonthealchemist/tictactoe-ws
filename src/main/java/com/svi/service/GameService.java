package com.svi.service;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameIdResponse;
import com.svi.dto.response.GameMoveResponse;
import com.svi.dto.response.ListResponse;

public interface GameService {

    ApiResponse saveMove(SaveMoveRequest request);

    ListResponse<GameMoveResponse> getGame(String gameid);

    ListResponse<GameIdResponse> getAllGames();
}
