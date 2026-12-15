package com.svi.controller;

import com.svi.dto.response.ConfigResponse;

import javax.servlet.ServletContext;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;

@Path("/v1/configs")
public class ConfigController {

    @Context
    ServletContext servletContext;

    @GET
    public Response getConfig(){
        String gameHistoryPath = servletContext.getInitParameter("game.history.path");
        String startUpMills =  servletContext.getInitParameter("startupTime");

        return Response.status(200).entity(new ConfigResponse(gameHistoryPath, startUpMills)).build();
    }

}
