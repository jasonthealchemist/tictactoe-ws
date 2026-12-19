package com.svi.dto.response;

public class PlayerOptionResponse {

    private String playerid;
    private String playerName;

    public PlayerOptionResponse() {
    }

    public PlayerOptionResponse(String playerid, String playerName) {
        this.playerid = playerid;
        this.playerName = playerName;
    }

    public String getPlayerid() {
        return playerid;
    }

    public void setPlayerid(String playerid) {
        this.playerid = playerid;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
}
