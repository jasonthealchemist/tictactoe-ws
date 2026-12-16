package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.enums.Symbol;
import com.svi.exceptions.StorageException;
import com.svi.model.GameMove;
import com.svi.repository.GameRepository;
import com.svi.utils.RecordFiles;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
public class GameRepositoryImpl implements GameRepository {

    private static final Logger LOGGER = Logger.getLogger(GameRepositoryImpl.class.getName());

    private final AppConfig appConfig;

    protected GameRepositoryImpl() { // required by CDI for the @ApplicationScoped proxy
        this.appConfig = null;
    }

    @Inject
    public GameRepositoryImpl(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    @Override
    public synchronized void saveMove(GameMove move) {
        Path file = RecordFiles.resolve(appConfig.getRecordsPath(), move.getGameid());
        // gameid,playerid,playerName,symbol,location,datesave,room
        String line = String.join(",",
                move.getGameid(),
                move.getPlayerid(),
                move.getPlayerName(),
                move.getSymbol().name(),
                String.valueOf(move.getLocation()),
                move.getDatesave(),
                move.getRoom());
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

    @Override
    public synchronized List<String> findAllGameIds() {
        Path folder = appConfig.getRecordsPath();
        List<String> ids = new ArrayList<>();

        if (folder == null || !Files.isDirectory(folder)) {
            return ids;
        }
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folder, "*.txt")) {
            for (Path file : stream) {
                if (isGameFile(file)) {
                    String name = file.getFileName().toString();
                    ids.add(name.substring(0, name.length() - ".txt".length()));
                }
            }
        } catch (IOException e) {
            throw new StorageException("Could not list " + folder, e);
        }
        Collections.sort(ids);
        return ids;
    }

    // A game file's first line is a comma-delimited move; a player file's lines are bare gameids.
    private boolean isGameFile(Path file) {
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    return line.contains(",");
                }
            }
        } catch (IOException e) {
            throw new StorageException("Could not read " + file, e);
        }
        return false;
    }

    private GameMove parse(String line) {
        String[] p = line.split(",", -1);
        try {
            if (p.length == 7) {
                // gameid,playerid,playerName,symbol,location,datesave,room
                return new GameMove(p[0].trim(), p[1].trim(), p[2].trim(),
                        Symbol.valueOf(p[3].trim()), Integer.parseInt(p[4].trim()), p[5].trim(), p[6].trim());
            }
            if (p.length == 6) {
                // gameid,playerid,playerName,symbol,location,datesave (no room)
                return new GameMove(p[0].trim(), p[1].trim(), p[2].trim(),
                        Symbol.valueOf(p[3].trim()), Integer.parseInt(p[4].trim()), p[5].trim(), "");
            }
            if (p.length == 5) {
                // gameid,playerid,symbol,location,datesave (spec format without playerName)
                return new GameMove(p[0].trim(), p[1].trim(), "",
                        Symbol.valueOf(p[2].trim()), Integer.parseInt(p[3].trim()), p[4].trim(), "");
            }
            return null;
        } catch (IllegalArgumentException e) { // bad symbol or number
            return null;
        }
    }
}