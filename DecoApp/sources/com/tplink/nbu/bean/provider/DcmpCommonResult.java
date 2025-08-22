package com.tplink.nbu.bean.provider;

import com.google.gson.annotations.SerializedName;

public class DcmpCommonResult<T> {
    @SerializedName("result")
    private T data;
    private int errorCode;
    @SerializedName("msg")
    private String message;

    public T getData() {
        return this.data;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMessage() {
        return this.message;
    }

    public void setData(T t10) {
        this.data = t10;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
