package com.tplink.apps.network.tapo.exception;

public class IoTException extends Exception {
    private int errCode;
    private String msg;

    public IoTException(int i10, String str) {
        this.errCode = i10;
        this.msg = str;
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setErrCode(int i10) {
        this.errCode = i10;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
