package com.svi.dto.response;

import java.util.List;

public class ListResponse<T> extends ApiResponse {

    private List<T> list;
    private MetadataResponse metadata;

    public ListResponse() {
    }

    public ListResponse(List<T> list, String msg) {
        super(msg);
        this.list = list;
    }

    public ListResponse(List<T> list, MetadataResponse metadata, String msg) {
        super(msg);
        this.list = list;
        this.metadata = metadata;
    }

    public List<T> getList() {
        return list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public MetadataResponse getMetadata() {
        return metadata;
    }

    public void setMetadata(MetadataResponse metadata) {
        this.metadata = metadata;
    }
}
