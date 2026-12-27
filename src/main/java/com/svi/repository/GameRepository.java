package com.svi.repository;

import com.svi.model.GameMove;

import java.util.List;

public interface GameRepository {

    void saveMove(GameMove move);

    List<GameMove> findMoves(String gameid);

    List<String> findAllGameIds();

    boolean gameExists(String gameid);
}
