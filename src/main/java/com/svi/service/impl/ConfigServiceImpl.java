package com.svi.service.impl;

import com.svi.config.AppConfig;
import com.svi.dto.response.ConfigResponse;
import com.svi.service.ConfigService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

@ApplicationScoped
public class ConfigServiceImpl implements ConfigService {

    private final AppConfig appConfig;

    protected ConfigServiceImpl() {
        this.appConfig = null;
    }

    @Inject
    public ConfigServiceImpl(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    @Override
    public ConfigResponse getConfig() {
        Long startupTime = appConfig.getStartupTime();
        return new ConfigResponse(appConfig.getGameHistoryPath(),
                startupTime == null ? null : String.valueOf(startupTime));
    }
}
