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
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import com.svi.exceptions.StorageException;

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

    @Override
    public synchronized String findPlayerName(String playerid) {
        Path profile = appConfig.getRecordsPath().resolve(playerid + ".profile");
        if (!RecordFiles.exists(profile)) {
            return "Player";
        }
        try {
            List<String> lines = java.nio.file.Files.readAllLines(profile, StandardCharsets.UTF_8);
            return lines.isEmpty() || lines.get(0).trim().isEmpty() ? "Player" : lines.get(0).trim();
        } catch (IOException e) {
            throw new StorageException("Could not read player profile " + profile, e);
        }
    }
}
