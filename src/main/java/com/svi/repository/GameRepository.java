package com.svi.repository;

import com.svi.model.GameMove;

import java.util.List;

public interface GameRepository {

    void saveMove(GameMove move);

    /** @throws com.svi.exceptions.RecordNotFoundException when <gameid>.txt does not exist */
    List<GameMove> findMoves(String gameid);
}