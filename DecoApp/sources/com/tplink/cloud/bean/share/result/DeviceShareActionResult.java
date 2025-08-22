package com.tplink.cloud.bean.share.result;

public class DeviceShareActionResult {
    private int errorCode;
    private String shareId;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getShareId() {
        return this.shareId;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setShareId(String str) {
        this.shareId = str;
    }
}
