package com.tplink.libtpnetwork.cloud.basic.bean;

import java.util.List;

public class AppConfigureParams {
    private String appType;
    private String appVersion;
    private List<String> functionNameList;
    private String userToken;

    public String getAppType() {
        return this.appType;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public List<String> getFunctionNameList() {
        return this.functionNameList;
    }

    public String getUserToken() {
        return this.userToken;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setFunctionNameList(List<String> list) {
        this.functionNameList = list;
    }

    public void setUserToken(String str) {
        this.userToken = str;
    }
}
