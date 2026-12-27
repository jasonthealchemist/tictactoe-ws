package com.svi.controller;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.service.GameService;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.UUID;

@Path("/v1/games")
public class GameController {

    private final GameService gameService;

    @Inject
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @POST
    @Path("/save")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveMove(@NotNull @Valid SaveMoveRequest request) {
        return Response.status(200).entity(gameService.saveMove(request)).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllGames() {
        return Response.status(Response.Status.OK)
                .entity(gameService.getAllGames())
                .build();
    }

    @GET
    @Path("/{gameid}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGame(@PathParam("gameid") UUID gameid) {
        return Response.status(200).entity(gameService.getGame(gameid.toString())).build();
    }
}
