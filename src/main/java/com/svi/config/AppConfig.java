package com.svi.config;

import javax.enterprise.context.ApplicationScoped;
import java.nio.file.Path;

@ApplicationScoped
public class AppConfig {

    private volatile Path recordsPath;

    public Path getRecordsPath() {
        return recordsPath;
    }

    public void setRecordsPath(Path recordsPath) {
        this.recordsPath = recordsPath;
    }
}