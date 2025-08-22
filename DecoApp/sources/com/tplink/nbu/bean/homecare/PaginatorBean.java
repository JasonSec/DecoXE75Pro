package com.tplink.nbu.bean.homecare;

public class PaginatorBean extends PaginatorParams {
    private int from;
    private boolean hasNext;
    private int size;

    /* renamed from: to  reason: collision with root package name */
    private int f57372to;
    private int total;

    public int getFrom() {
        return this.from;
    }

    public int getSize() {
        return this.size;
    }

    public int getTo() {
        return this.f57372to;
    }

    public int getTotal() {
        return this.total;
    }

    public boolean isHasNext() {
        return this.hasNext;
    }

    public void setFrom(int i10) {
        this.from = i10;
    }

    public void setHasNext(boolean z10) {
        this.hasNext = z10;
    }

    public void setSize(int i10) {
        this.size = i10;
    }

    public void setTo(int i10) {
        this.f57372to = i10;
    }

    public void setTotal(int i10) {
        this.total = i10;
    }
}
