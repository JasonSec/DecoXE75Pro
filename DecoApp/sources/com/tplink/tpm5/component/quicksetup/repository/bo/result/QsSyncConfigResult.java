package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsSyncConfigWanBean;

public class QsSyncConfigResult {
    public static final int ERROR_CODE_CONNECTION_FAILED = 2;
    public static final int ERROR_CODE_SUCCESS = 0;
    public static final int ERROR_CODE_SYNC_FAILED = 1;
    @SerializedName("error_code")
    private int errorCode;
    @SerializedName("error_msg")
    private String errorMsg;
    @SerializedName("max_waiting_time")
    private int maxWaitingTime;
    private QsSyncConfigWanBean wan;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public int getMaxWaitingTime() {
        return this.maxWaitingTime;
    }

    public QsSyncConfigWanBean getWan() {
        return this.wan;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setMaxWaitingTime(int i10) {
        this.maxWaitingTime = i10;
    }

    public void setWan(QsSyncConfigWanBean qsSyncConfigWanBean) {
        this.wan = qsSyncConfigWanBean;
    }
}
