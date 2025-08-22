package com.amazon.identity.auth.device.endpoint;

import java.io.IOException;

public class BackoffException extends IOException {
    private final g mBackoffInfo;
    private final String mErrorMsg;

    public BackoffException(String str, g gVar) {
        super(str);
        this.mErrorMsg = str;
        this.mBackoffInfo = gVar;
    }

    public g getBackoffInfo() {
        return this.mBackoffInfo;
    }

    public String getErrorMsg() {
        return this.mErrorMsg;
    }
}
