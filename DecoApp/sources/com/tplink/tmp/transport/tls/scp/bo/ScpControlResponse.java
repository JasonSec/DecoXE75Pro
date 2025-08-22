package com.tplink.tmp.transport.tls.scp.bo;

import com.google.gson.annotations.SerializedName;

public class ScpControlResponse<T> {
    public static final int SCP_SUB_CODE_ERR_CONTROL_FIELD_INVALID = 19;
    public static final int SCP_SUB_CODE_ERR_CONTROL_ID_NOT_EXIST = 18;
    public static final int SCP_SUB_CODE_ERR_CONTROL_PARAMS = 17;
    public static final int SCP_SUB_CODE_ERR_CONTROL_PARSE_FAILED = 16;
    public static final int SCP_SUB_CODE_ERR_FILE_CHECKSUM_INVALID = 50;
    public static final int SCP_SUB_CODE_ERR_FILE_DAMAGED = 49;
    public static final int SCP_SUB_CODE_ERR_FILE_NOT_FOUND = 33;
    public static final int SCP_SUB_CODE_ERR_FILE_OCCUPIED = 34;
    public static final int SCP_SUB_CODE_ERR_FILE_SIZE_EXCEEDS = 35;
    public static final int SCP_SUB_CODE_ERR_FILE_TRANSFER_COMPLETED = 48;
    public static final int SCP_SUB_CODE_ERR_PERMISSION_LACKED = 32;
    public static final int SCP_SUB_CODE_SUCCESS = 0;
    @SerializedName("error_code")
    private int errorCode;

    /* renamed from: id  reason: collision with root package name */
    private int f58094id;
    private String msg;
    private T result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getId() {
        return this.f58094id;
    }

    public String getMsg() {
        return this.msg;
    }

    public T getResult() {
        return this.result;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setId(int i10) {
        this.f58094id = i10;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(T t10) {
        this.result = t10;
    }
}
