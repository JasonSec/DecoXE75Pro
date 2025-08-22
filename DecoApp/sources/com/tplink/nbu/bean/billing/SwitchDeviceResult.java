package com.tplink.nbu.bean.billing;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class SwitchDeviceResult {
    private int status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivateStatus {
        public static final int ARGUMENTS_INVALID = -200;
        public static final int AVIRA_BACKEND_UNAVAILABLE = -400;
        public static final int DEVICE_OFF_LINE = 100;
        public static final int DEVICE_UNBOUND = -600;
        public static final int NO_LICENSE_LEFT = -300;
        public static final int OK = 0;
        public static final int PASS_THROUGH_FAILED = 200;
        public static final int RECEIPT_INVALID = -100;
        public static final int TIMEOUT = -700;
        public static final int USER_TOKEN_INVALID = -500;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }
}
