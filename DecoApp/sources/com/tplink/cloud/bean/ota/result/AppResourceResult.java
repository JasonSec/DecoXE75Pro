package com.tplink.cloud.bean.ota.result;

import java.util.List;

public class AppResourceResult {
    private String appPackageName;
    private List<AppResourceInfo> appResourceList;
    private Long nextIntervalSecs;
    private String operatingSystem;

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public List<AppResourceInfo> getAppResourceList() {
        return this.appResourceList;
    }

    public Long getNextIntervalSecs() {
        return this.nextIntervalSecs;
    }

    public String getOperatingSystem() {
        return this.operatingSystem;
    }

    public void setAppPackageName(String str) {
        this.appPackageName = str;
    }

    public void setAppResourceList(List<AppResourceInfo> list) {
        this.appResourceList = list;
    }

    public void setNextIntervalSecs(Long l10) {
        this.nextIntervalSecs = l10;
    }

    public void setOperatingSystem(String str) {
        this.operatingSystem = str;
    }
}
