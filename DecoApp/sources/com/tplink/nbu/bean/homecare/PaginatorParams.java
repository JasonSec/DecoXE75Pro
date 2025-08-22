package com.tplink.nbu.bean.homecare;

public class PaginatorParams {
    private int page;
    private int pageSize;

    public PaginatorParams() {
    }

    public PaginatorParams(int i10, int i11) {
        this.page = i10;
        this.pageSize = i11;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPage(int i10) {
        this.page = i10;
    }

    public void setPageSize(int i10) {
        this.pageSize = i10;
    }
}
