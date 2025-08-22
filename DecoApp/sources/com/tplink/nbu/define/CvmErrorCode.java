package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface CvmErrorCode {
    public static final int RET_ERR_CA_MISSED = -28102;
    public static final int RET_ERR_CERT_INVALID = -28103;
    public static final int RET_ERR_CSR_FORMAT = -28105;
    public static final int RET_ERR_DEVICE_CERT_ALREADY_APPLIED = -28106;
    public static final int RET_ERR_DEVICE_TOKEN_INVALID = -20652;
    public static final int RET_ERR_JSON_FORMAT = -10100;
    public static final int RET_ERR_MAC_AND_CSR_MISMATCH = -20511;
    public static final int RET_ERR_PARAMS = -20107;
    public static final int RET_ERR_SERVER_INTERNAL = -20000;
    public static final int RET_MAC_AND_CERT_MISMATCH = -28104;
    public static final int RET_SUCCESS = 0;
}
