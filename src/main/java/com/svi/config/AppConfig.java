package com.svi.config;

import javax.enterprise.context.ApplicationScoped;
import java.nio.file.Path;

@ApplicationScoped
public class AppConfig {

    private volatile Path recordsPath;
    private volatile String gameHistoryPath;
    private volatile Long startupTime;

    public Path getRecordsPath() {
        return recordsPath;
    }

    public void setRecordsPath(Path recordsPath) {
        this.recordsPath = recordsPath;
    }

    public String getGameHistoryPath() {
        return gameHistoryPath;
    }

    public void setGameHistoryPath(String gameHistoryPath) {
        this.gameHistoryPath = gameHistoryPath;
    }

    public Long getStartupTime() {
        return startupTime;
    }

    public void setStartupTime(Long startupTime) {
        this.startupTime = startupTime;
    }
}
