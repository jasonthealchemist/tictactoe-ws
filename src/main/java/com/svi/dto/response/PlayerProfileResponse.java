package com.svi.dto.response;

public class PlayerProfileResponse {
    private String playerid;
    private String name;

    public PlayerProfileResponse() {
    }

    public PlayerProfileResponse(String playerid, String name) {
        this.playerid = playerid;
        this.name = name;
    }

    public String getPlayerid() {
        return playerid;
    }

    public String getName() {
        return name;
    }
}
