package com.tplink.nbu.bean.billing;

import java.util.List;

public class ServiceListResult {
    private List<ServiceBean> serviceList;

    public List<ServiceBean> getServiceList() {
        return this.serviceList;
    }

    public void setServiceList(List<ServiceBean> list) {
        this.serviceList = list;
    }
}
