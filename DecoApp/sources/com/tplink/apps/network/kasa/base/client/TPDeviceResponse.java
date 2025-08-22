package com.tplink.apps.network.kasa.base.client;

import com.tplink.apps.network.kasa.base.protocol.IOTResponse;

public class TPDeviceResponse {
    protected IOTResponse cloudResponse;
    protected Exception exception;
    protected String response;

    public TPDeviceResponse() {
    }

    public TPDeviceResponse(IOTResponse iOTResponse, Exception exc, String str) {
        this.cloudResponse = iOTResponse;
        this.exception = exc;
        this.response = str;
    }

    public IOTResponse getCloudResponse() {
        return this.cloudResponse;
    }

    public Exception getException() {
        return this.exception;
    }

    public String getResponse() {
        return this.response;
    }

    /* access modifiers changed from: protected */
    public void setCloudResponse(IOTResponse iOTResponse) {
        this.cloudResponse = iOTResponse;
    }

    /* access modifiers changed from: protected */
    public void setException(Exception exc) {
        this.exception = exc;
    }

    /* access modifiers changed from: protected */
    public void setResponse(String str) {
        this.response = str;
    }
}
