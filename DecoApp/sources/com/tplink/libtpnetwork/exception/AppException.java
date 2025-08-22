package com.tplink.libtpnetwork.exception;

public class AppException extends RuntimeException {
    private final int errCode;
    private final String msg;
    private final transient Object tag;

    public AppException() {
        this(0);
    }

    public AppException(int i10) {
        this(i10, (String) null, (Object) null);
    }

    public AppException(int i10, Object obj) {
        this(i10, (String) null, obj);
    }

    public AppException(int i10, String str) {
        this(i10, str, (Object) null);
    }

    public AppException(int i10, String str, Object obj) {
        this.errCode = i10;
        this.msg = str;
        this.tag = obj;
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public Object getTag() {
        return this.tag;
    }
}
