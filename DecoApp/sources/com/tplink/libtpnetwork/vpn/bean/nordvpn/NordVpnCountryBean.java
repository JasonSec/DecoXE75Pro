package com.tplink.libtpnetwork.vpn.bean.nordvpn;

public class NordVpnCountryBean {
    private NordVpnCityBean city;
    private String code;

    /* renamed from: id  reason: collision with root package name */
    private long f57031id;
    private String name;

    public NordVpnCityBean getCity() {
        return this.city;
    }

    public String getCode() {
        return this.code;
    }

    public Long getId() {
        return Long.valueOf(this.f57031id);
    }

    public String getName() {
        return this.name;
    }

    public void setCity(NordVpnCityBean nordVpnCityBean) {
        this.city = nordVpnCityBean;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setId(Long l10) {
        this.f57031id = l10.longValue();
    }

    public void setName(String str) {
        this.name = str;
    }
}
