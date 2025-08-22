package com.tplink.nbu.bean.billing;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class VerifyReceiptResult {
    private int status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ReceiptStatus {
        public static final int RECEIPT_EXPIRED = -200;
        public static final int RECEIPT_INVALID = -100;
        public static final int RECEIPT_NOT_MATCH = -300;
        public static final int RECEIPT_VALID = 0;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }
}
