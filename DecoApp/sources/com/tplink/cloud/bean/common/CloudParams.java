package com.tplink.cloud.bean.common;

public class CloudParams<T> {
    private String method;
    private T params;

    public CloudParams() {
    }

    public CloudParams(String str, T t10) {
        this.method = str;
        this.params = t10;
    }

    public String getMethod() {
        return this.method;
    }

    public T getParams() {
        return this.params;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(T t10) {
        this.params = t10;
    }
}
