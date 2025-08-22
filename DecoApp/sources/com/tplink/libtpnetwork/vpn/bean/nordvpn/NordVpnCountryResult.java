package com.tplink.libtpnetwork.vpn.bean.nordvpn;

import java.util.List;

public class NordVpnCountryResult {
    private List<NordVpnCityBean> cities;
    private String code;

    /* renamed from: id  reason: collision with root package name */
    private long f57032id;
    private String name;
    private int serverCount;

    public List<NordVpnCityBean> getCities() {
        return this.cities;
    }

    public String getCode() {
        return this.code;
    }

    public long getId() {
        return this.f57032id;
    }

    public String getName() {
        return this.name;
    }

    public int getServerCount() {
        return this.serverCount;
    }

    public void setCities(List<NordVpnCityBean> list) {
        this.cities = list;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setId(long j10) {
        this.f57032id = j10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setServerCount(int i10) {
        this.serverCount = i10;
    }
}
