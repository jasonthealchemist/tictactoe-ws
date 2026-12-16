package com.svi.mapper;

import com.svi.dto.response.GameMoveResponse;
import com.svi.dto.response.GameSummaryResponse;
import com.svi.enums.Symbol;
import com.svi.model.GameMove;

import java.util.List;

public final class GameMapper {

    private GameMapper() {
    }

    public static GameMoveResponse toMoveResponse(GameMove m) {
        return new GameMoveResponse(m.getGameid(), m.getPlayerid(), m.getPlayerName(),
                m.getSymbol().name(), m.getLocation(), m.getDatesave(), m.getRoom());
    }

    public static GameSummaryResponse toSummary(String gameid, int gameNumber,
                                                List<GameMove> moves) {
        GameSummaryResponse s = new GameSummaryResponse();
        s.setGameid(gameid);
        s.setGameNumber(gameNumber);
        s.setTotalMoves(moves.size());
        for (GameMove m : moves) {
            if (m.getSymbol() == Symbol.X && s.getPlayerX() == null) {
                s.setPlayerX(m.getPlayerName());
            }
            if (m.getSymbol() == Symbol.O && s.getPlayerO() == null) {
                s.setPlayerO(m.getPlayerName());
            }
        }
        if (!moves.isEmpty()) {
            s.setDatestart(moves.get(0).getDatesave());
        }
        return s;
    }
}
