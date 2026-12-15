package com.svi.repository;

import com.svi.model.GameMove;

public interface GameRepository {

    void saveMove(GameMove move);
}