package com.svi.controller;

import com.svi.service.ConfigService;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/configs")
public class ConfigController {

    private final ConfigService configService;

    @Inject
    public ConfigController(ConfigService configService) {
        this.configService = configService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getConfig() {
        return Response.status(Response.Status.OK)
                .entity(configService.getConfig())
                .build();
    }
}
