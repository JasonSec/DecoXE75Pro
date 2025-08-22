package com.tplink.libtpnetwork.vpn.bean.nordvpn;

import com.google.gson.annotations.SerializedName;

public class NordVpnLocationBean {
    private NordVpnCountryBean country;
    @SerializedName("created_at")
    private String createdAt;

    /* renamed from: id  reason: collision with root package name */
    private long f57033id;
    private float latitude;
    private float longitude;
    @SerializedName("updated_at")
    private String updatedAt;

    public NordVpnCountryBean getCountry() {
        return this.country;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public long getId() {
        return this.f57033id;
    }

    public float getLatitude() {
        return this.latitude;
    }

    public float getLongitude() {
        return this.longitude;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public void setCountry(NordVpnCountryBean nordVpnCountryBean) {
        this.country = nordVpnCountryBean;
    }

    public void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public void setId(long j10) {
        this.f57033id = j10;
    }

    public void setLatitude(float f10) {
        this.latitude = f10;
    }

    public void setLongitude(float f10) {
        this.longitude = f10;
    }

    public void setUpdatedAt(String str) {
        this.updatedAt = str;
    }
}
