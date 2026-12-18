package com.svi.dto.response;

import java.util.ArrayList;
import java.util.List;

public class GameIdResponse {

    private String gameid;
    private List<PlayerOptionResponse> players = new ArrayList<>();

    public GameIdResponse() {
    }

    public GameIdResponse(String gameid) {
        this.gameid = gameid;
    }

    public String getGameid() { return gameid; }
    public void setGameid(String gameid) { this.gameid = gameid; }

    public List<PlayerOptionResponse> getPlayers() { return players; }
    public void setPlayers(List<PlayerOptionResponse> players) { this.players = players; }
}
