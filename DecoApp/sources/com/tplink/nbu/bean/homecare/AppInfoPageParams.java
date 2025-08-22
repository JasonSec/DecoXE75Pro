package com.tplink.nbu.bean.homecare;

public class AppInfoPageParams extends PaginatorParams {
    private Integer from;

    public AppInfoPageParams() {
    }

    public AppInfoPageParams(int i10, int i11) {
        super(i10, i11);
    }

    public AppInfoPageParams(int i10, int i11, Integer num) {
        super(i10, i11);
        this.from = num;
    }

    public Integer getFrom() {
        return this.from;
    }

    public void setFrom(Integer num) {
        this.from = num;
    }
}
