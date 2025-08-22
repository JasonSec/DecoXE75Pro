package com.tplink.cloud.bean.ota.params;

import com.tplink.cloud.bean.ota.result.AppResourceInfo;
import java.util.List;

public class AppResourceParams {
    private String accountId;
    private String appPackageName;
    private List<AppResourceInfo> appResourceCategoryInfoList;
    private String countryCode;
    private String operatingSystem;
    private String osVersion;
    private Integer platformVersionCode;

    public AppResourceParams() {
    }

    public AppResourceParams(List<AppResourceInfo> list, String str, Integer num, String str2, String str3, String str4, String str5) {
        this.appResourceCategoryInfoList = list;
        this.appPackageName = str;
        this.platformVersionCode = num;
        this.countryCode = str2;
        this.operatingSystem = str3;
        this.osVersion = str4;
        this.accountId = str5;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public List<AppResourceInfo> getAppResourceCategoryInfoList() {
        return this.appResourceCategoryInfoList;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getOperatingSystem() {
        return this.operatingSystem;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public Integer getPlatformVersionCode() {
        return this.platformVersionCode;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAppPackageName(String str) {
        this.appPackageName = str;
    }

    public void setAppResourceCategoryInfoList(List<AppResourceInfo> list) {
        this.appResourceCategoryInfoList = list;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setOperatingSystem(String str) {
        this.operatingSystem = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setPlatformVersionCode(Integer num) {
        this.platformVersionCode = num;
    }
}
