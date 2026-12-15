package com.svi.repository;

public interface PlayerRepository {

    /** Adds the game id to the player's file only if it is not there yet. */
    void addGameIfAbsent(String playerid, String gameid);
}