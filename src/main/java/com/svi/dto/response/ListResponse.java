package com.svi.dto.response;

import java.util.List;

public class ListResponse<T> extends ApiResponse {

    private List<T> list;

    public ListResponse() {
    }

    public ListResponse(List<T> list, String msg) {
        super(msg);
        this.list = list;
    }

    public List<T> getList() { return list; }
    public void setList(List<T> list) { this.list = list; }
}
