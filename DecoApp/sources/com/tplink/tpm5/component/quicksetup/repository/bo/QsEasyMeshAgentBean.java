package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;

public class QsEasyMeshAgentBean {
    private static final int ERROR_CODE_FRONT_NOT_SUPPORT = 5;
    private static final int ERROR_CODE_SETUP_FAIL = 4;
    private static final int ERROR_CODE_SUCCESS = 0;
    @SerializedName("access_state")
    private String accessState;
    @SerializedName("band2_4")
    private QsEasyMeshWirelessBean band24;
    private QsEasyMeshWirelessBean band5;
    @SerializedName("last_error_code")
    private int lastErrorCode;
    @SerializedName("max_waiting_time")
    private int maxWaitingTime;

    public String getAccessState() {
        return this.accessState;
    }

    public QsEasyMeshWirelessBean getBand24() {
        return this.band24;
    }

    public QsEasyMeshWirelessBean getBand5() {
        return this.band5;
    }

    public int getLastErrorCode() {
        return this.lastErrorCode;
    }

    public int getMaxWaitingTime() {
        return this.maxWaitingTime;
    }

    public boolean isNotSupportEasyMeshError() {
        return this.lastErrorCode == 5;
    }

    public boolean isSetupFailedError() {
        return this.lastErrorCode == 4;
    }

    public boolean isSetupSuccess() {
        return this.lastErrorCode == 0;
    }

    public void setAccessState(String str) {
        this.accessState = str;
    }

    public void setBand24(QsEasyMeshWirelessBean qsEasyMeshWirelessBean) {
        this.band24 = qsEasyMeshWirelessBean;
    }

    public void setBand5(QsEasyMeshWirelessBean qsEasyMeshWirelessBean) {
        this.band5 = qsEasyMeshWirelessBean;
    }

    public void setLastErrorCode(int i10) {
        this.lastErrorCode = i10;
    }

    public void setMaxWaitingTime(int i10) {
        this.maxWaitingTime = i10;
    }
}
