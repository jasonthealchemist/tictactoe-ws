package com.svi.controller;

import com.svi.dto.response.ConfigResponse;

import javax.servlet.ServletContext;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/configs")
public class ConfigController {

    @Context
    private ServletContext servletContext;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getConfig() {
        String gameHistoryPath = servletContext.getInitParameter("game.history.path");
        Object startupTime = servletContext.getAttribute("startupTime");
        String startupTimeValue = startupTime == null ? null : String.valueOf(startupTime);

        return Response.status(Response.Status.OK)
                .entity(new ConfigResponse(gameHistoryPath, startupTimeValue))
                .build();
    }
}
