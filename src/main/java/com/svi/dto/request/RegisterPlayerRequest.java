package com.svi.dto.request;

import com.svi.constant.ValidationPatterns;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class RegisterPlayerRequest {
    @NotBlank
    @Pattern(regexp = ValidationPatterns.UUID)
    private String playerid;
    @NotBlank
    @Size(max = 50)
    @Pattern(regexp = ValidationPatterns.PLAYER_NAME)
    private String name;

    public String getPlayerid() {
        return playerid;
    }

    public void setPlayerid(String playerid) {
        this.playerid = playerid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
