package com.svi.dto.response;

import java.util.ArrayList;
import java.util.List;

public class GameIdResponse {

    private String gameid;
    private List<PlayerOptionResponse> players = new ArrayList<>();
    private String playerX;
    private String playerO;
    private String datestart;
    private Integer totalMoves;
    private String result;

    public GameIdResponse() {
    }

    public GameIdResponse(String gameid) {
        this.gameid = gameid;
    }

    public String getGameid() {
        return gameid;
    }

    public void setGameid(String gameid) {
        this.gameid = gameid;
    }

    public List<PlayerOptionResponse> getPlayers() {
        return players;
    }

    public void setPlayers(List<PlayerOptionResponse> players) {
        this.players = players;
    }

    public String getPlayerX() {
        return playerX;
    }

    public void setPlayerX(String playerX) {
        this.playerX = playerX;
    }

    public String getPlayerO() {
        return playerO;
    }

    public void setPlayerO(String playerO) {
        this.playerO = playerO;
    }

    public String getDatestart() {
        return datestart;
    }

    public void setDatestart(String datestart) {
        this.datestart = datestart;
    }

    public Integer getTotalMoves() {
        return totalMoves;
    }

    public void setTotalMoves(Integer totalMoves) {
        this.totalMoves = totalMoves;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}
