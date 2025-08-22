package com.tplink.cloud.bean.passthrough.params;

public class PassThroughParams<T> {
    private String deviceId;
    private T requestData;

    public PassThroughParams() {
    }

    public PassThroughParams(String str, T t10) {
        this.deviceId = str;
        this.requestData = t10;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public T getRequestData() {
        return this.requestData;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setRequestData(T t10) {
        this.requestData = t10;
    }
}
