package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class CallLogBean implements Serializable {
    @SerializedName("call_type")
    private String callType;
    private Long date;
    private String device;
    @SerializedName("device_number")
    private String deviceNumber;
    private long duration;
    @SerializedName("forward_number")
    private String forwardNumber;

    /* renamed from: id  reason: collision with root package name */
    private String f68776id;
    private String number;
    private String status;
    private String type;

    public String getCallType() {
        return this.callType;
    }

    public Long getDate() {
        return this.date;
    }

    public String getDevice() {
        return this.device;
    }

    public String getDeviceNumber() {
        return this.deviceNumber;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getForwardNumber() {
        return this.forwardNumber;
    }

    public String getId() {
        return this.f68776id;
    }

    public String getNumber() {
        return this.number;
    }

    public String getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }

    public void setCallType(String str) {
        this.callType = str;
    }

    public void setDate(Long l10) {
        this.date = l10;
    }

    public void setDevice(String str) {
        this.device = str;
    }

    public void setDeviceNumber(String str) {
        this.deviceNumber = str;
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setForwardNumber(String str) {
        this.forwardNumber = str;
    }

    public void setId(String str) {
        this.f68776id = str;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
