package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

import java.io.Serializable;

public class AppBlockListBean implements Serializable {
    private AppIconsBean appIcons;
    private int appId;
    private AppNamesBean appNames;
    private int categoryId;
    private String categoryName;

    private static class AppIconsBean implements Serializable {

        /* renamed from: android  reason: collision with root package name */
        private String f75362android;

        private AppIconsBean() {
        }

        public String getAndroid() {
            return this.f75362android;
        }

        public void setAndroid(String str) {
            this.f75362android = str;
        }
    }

    private static class AppNamesBean implements Serializable {

        /* renamed from: android  reason: collision with root package name */
        private String f75363android;

        private AppNamesBean() {
        }

        public String getAndroid() {
            return this.f75363android;
        }

        public void setAndroid(String str) {
            this.f75363android = str;
        }
    }

    public String getAppIcon() {
        AppIconsBean appIconsBean = this.appIcons;
        if (appIconsBean != null) {
            return appIconsBean.getAndroid();
        }
        return null;
    }

    public AppIconsBean getAppIcons() {
        return this.appIcons;
    }

    public int getAppId() {
        return this.appId;
    }

    public String getAppName() {
        AppNamesBean appNamesBean = this.appNames;
        if (appNamesBean != null) {
            return appNamesBean.getAndroid();
        }
        return null;
    }

    public AppNamesBean getAppNames() {
        return this.appNames;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public void setAppIcon(String str) {
        AppIconsBean appIconsBean = this.appIcons;
        if (appIconsBean != null) {
            appIconsBean.setAndroid(str);
        }
    }

    public void setAppIcons(AppIconsBean appIconsBean) {
        this.appIcons = appIconsBean;
    }

    public void setAppId(int i10) {
        this.appId = i10;
    }

    public void setAppName(String str) {
        AppNamesBean appNamesBean = this.appNames;
        if (appNamesBean != null) {
            appNamesBean.setAndroid(str);
        }
    }

    public void setAppNames(AppNamesBean appNamesBean) {
        this.appNames = appNamesBean;
    }

    public void setCategoryId(int i10) {
        this.categoryId = i10;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }
}
