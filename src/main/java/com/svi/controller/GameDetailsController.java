package com.svi.controller;

import com.svi.dto.response.ListResponse;
import com.svi.dto.response.GameMoveResponse;
import com.svi.service.GameService;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.UUID;

/** Singular route retained to match the service specification. */
@Path("/v1/game")
public class GameDetailsController {
    private final GameService gameService;

    @Inject
    public GameDetailsController(GameService gameService) {
        this.gameService = gameService;
    }

    @GET
    @Path("/{gameid}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGame(@PathParam("gameid") UUID gameid) {
        ListResponse<GameMoveResponse> response = gameService.getGame(gameid.toString());
        return Response.ok(response).build();
    }
}
