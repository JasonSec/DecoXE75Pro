package com.tplink.tpm5.component.account.feedback.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class FeedbackLogParams {
    @SerializedName("log_level")
    private int logLevel;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LogLevel {
        public static final int LOG_ALERT = 1;
        public static final int LOG_CRIT = 2;
        public static final int LOG_DEBUG = 7;
        public static final int LOG_EMERGE = 0;
        public static final int LOG_ERR = 3;
        public static final int LOG_INFO = 6;
        public static final int LOG_NOTICE = 5;
        public static final int LOG_WARNING = 4;
    }

    public int getLogLevel() {
        return this.logLevel;
    }

    public void setLogLevel(int i10) {
        this.logLevel = i10;
    }
}
