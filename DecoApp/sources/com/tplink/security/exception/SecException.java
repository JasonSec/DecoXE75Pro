package com.tplink.security.exception;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class SecException extends RuntimeException {
    public static final int ERR_CODE_SEC_CERTIFICATE_INVALID = -3004;
    public static final int ERR_CODE_SEC_DECRYPTION_FAILED = -3002;
    public static final int ERR_CODE_SEC_ENCRYPTION_FAILED = -3001;
    public static final int ERR_CODE_SEC_ENCRYPTION_TYPE_UNSUPPORTED = -3003;
    public static final int ERR_CODE_SEC_KEY_INVALID = -3005;
    protected static final Map<Integer, String> ERR_CODE_SENSE;
    private final int errorCode;
    private final Serializable errorInfo;

    static {
        HashMap hashMap = new HashMap();
        ERR_CODE_SENSE = hashMap;
        hashMap.put(-3001, "ERR_CODE_SEC_ENCRYPTION_FAILED");
        hashMap.put(-3002, "ERR_CODE_SEC_DECRYPTION_FAILED");
        hashMap.put(-3003, "ERR_CODE_SEC_ENCRYPTION_TYPE_UNSUPPORTED");
        hashMap.put(-3004, "ERR_CODE_SEC_CERTIFICATE_INVALID");
        hashMap.put(Integer.valueOf(ERR_CODE_SEC_KEY_INVALID), "ERR_CODE_SEC_KEY_INVALID");
    }

    public SecException(int i10) {
        this(i10, (String) null);
    }

    public SecException(int i10, Serializable serializable) {
        this(i10, (String) null, serializable);
    }

    public SecException(int i10, String str) {
        this(i10, str, (Serializable) null);
    }

    public SecException(int i10, String str, Serializable serializable) {
        this(i10, str, (Throwable) null, serializable);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SecException(int i10, String str, Throwable th2, Serializable serializable) {
        super(str == null ? ERR_CODE_SENSE.get(Integer.valueOf(i10)) : str, th2);
        this.errorCode = i10;
        this.errorInfo = serializable;
    }

    public SecException(int i10, Throwable th2) {
        this(i10, th2, (Serializable) null);
    }

    public SecException(int i10, Throwable th2, Serializable serializable) {
        this(i10, (String) null, th2, serializable);
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public Serializable getErrorInfo() {
        return this.errorInfo;
    }

    public String toString() {
        return String.format("{\"errCode\":%s,\"errMsg\":\"%s\",\"cause\":\"%s\"}", new Object[]{Integer.valueOf(this.errorCode), ERR_CODE_SENSE.get(Integer.valueOf(this.errorCode)), super.toString()});
    }
}
