package com.svi.dto.request;

import com.svi.constant.ValidationPatterns;
import com.svi.enums.Symbol;
import com.svi.validation.ValidDateTime;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class SaveMoveRequest {

    @NotBlank
    @Pattern(regexp = ValidationPatterns.UUID)
    private String gameid;

    @NotBlank
    @Pattern(regexp = ValidationPatterns.UUID)
    private String playerid;

    // Optional: spec-shaped clients may omit it; stored as the 3rd file field.
    @Size(max = 50)
    @Pattern(regexp = ValidationPatterns.PLAYER_NAME)
    private String playerName;

    @NotNull
    private Symbol symbol;

    @NotNull
    @Min(0)
    @Max(8)
    private Integer location;

    @NotBlank
    @Pattern(regexp = ValidationPatterns.DATE_TIME)
    @ValidDateTime
    private String datesave;

    // Optional room code, so history can be grouped by room.
    @Size(max = 20)
    @Pattern(regexp = ValidationPatterns.ROOM_CODE)
    private String room;

    public SaveMoveRequest() {
    }

    public String getGameid() {
        return gameid;
    }
    public void setGameid(String gameid) {
        this.gameid = gameid;
    }

    public String getPlayerid() {
        return playerid;
    }
    public void setPlayerid(String playerid) {
        this.playerid = playerid;
    }

    public String getPlayerName() {
        return playerName;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public Symbol getSymbol() {
        return symbol;
    }
    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public Integer getLocation() {
        return location;
    }
    public void setLocation(Integer location) {
        this.location = location;
    }

    public String getDatesave() {
        return datesave;
    }
    public void setDatesave(String datesave) {
        this.datesave = datesave;
    }

    public String getRoom() {
        return room;
    }
    public void setRoom(String room) {
        this.room = room;
    }
}
