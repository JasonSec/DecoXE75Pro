package com.tplink.nbu.bean.kidshield;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class KidRequestParams {
    private Long extraOnlineTime;
    private String module;
    private long requestTimeStamp;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestModule {
        public static final String BED_TIME = "bedTime";
        public static final String OFF_TIME = "offTime";
        public static final String TIME_LIMIT = "timeLimit";
        public static final String UN_LOCK = "unlock";
    }

    public KidRequestParams() {
    }

    public KidRequestParams(String str, Long l10, long j10) {
        this.module = str;
        this.extraOnlineTime = l10;
        this.requestTimeStamp = j10;
    }

    public Long getExtraOnlineTime() {
        return this.extraOnlineTime;
    }

    public String getModule() {
        return this.module;
    }

    public long getRequestTimeStamp() {
        return this.requestTimeStamp;
    }

    public void setExtraOnlineTime(Long l10) {
        this.extraOnlineTime = l10;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public void setRequestTimeStamp(long j10) {
        this.requestTimeStamp = j10;
    }
}
