package com.svi.dto.response;

public class PlayerResponse {

    private String playerName;

    public PlayerResponse(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
}
