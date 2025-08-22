package com.tplink.cloud.bean.ota.result;

import com.google.gson.annotations.SerializedName;

public class OtaResult<T> {
    @SerializedName("error_code")
    private String errorCode;
    private String msg;
    private T result;

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public T getResult() {
        return this.result;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(T t10) {
        this.result = t10;
    }
}
