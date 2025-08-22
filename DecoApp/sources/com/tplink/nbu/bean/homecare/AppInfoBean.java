package com.tplink.nbu.bean.homecare;

import java.util.List;

public class AppInfoBean {
    private String appIconUrl;
    private int appId;
    private List<AppNameBean> localAppNames;
    private int version;

    public AppInfoBean(int i10, String str, int i11) {
        this.appId = i10;
        this.appIconUrl = str;
        this.version = i11;
    }

    public AppInfoBean(int i10, String str, int i11, List<AppNameBean> list) {
        this.appId = i10;
        this.appIconUrl = str;
        this.version = i11;
        this.localAppNames = list;
    }

    public String getAppIconUrl() {
        return this.appIconUrl;
    }

    public int getAppId() {
        return this.appId;
    }

    public List<AppNameBean> getLocalAppNames() {
        return this.localAppNames;
    }

    public int getVersion() {
        return this.version;
    }

    public void setAppIconUrl(String str) {
        this.appIconUrl = str;
    }

    public void setAppId(int i10) {
        this.appId = i10;
    }

    public void setLocalAppNames(List<AppNameBean> list) {
        this.localAppNames = list;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
