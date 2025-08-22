package com.tplink.tmp.exception;

import android.util.ArrayMap;
import io.reactivex.annotations.NonNull;
import java.util.Map;

public class TPGeneralNetworkException extends RuntimeException {
    protected static final Map<Integer, String> ERR_CODE_SENSE;
    public static final int ERR_COMMON_FAILED = -1;
    public static final int ERR_SUCCESS = 0;
    private final int errCode;
    private final String errMsg;

    static {
        ArrayMap arrayMap = new ArrayMap();
        ERR_CODE_SENSE = arrayMap;
        arrayMap.put(0, "ERR_SUCCESS");
        arrayMap.put(-1, "ERR_COMMON_FAILED");
    }

    public TPGeneralNetworkException(int i10) {
        this(i10, ERR_CODE_SENSE.get(Integer.valueOf(i10)));
    }

    public TPGeneralNetworkException(int i10, String str) {
        this(i10, str, (Throwable) null);
    }

    public TPGeneralNetworkException(int i10, String str, Throwable th2) {
        super(str, th2);
        this.errCode = i10;
        this.errMsg = str;
    }

    public TPGeneralNetworkException(int i10, Throwable th2) {
        this(i10, ERR_CODE_SENSE.get(Integer.valueOf(i10)), th2);
    }

    public static String getErrMsg(int i10) {
        return ERR_CODE_SENSE.get(Integer.valueOf(i10));
    }

    public static boolean isConnectableRetryException(Throwable th2) {
        return (th2 instanceof TPGeneralNetworkException) && ((TPGeneralNetworkException) th2).isConnectableRetryException();
    }

    public static boolean isConnectionException(Throwable th2) {
        return (th2 instanceof TPGeneralNetworkException) && ((TPGeneralNetworkException) th2).isConnectionException();
    }

    public static boolean isConnectionFatalException(Throwable th2) {
        return (th2 instanceof TPGeneralNetworkException) && ((TPGeneralNetworkException) th2).isConnectionFatalException();
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public boolean isConnectableRetryException() {
        return false;
    }

    public boolean isConnectionException() {
        return false;
    }

    public boolean isConnectionFatalException() {
        return false;
    }

    @NonNull
    public String toString() {
        return String.format("{\"errCode\":%s,\"errMsg\":\"%s\",\"cause\":\"%s\"}", new Object[]{Integer.valueOf(this.errCode), this.errMsg, getCause()});
    }
}
