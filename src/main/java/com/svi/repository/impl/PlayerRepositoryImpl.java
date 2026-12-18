package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.exceptions.RecordNotFoundException;
import com.svi.repository.PlayerRepository;
import com.svi.utils.RecordFiles;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PlayerRepositoryImpl implements PlayerRepository {

    private final AppConfig appConfig;

    protected PlayerRepositoryImpl() {
        this.appConfig = null;
    }

    @Inject
    public PlayerRepositoryImpl(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    @Override
    public synchronized void addGameIfAbsent(String playerid, String gameid) {
        Path file = RecordFiles.resolve(appConfig.getRecordsPath(), playerid);
        try {
            for (String id : findGameIds(playerid)) {
                if (id.equals(gameid)) {
                    return;
                }
            }
        } catch (RecordNotFoundException e) {
        }
        RecordFiles.appendLine(file, gameid);
    }

    @Override
    public synchronized List<String> findGameIds(String playerid) {
        Path file = RecordFiles.resolve(appConfig.getRecordsPath(), playerid);
        List<String> ids = new ArrayList<>();
        for (String line : RecordFiles.readLines(file)) {
            String id = line.trim();
            if (!id.isEmpty()) {
                ids.add(id);
            }
        }
        return ids;
    }

    @Override
    public synchronized boolean playerExists(String playerid) {
        Path file = RecordFiles.resolve(appConfig.getRecordsPath(), playerid);
        return RecordFiles.exists(file) && !RecordFiles.isGameFile(file);
    }
}