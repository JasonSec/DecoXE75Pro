package com.tplink.tpm5.component.more.sms.repository.bo.params;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class SmsSendParams {
    @JsonAdapter(Base64TypeAdapter.class)
    private String content;
    private long time;

    /* renamed from: to  reason: collision with root package name */
    private String f64989to;

    public SmsSendParams() {
    }

    public SmsSendParams(String str, String str2) {
        this.content = str;
        this.f64989to = str2;
        this.time = System.currentTimeMillis() / 1000;
    }

    public SmsSendParams(String str, String str2, long j10) {
        this.content = str;
        this.f64989to = str2;
        this.time = j10;
    }

    public String getContent() {
        return this.content;
    }

    public long getTime() {
        return this.time;
    }

    public String getTo() {
        return this.f64989to;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setTo(String str) {
        this.f64989to = str;
    }
}
