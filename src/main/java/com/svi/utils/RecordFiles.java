package com.svi.utils;

import com.svi.constant.ErrorMessages;
import com.svi.exceptions.InvalidRequestException;
import com.svi.exceptions.RecordNotFoundException;
import com.svi.exceptions.StorageException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public final class RecordFiles {

    private RecordFiles() {
    }

    /** Builds <folder>/<id>.txt and blocks path tricks like "../". */
    public static Path resolve(Path folder, String id) {
        Path file = folder.resolve(id + ".txt").normalize();
        if (!file.startsWith(folder)) {
            throw new InvalidRequestException(ErrorMessages.RECORD_NOT_SAVED);
        }
        return file;
    }

    /** Appends one line. Re-creates the folder and file if they were deleted while running. */
    public static void appendLine(Path file, String line) {
        try {
            Files.createDirectories(file.getParent());
            Files.write(file, (line + "\n").getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new StorageException("Could not write " + file, e);
        }
    }

    /** Reads all lines. A missing file (never created, or deleted while running) becomes a 404. */
    public static List<String> readLines(Path file) {
        try {
            return Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (NoSuchFileException e) {
            throw new RecordNotFoundException(ErrorMessages.RECORD_NOT_FOUND);
        } catch (IOException e) {
            throw new StorageException("Could not read " + file, e);
        }
    }
}