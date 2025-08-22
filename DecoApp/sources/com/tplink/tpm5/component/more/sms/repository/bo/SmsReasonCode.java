package com.tplink.tpm5.component.more.sms.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface SmsReasonCode {
    public static final int CAPACITY_LIMIT = 15;
    public static final int GENERAL_ERROR = 2;
    public static final int INSUFFICIENT_MEMORY = 4;
    public static final int MODEM_BUSY = 3;
    public static final int NETWORK_ERROR = 9;
    public static final int NETWORK_TIMEOUT = 12;
    public static final int NETWORK_UNAVAILABLE = 13;
    public static final int NO_ERROR = 0;
    public static final int NO_NETWORK = 10;
    public static final int NO_SERVICE = 11;
    public static final int NO_SIM = 7;
    public static final int NO_SUPPORT_SMS = 5;
    public static final int SIM_ERROR = 6;
    public static final int SIM_LOCK = 8;
    public static final int TEMPORARY_ERROR = 14;
    public static final int UNKNOWN_ERROR = 1;
}
