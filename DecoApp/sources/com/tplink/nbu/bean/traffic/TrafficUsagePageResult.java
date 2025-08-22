package com.tplink.nbu.bean.traffic;

public class TrafficUsagePageResult {
    private boolean hasNext;
    private int page;
    private String pageActualSize;
    private int total;

    public int getPage() {
        return this.page;
    }

    public String getPageActualSize() {
        return this.pageActualSize;
    }

    public int getTotal() {
        return this.total;
    }

    public boolean isHasNext() {
        return this.hasNext;
    }

    public void setHasNext(boolean z10) {
        this.hasNext = z10;
    }

    public void setPage(int i10) {
        this.page = i10;
    }

    public void setPageActualSize(String str) {
        this.pageActualSize = str;
    }

    public void setTotal(int i10) {
        this.total = i10;
    }
}
