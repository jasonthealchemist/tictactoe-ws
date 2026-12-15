package com.svi.dto.response;

public class MetadataResponse {

    private int total;

    public MetadataResponse(int total) {
        this.total = total;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}
