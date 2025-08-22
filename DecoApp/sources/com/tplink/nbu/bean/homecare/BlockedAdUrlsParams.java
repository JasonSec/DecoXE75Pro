package com.tplink.nbu.bean.homecare;

public class BlockedAdUrlsParams {
    private String deviceId;
    private PaginatorParams paginator;

    public BlockedAdUrlsParams(String str, PaginatorParams paginatorParams) {
        this.deviceId = str;
        this.paginator = paginatorParams;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public PaginatorParams getPaginator() {
        return this.paginator;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setPaginator(PaginatorParams paginatorParams) {
        this.paginator = paginatorParams;
    }
}
