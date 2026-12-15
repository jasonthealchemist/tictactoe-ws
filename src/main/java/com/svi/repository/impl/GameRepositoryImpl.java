package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.model.GameMove;
import com.svi.repository.GameRepository;
import com.svi.utils.RecordFiles;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.nio.file.Path;

@ApplicationScoped
public class GameRepositoryImpl implements GameRepository {

    @Inject
    private AppConfig appConfig;

    @Override
    public synchronized void saveMove(GameMove move) {
        Path file = RecordFiles.resolve(appConfig.getRecordsPath(), move.getGameid());
        // gameid,playerid,playerName,symbol,location,datesave
        String line = String.join(",",
                move.getGameid(),
                move.getPlayerid(),
                move.getPlayerName(),
                move.getSymbol().name(),
                String.valueOf(move.getLocation()),
                move.getDatesave());
        RecordFiles.appendLine(file, line);
    }
}