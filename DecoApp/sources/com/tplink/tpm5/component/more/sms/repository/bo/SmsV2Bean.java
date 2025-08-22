package com.tplink.tpm5.component.more.sms.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.Base64TypeAdapter;

public class SmsV2Bean {
    private String box;
    @JsonAdapter(Base64TypeAdapter.class)
    private String content;

    /* renamed from: id  reason: collision with root package name */
    private int f64988id;
    private Boolean sending;
    private long time;
    private boolean unread;

    public SmsV2Bean() {
    }

    public SmsV2Bean(int i10, String str, String str2, long j10, boolean z10, Boolean bool) {
        this.f64988id = i10;
        this.content = str;
        this.box = str2;
        this.time = j10;
        this.unread = z10;
        this.sending = bool;
    }

    private String handleContent(String str) {
        return (str == null || str.isEmpty()) ? str : str.replace("\r\n", "\n").replace("\r", "\n");
    }

    public String getBox() {
        return this.box;
    }

    public String getContent() {
        return handleContent(this.content);
    }

    public int getId() {
        return this.f64988id;
    }

    public long getTime() {
        return this.time;
    }

    public Boolean isSending() {
        return this.sending;
    }

    public boolean isUnread() {
        return this.unread;
    }

    public void setBox(String str) {
        this.box = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setId(int i10) {
        this.f64988id = i10;
    }

    public void setSending(Boolean bool) {
        this.sending = bool;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setUnread(boolean z10) {
        this.unread = z10;
    }
}
