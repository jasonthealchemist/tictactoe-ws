package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameMoveResponse;
import com.svi.dto.response.ListResponse;
import com.svi.exceptions.InvalidRequestException;
import com.svi.exceptions.RecordNotFoundException;
import com.svi.mapper.GameMapper;
import com.svi.model.GameMove;
import com.svi.repository.GameRepository;
import com.svi.repository.PlayerRepository;
import com.svi.service.GameService;
import com.svi.utils.IdValidator;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@ApplicationScoped
public class GameServiceImpl implements GameService {

    private static final int MAX_MOVES = 9;

    private GameRepository gameRepository;
    private PlayerRepository playerRepository;

    protected GameServiceImpl() { // required by CDI for the @ApplicationScoped proxy
    }

    @Inject
    public GameServiceImpl(GameRepository gameRepository, PlayerRepository playerRepository) {
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
    }

    @Override
    public synchronized ApiResponse saveMove(SaveMoveRequest request) {
        GameMove move = new GameMove(
                request.getGameid(),
                request.getPlayerid(),
                request.getPlayerName().trim(),
                request.getSymbol(),
                request.getLocation(),
                request.getDatesave());

        validateMove(move);

        playerRepository.addGameIfAbsent(move.getPlayerid(), move.getGameid()); // <playerid>.txt
        gameRepository.saveMove(move);                                          // <gameid>.txt

        return new ApiResponse(ErrorMessages.RECORD_SAVED);
    }

    @Override
    public ListResponse<GameMoveResponse> getGame(String gameid) {
        IdValidator.requireValid(gameid);
        List<GameMove> moves = new ArrayList<>(gameRepository.findMoves(gameid));
        moves.sort(Comparator.comparing(GameMove::getDatesave)); // ascending; stable for equal times

        List<GameMoveResponse> list = new ArrayList<>();
        for (GameMove move : moves) {
            list.add(GameMapper.toMoveResponse(move));
        }
        return new ListResponse<>(list, ErrorMessages.RECORDS_FOUND);
    }

    /** Rejects a move that cannot happen in the game saved so far. */
    private void validateMove(GameMove move) {
        List<GameMove> moves;
        try {
            moves = gameRepository.findMoves(move.getGameid());
        } catch (RecordNotFoundException e) {
            return; // first move of a new game
        }
        if (moves.size() >= MAX_MOVES) {
            throw new InvalidRequestException(ErrorMessages.RECORD_NOT_SAVED); // board is full
        }
        for (GameMove saved : moves) {
            if (saved.getLocation() == move.getLocation()) {
                throw new InvalidRequestException(ErrorMessages.RECORD_NOT_SAVED); // cell already taken
            }
        }
        if (!moves.isEmpty() && moves.get(moves.size() - 1).getSymbol() == move.getSymbol()) {
            throw new InvalidRequestException(ErrorMessages.RECORD_NOT_SAVED); // same symbol twice in a row
        }
    }
}