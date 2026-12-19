package com.svi.repository;

import java.util.List;

public interface PlayerRepository {

    void addGameIfAbsent(String playerid, String gameid);

    List<String> findGameIds(String playerid);

    boolean playerExists(String playerid);

    String findPlayerName(String playerid);
}
