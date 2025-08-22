package com.tplink.nbu.bean.homecare;

import com.google.gson.annotations.SerializedName;

public class ProfileAvatarResult<T> {
    private int code;
    @SerializedName("result")
    private T data;
    private String message;

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public void setCode(int i10) {
        this.code = i10;
    }

    public void setData(T t10) {
        this.data = t10;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
