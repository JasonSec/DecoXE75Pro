package com.tplink.tpm5.component.more.avs.viewmodel;

import androidx.annotation.Nullable;

public class AvsException extends Exception {
    public static final int AVS_LOGIN_CANCEL = 1003;
    public static final int AVS_LOGIN_SUCCESS = 1001;
    public static final int AVS_LOGIN_TIMEOUT = 1002;
    public static final int AVS_UNAVAILABLE_TMP = 1004;
    private int errorCode;
    private String message;

    public AvsException(int i10) {
        this.errorCode = i10;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public String getMessage() {
        return this.message;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
