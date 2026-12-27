package com.svi.controller;

import com.svi.service.PlayerService;
import com.svi.config.AppConfig;
import com.svi.dto.request.RegisterPlayerRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.PlayerProfileResponse;
import com.svi.dto.response.ListResponse;
import com.svi.enums.SuccessMessage;
import com.svi.exceptions.StorageException;
import com.svi.utils.Pagination;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Consumes;
import javax.validation.Valid;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.UUID;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Path("/v1/players")
public class PlayerController {

    private final PlayerService playerService;
    private final AppConfig config;

    @Inject
    public PlayerController(PlayerService playerService, AppConfig config) {
        this.playerService = playerService;
        this.config = config;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPlayers() {
        List<PlayerProfileResponse> players = new ArrayList<>();
        java.nio.file.Path folder = config.getRecordsPath();
        try (java.nio.file.DirectoryStream<java.nio.file.Path> files = Files.newDirectoryStream(folder, "*.profile")) {
            for (java.nio.file.Path file : files) {
                String id = file.getFileName().toString().replaceFirst("\\.profile$", "");
                List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
                if (!lines.isEmpty()) {
                    players.add(new PlayerProfileResponse(id, lines.get(0)));
                }
            }
        } catch (IOException e) {
            throw new StorageException("Could not list player profiles", e);
        }
        return Response.ok(new ListResponse<>(players, SuccessMessage.RECORDS_FOUND.getMessage())).build();
    }

    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(@Valid RegisterPlayerRequest request) {
        java.nio.file.Path file = config.getRecordsPath().resolve(request.getPlayerid().toLowerCase() + ".profile");
        try {
            Files.write(file, (request.getName().trim() + "\n").getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new StorageException("Could not save player profile", e);
        }
        return Response.ok(new ApiResponse(SuccessMessage.PLAYER_SAVED.getMessage())).build();
    }

    @GET
    @Path("/{playerid}/games")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGames(@PathParam("playerid") UUID playerid,
                             @QueryParam("page") String page,
                             @QueryParam("size") String size) {
        return Response.status(Response.Status.OK)
                .entity(playerService.getGames(playerid.toString(),
                        Pagination.page(page), Pagination.size(size)))
                .build();
    }
}
