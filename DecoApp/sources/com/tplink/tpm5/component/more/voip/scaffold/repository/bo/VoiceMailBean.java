package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class VoiceMailBean {
    private long date;
    private int duration;

    /* renamed from: id  reason: collision with root package name */
    private String f68780id;
    private String md5;
    private String number;
    private String status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MailStatus {
        public static final String READ = "read";
        public static final String UNREAD = "unread";
    }

    public long getDate() {
        return this.date;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getId() {
        return this.f68780id;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getNumber() {
        return this.number;
    }

    public String getStatus() {
        return this.status;
    }

    public void setDate(long j10) {
        this.date = j10;
    }

    public void setDuration(int i10) {
        this.duration = i10;
    }

    public void setId(String str) {
        this.f68780id = str;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
