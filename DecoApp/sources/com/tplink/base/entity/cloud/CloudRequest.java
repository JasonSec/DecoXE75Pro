package com.tplink.base.entity.cloud;

import java.io.Serializable;

public class CloudRequest implements Serializable {
    private String method;
    private String params;

    public CloudRequest() {
    }

    public CloudRequest(String str, String str2) {
        this.method = str;
        this.params = str2;
    }

    public String getMethod() {
        return this.method;
    }

    public String getParams() {
        return this.params;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(String str) {
        this.params = str;
    }
}
