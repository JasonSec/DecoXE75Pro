package com.tplink.tpm5.component.more.internetbackup.repository.bo.results;

import com.google.gson.annotations.SerializedName;

public class HotspotInternetTestResult {
    @SerializedName("result_error_code")
    private int resultErrorCode;
    private String status;

    public int getResultErrorCode() {
        return this.resultErrorCode;
    }

    public String getStatus() {
        return this.status;
    }

    public void setResultErrorCode(int i10) {
        this.resultErrorCode = i10;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
