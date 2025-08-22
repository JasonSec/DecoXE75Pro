package com.tplink.nbu.bean.homecare;

import java.util.List;

public class BlockedAdUrlsResult {
    private List<AdFilteringUrlBean> list;
    private PaginatorBean paginator;

    public List<AdFilteringUrlBean> getList() {
        return this.list;
    }

    public PaginatorBean getPaginator() {
        return this.paginator;
    }

    public void setList(List<AdFilteringUrlBean> list2) {
        this.list = list2;
    }

    public void setPaginator(PaginatorBean paginatorBean) {
        this.paginator = paginatorBean;
    }
}
