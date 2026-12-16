package com.svi.mapper;

import com.svi.dto.response.GameMoveResponse;
import com.svi.model.GameMove;

public final class GameMapper {

    private GameMapper() {
    }

    public static GameMoveResponse toMoveResponse(GameMove m) {
        return new GameMoveResponse(m.getGameid(), m.getPlayerid(), m.getPlayerName(),
                m.getSymbol().name(), m.getLocation(), m.getDatesave(), m.getRoom());
    }
}
