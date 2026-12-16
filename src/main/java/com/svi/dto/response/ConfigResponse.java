package com.svi.dto.response;

public class ConfigResponse {

    private String gameHistoryPath;
    private String startupTime;

    public ConfigResponse() {
    }

    public ConfigResponse(String gameHistoryPath, String startupTime){
        this.gameHistoryPath = gameHistoryPath;
        this.startupTime = startupTime;
    }

    public String getGameHistoryPath(){
        return gameHistoryPath;
    }

    public void setGameHistoryPath(String gameHistoryPath){
        this.gameHistoryPath = gameHistoryPath;
    }

    public String getStartupTime() {
        return startupTime;
    }
    public void setStartupTime(String startupTime) {
        this.startupTime = startupTime;
    }
}
