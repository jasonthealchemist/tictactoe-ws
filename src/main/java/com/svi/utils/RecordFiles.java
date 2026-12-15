package com.svi.utils;

import com.svi.exceptions.InvalidRequestException;
import com.svi.exceptions.StorageException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class RecordFiles {

    private RecordFiles() {
    }

    /** Builds <folder>/<id>.txt and blocks path tricks like "../". */
    public static Path resolve(Path folder, String id) {
        Path file = folder.resolve(id + ".txt").normalize();
        if (!file.startsWith(folder)) {
            throw new InvalidRequestException("Invalid id");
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
            throw new StorageException("Could not write " + file);
        }
    }
}