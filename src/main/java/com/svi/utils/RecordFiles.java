package com.svi.utils;

import com.svi.enums.ErrorMessage;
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

    private static final String FIELD_SEPARATOR = ",";

    private RecordFiles() {
    }

    public static boolean exists(Path file) {
        return Files.isRegularFile(file);
    }

    public static boolean isGameFile(Path file) {
        for (String line : readLines(file)) {
            if (!line.trim().isEmpty()) {
                return line.contains(FIELD_SEPARATOR);
            }
        }
        return false;
    }

    public static Path resolve(Path folder, String id) {
        Path file = folder.resolve(id + ".txt").normalize();
        if (!file.startsWith(folder)) {
            throw new InvalidRequestException(ErrorMessage.RECORD_NOT_SAVED.getMessage());
        }
        return file;
    }

    public static void appendLine(Path file, String line) {
        try {
            Files.createDirectories(file.getParent());
            Files.write(file, (line + "\n").getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new StorageException("Could not write " + file, e);
        }
    }

    public static List<String> readLines(Path file) {
        try {
            return Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (NoSuchFileException e) {
            throw new RecordNotFoundException(ErrorMessage.RECORD_NOT_FOUND.getMessage());
        } catch (IOException e) {
            throw new StorageException("Could not read " + file, e);
        }
    }
}
