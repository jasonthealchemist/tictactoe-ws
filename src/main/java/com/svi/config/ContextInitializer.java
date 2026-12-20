package com.svi.config;

import javax.inject.Inject;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebListener
public class ContextInitializer implements ServletContextListener {

    private static final Logger LOGGER = Logger.getLogger(ContextInitializer.class.getName());
    private static final String HISTORY_PATH_PARAM = "game.history.path";
    private static final String DEFAULT_PATH = "records";
    private static final String PAYARA_INSTANCE_ROOT = "com.sun.aas.instanceRoot";

    @Inject
    private AppConfig appConfig;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();
        context.setAttribute("startupTime", System.currentTimeMillis());
        appConfig.setStartupTime(System.currentTimeMillis());

        String configured = context.getInitParameter(HISTORY_PATH_PARAM);
        if (configured == null || configured.trim().isEmpty()) {
            configured = DEFAULT_PATH;
        }

        Path configuredPath = Paths.get(configured.trim());
        Path recordsPath = configuredPath;
        if (!configuredPath.isAbsolute()) {
            String instanceRoot = System.getProperty(PAYARA_INSTANCE_ROOT);
            if (instanceRoot != null && !instanceRoot.trim().isEmpty()) {
                recordsPath = Paths.get(instanceRoot).resolve(configuredPath);
            }
        }
        recordsPath = recordsPath.toAbsolutePath().normalize();
        try {
            Files.createDirectories(recordsPath);
        } catch (IOException e) {
            throw new IllegalStateException("Could not create records folder " + recordsPath, e);
        }
        appConfig.setRecordsPath(recordsPath);
        appConfig.setGameHistoryPath(recordsPath.toString());
        LOGGER.info("Records folder: " + recordsPath);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContextListener.super.contextDestroyed(sce);
    }
}
