package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.enums.Symbol;
import com.svi.model.GameMove;
import com.svi.repository.GameRepository;
import com.svi.utils.RecordFiles;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
public class GameRepositoryImpl implements GameRepository {

    private static final Logger LOGGER = Logger.getLogger(GameRepositoryImpl.class.getName());

    private AppConfig appConfig;

    protected GameRepositoryImpl() { // required by CDI for the @ApplicationScoped proxy
    }

    @Inject
    public GameRepositoryImpl(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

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

    @Override
    public synchronized List<GameMove> findMoves(String gameid) {
        Path file = RecordFiles.resolve(appConfig.getRecordsPath(), gameid);
        List<GameMove> moves = new ArrayList<>();
        for (String line : RecordFiles.readLines(file)) {
            if (line.trim().isEmpty()) {
                continue;
            }
            GameMove move = parse(line);
            if (move == null) {
                LOGGER.warning("Skipping malformed line in " + file + ": " + line);
                continue;
            }
            moves.add(move);
        }
        return moves;
    }

    private GameMove parse(String line) {
        String[] p = line.split(",", -1);
        if (p.length != 6) {
            return null;
        }
        try {
            return new GameMove(p[0].trim(), p[1].trim(), p[2].trim(),
                    Symbol.valueOf(p[3].trim()), Integer.parseInt(p[4].trim()), p[5].trim());
        } catch (IllegalArgumentException e) { // bad symbol or number
            return null;
        }
    }
}