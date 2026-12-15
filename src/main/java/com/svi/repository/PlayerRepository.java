package com.svi.repository;

import java.util.List;

public interface PlayerRepository {

    /** Adds the game id to the player's file only if it is not there yet. */
    void addGameIfAbsent(String playerid, String gameid);

    /** @throws com.svi.exceptions.RecordNotFoundException when <playerid>.txt does not exist */
    List<String> findGameIds(String playerid);
}