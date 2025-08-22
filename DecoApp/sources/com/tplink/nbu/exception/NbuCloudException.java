package com.tplink.nbu.exception;

import android.util.Pair;
import com.google.gson.annotations.SerializedName;

public class NbuCloudException extends Exception {
    public static final int NBU_CLOUD_DATA_PARTITION_ISOLATION_REFRESH = 20000;
    public static final int NBU_CLOUD_DATA_PARTITION_ISOLATION_URL_CROSS_REGION = 422;
    public static final int NBU_CLOUD_ERROR_TOKEN_EXPIRED = -5001;
    @SerializedName(alternate = {"code"}, value = "errorCode")
    private int errorCode;
    @SerializedName(alternate = {"message"}, value = "msg")
    private String msg;
    public Pair<Boolean, String> serverUrl;
    private int status;
    private long timestamp;

    public NbuCloudException(int i10, String str) {
        this.errorCode = i10;
        this.msg = str;
    }

    public NbuCloudException(String str) {
        this.msg = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public Pair<Boolean, String> getServerUrl() {
        return this.serverUrl;
    }

    public int getStatus() {
        return this.status;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setServerUrl(Pair<Boolean, String> pair) {
        this.serverUrl = pair;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
