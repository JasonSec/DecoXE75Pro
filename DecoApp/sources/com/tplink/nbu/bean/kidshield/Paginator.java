package com.tplink.nbu.bean.kidshield;

public class Paginator {
    private Boolean hasNext;
    private Integer page;
    private Integer pageSize;
    private Integer size;
    private Integer total;

    public Paginator() {
    }

    public Paginator(Integer num, Integer num2) {
        this.page = num;
        this.pageSize = num2;
    }

    public Boolean getHasNext() {
        return this.hasNext;
    }

    public Integer getPage() {
        return this.page;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public Integer getSize() {
        return this.size;
    }

    public Integer getTotal() {
        return this.total;
    }

    public void setHasNext(Boolean bool) {
        this.hasNext = bool;
    }

    public void setPage(Integer num) {
        this.page = num;
    }

    public void setPageSize(Integer num) {
        this.pageSize = num;
    }

    public void setSize(Integer num) {
        this.size = num;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }
}
