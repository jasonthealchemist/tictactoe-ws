package com.svi.dto.response;

public class UpdatePlayerResponse {

    private String originalName;
    private String updatedName;

    public UpdatePlayerResponse(String originalName, String updatedName) {
        this.originalName = originalName;
        this.updatedName = updatedName;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getUpdatedName() {
        return updatedName;
    }

    public void setUpdatedName(String updatedName) {
        this.updatedName = updatedName;
    }
}
