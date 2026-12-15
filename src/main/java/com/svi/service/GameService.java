package com.svi.service;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;

public interface GameService {

    ApiResponse saveMove(SaveMoveRequest request);
}