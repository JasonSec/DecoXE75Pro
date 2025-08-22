package com.tplink.apps.network.tapo;

public class TPIoTRequest<T> {
    private String method;
    private T params;
    private transient long requestID;

    public String getMethod() {
        return this.method;
    }

    public T getParams() {
        return this.params;
    }

    public long getRequestID() {
        return this.requestID;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(T t10) {
        this.params = t10;
    }

    public void setRequestID(long j10) {
        this.requestID = j10;
    }
}
