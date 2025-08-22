package com.tplink.tpm5.component.network.message.repository.bo.content;

import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class KidRequestContent implements Serializable {
    private Integer adjustTime;
    private String content;
    private boolean isApproved;
    private boolean isProcessed;
    private String profileName;
    private String requestType;
    private Long timeControlBeginTime;
    private Long timeControlEndTime;
    private String timeControlModule;
    private String title;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TimeControlMode {
        public static final String BEDTIME = "bedTime";
        public static final String OFFTIME = "offTime";
    }

    public KidRequestContent() {
    }

    public KidRequestContent(String str, String str2, String str3) {
        this.title = str;
        this.content = str2;
        this.profileName = str3;
    }

    public KidRequestContent(String str, String str2, String str3, String str4) {
        this.title = str;
        this.content = str2;
        this.profileName = str3;
        this.timeControlModule = str4;
    }

    public Integer getAdjustTime() {
        Integer num = this.adjustTime;
        return Integer.valueOf(num == null ? 0 : num.intValue());
    }

    public String getContent() {
        return this.content;
    }

    public String getProfileName() {
        return this.profileName;
    }

    public String getRequestType() {
        return this.requestType;
    }

    public long getTimeControlBeginTime() {
        Long l10 = this.timeControlBeginTime;
        if (l10 == null) {
            return 0;
        }
        return l10.longValue();
    }

    public long getTimeControlEndTime() {
        Long l10 = this.timeControlEndTime;
        if (l10 == null) {
            return 0;
        }
        return l10.longValue();
    }

    public String getTimeControlModule() {
        return this.timeControlModule;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isApproved() {
        return this.isApproved;
    }

    public boolean isProcessed() {
        return this.isProcessed;
    }

    public void setAdjustTime(Integer num) {
        this.adjustTime = num;
    }

    public void setApproved(boolean z10) {
        this.isApproved = z10;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setProcessed(boolean z10) {
        this.isProcessed = z10;
    }

    public void setProfileName(String str) {
        this.profileName = str;
    }

    public void setRequestType(String str) {
        this.requestType = str;
    }

    public void setTimeControlBeginTime(Long l10) {
        this.timeControlBeginTime = l10;
    }

    public void setTimeControlEndTime(Long l10) {
        this.timeControlEndTime = l10;
    }

    public void setTimeControlModule(String str) {
        this.timeControlModule = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
