package com.tplink.nbu.bean.billing;

public class ServiceInfoParams {
    private String serviceId;

    public ServiceInfoParams() {
    }

    public ServiceInfoParams(String str) {
        this.serviceId = str;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public void setServiceId(String str) {
        this.serviceId = str;
    }
}
