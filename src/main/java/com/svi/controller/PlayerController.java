package com.svi.controller;

import com.svi.service.PlayerService;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.UUID;

@Path("/v1/players")
public class PlayerController {

    private final PlayerService playerService;

    @Inject
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GET
    @Path("/{playerid}/games")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGames(@PathParam("playerid") UUID playerid) {
        return Response.status(Response.Status.OK)
                .entity(playerService.getGames(playerid.toString()))
                .build();
    }
}
