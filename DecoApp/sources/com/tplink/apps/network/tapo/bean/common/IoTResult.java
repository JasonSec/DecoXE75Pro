package com.tplink.apps.network.tapo.bean.common;

import com.google.gson.annotations.SerializedName;

public class IoTResult<T> {
    @SerializedName("error_code")
    private int errCode;
    private String msg;
    private T result;

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public T getResult() {
        return this.result;
    }

    public void setErrCode(int i10) {
        this.errCode = i10;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(T t10) {
        this.result = t10;
    }
}
