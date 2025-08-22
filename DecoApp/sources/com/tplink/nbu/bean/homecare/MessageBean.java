package com.tplink.nbu.bean.homecare;

import com.google.gson.i;
import com.google.gson.l;
import com.google.gson.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class MessageBean {
    private String content;
    private long ctimeStamp;
    private String extraData;

    /* renamed from: id  reason: collision with root package name */
    private int f57370id;
    private int messageType;
    private String title;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessageType {
        public static final int BLOCKED_CONTENT = 3;
        public static final int HOMECARE_MORE_INTERNET_TIME = 10;
        public static final int HOMECARE_WEBSITE_ACCESS_REQUEST = 11;
        public static final int MONTH_REPORT = 2;
        public static final int MORE_INTERNET_TIME = 4;
        public static final int NEW_DEVICE_JOINED = 6;
        public static final int OPERATION_MESSAGE = 8;
        public static final int SECURITY_EVENTS = 9;
        public static final int SUBSCRIPTION = 7;
        public static final int WEBSITE_ACCESS_REQUEST = 5;
        public static final int WEEK_REPORT = 1;
    }

    public String getAttackType() {
        if (this.messageType != 9 || this.extraData == null) {
            return null;
        }
        i c10 = new l().c(this.extraData);
        if (!c10.K()) {
            return null;
        }
        i Z = c10.t().Z("attackType");
        if (!Z.L()) {
            return null;
        }
        m u10 = Z.u();
        if (u10.W()) {
            return u10.G();
        }
        return null;
    }

    public String getContent() {
        return this.content;
    }

    public long getCtimeStamp() {
        return this.ctimeStamp;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public int getId() {
        return this.f57370id;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCtimeStamp(long j10) {
        this.ctimeStamp = j10;
    }

    public void setExtraData(String str) {
        this.extraData = str;
    }

    public void setId(int i10) {
        this.f57370id = i10;
    }

    public void setMessageType(int i10) {
        this.messageType = i10;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
