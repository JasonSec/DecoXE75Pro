package com.tplink.apps.network.tapo.exception;

import com.tplink.apps.network.tapo.b;

public class IoTTransportException extends Exception {
    private int errCode;
    private String msg;

    public IoTTransportException(int i10) {
        this.errCode = i10;
        this.msg = b.f44698f.get(1100);
    }

    public IoTTransportException(int i10, String str) {
        this.errCode = i10;
        this.msg = str;
    }

    public IoTTransportException(int i10, String str, Exception exc) {
        super(exc);
        this.errCode = i10;
        this.msg = str;
    }

    public static boolean isCancelException(Throwable th2) {
        return (th2 instanceof IoTTransportException) && ((IoTTransportException) th2).isCancelException();
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isCancelException() {
        return this.errCode == 1001;
    }

    public void setErrCode(int i10) {
        this.errCode = i10;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
