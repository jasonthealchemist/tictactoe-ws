package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.exceptions.StorageException;
import com.svi.repository.PlayerRepository;
import com.svi.utils.RecordFiles;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@ApplicationScoped
public class PlayerRepositoryImpl implements PlayerRepository {

    @Inject
    private AppConfig appConfig;

    @Override
    public synchronized void addGameIfAbsent(String playerid, String gameid) {
        Path file = RecordFiles.resolve(appConfig.getRecordsPath(), playerid);
        try {
            if (Files.exists(file)) {
                for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                    if (line.trim().equals(gameid)) {
                        return; // already listed, every move of the game hits this path
                    }
                }
            }
        } catch (IOException e) {
            throw new StorageException("Could not read " + file);
        }
        RecordFiles.appendLine(file, gameid);
    }
}