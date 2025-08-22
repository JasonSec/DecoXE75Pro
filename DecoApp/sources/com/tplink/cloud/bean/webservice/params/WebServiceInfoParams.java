package com.tplink.cloud.bean.webservice.params;

import java.util.List;

public class WebServiceInfoParams {
    private List<String> serviceIds;

    public WebServiceInfoParams() {
    }

    public WebServiceInfoParams(List<String> list) {
        this.serviceIds = list;
    }

    public List<String> getServiceIds() {
        return this.serviceIds;
    }

    public void setServiceIds(List<String> list) {
        this.serviceIds = list;
    }
}
