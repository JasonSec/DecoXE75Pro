package com.tplink.nbu.bean.homecare;

public class TransitionFirmwareResult {
    private int errorCode;
    private boolean hasFirmware;
    private String msg;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isHasFirmware() {
        return this.hasFirmware;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setHasFirmware(boolean z10) {
        this.hasFirmware = z10;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
