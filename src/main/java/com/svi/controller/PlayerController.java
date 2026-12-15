package com.svi.controller;

import com.svi.dto.request.UpdatePlayerRequest;
import com.svi.dto.response.PlayerResponse;
import com.svi.dto.response.UpdatePlayerResponse;
import com.svi.service.PlayerService;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/players")
public class PlayerController {

    PlayerService playerService;

    @Inject
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GET
    @Path("{playerName}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPlayer(@PathParam("playerName") String playerName) {
        PlayerResponse response = playerService.getPlayer(playerName);
        return Response.status(200).entity(response).build();
    }

    @PUT
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public  Response updatePlayer(@Valid UpdatePlayerRequest request) {
        UpdatePlayerResponse response = playerService.updatePlayer(request);
        return  Response.status(200).entity(response).build();

    }

}
