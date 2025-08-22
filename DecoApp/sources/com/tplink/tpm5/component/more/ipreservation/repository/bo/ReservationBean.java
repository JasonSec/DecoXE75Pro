package com.tplink.tpm5.component.more.ipreservation.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class ReservationBean implements Serializable {

    /* renamed from: ip  reason: collision with root package name */
    private String f63445ip;
    private String mac;
    @SerializedName("original_ip")
    private String originalIp;
    @SerializedName("original_mac")
    private String originalMac;
    @SerializedName("secondary_mac")
    private String secondaryMac;

    public ReservationBean() {
    }

    public ReservationBean(String str, String str2) {
        this.f63445ip = str;
        this.mac = str2;
    }

    public ReservationBean(String str, String str2, String str3) {
        this.f63445ip = str;
        this.mac = str2;
        this.secondaryMac = str3;
    }

    public ReservationBean(String str, String str2, String str3, String str4) {
        this.originalIp = str;
        this.originalMac = str2;
        this.f63445ip = str3;
        this.mac = str4;
    }

    public String getIp() {
        return this.f63445ip;
    }

    public String getMac() {
        return this.mac;
    }

    public String getOriginalIp() {
        return this.originalIp;
    }

    public String getOriginalMac() {
        return this.originalMac;
    }

    public String getSecondaryMac() {
        return this.secondaryMac;
    }

    public void setIp(String str) {
        this.f63445ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setOriginalIp(String str) {
        this.originalIp = str;
    }

    public void setOriginalMac(String str) {
        this.originalMac = str;
    }

    public void setSecondaryMac(String str) {
        this.secondaryMac = str;
    }
}
