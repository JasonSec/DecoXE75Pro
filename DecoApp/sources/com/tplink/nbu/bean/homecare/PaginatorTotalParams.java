package com.tplink.nbu.bean.homecare;

public class PaginatorTotalParams extends PaginatorParams {
    private Integer total;

    public PaginatorTotalParams() {
    }

    public PaginatorTotalParams(int i10, int i11, Integer num) {
        super(i10, i11);
        this.total = num;
    }

    public Integer getTotal() {
        return this.total;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }
}
