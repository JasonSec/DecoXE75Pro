package com.tplink.apps.feature.parentalcontrols.athome.bean;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CategoryAndAppBean implements Comparable<CategoryAndAppBean>, Serializable {
    private String appIcon;
    private String appId;
    private List<String> appIdList;
    private List<ProfileAppMetadata> appList;
    private String appName;
    private String categoryId;
    private String categoryName;
    private boolean isCategory;
    private boolean isFolded;

    public CategoryAndAppBean() {
        this.appList = new ArrayList();
        this.appIdList = new ArrayList();
    }

    public CategoryAndAppBean(ProfileAppMetadata profileAppMetadata) {
        this.appList = new ArrayList();
        this.appIdList = new ArrayList();
        this.isCategory = false;
        this.categoryId = profileAppMetadata.getCategoryId();
        this.categoryName = profileAppMetadata.getCategoryName();
        this.appId = profileAppMetadata.getAppId();
        this.appName = profileAppMetadata.getAppName();
        this.appIcon = profileAppMetadata.getAppIcon();
    }

    public CategoryAndAppBean(CategoryAndAppBean categoryAndAppBean) {
        this.appList = new ArrayList();
        this.appIdList = new ArrayList();
        this.isCategory = categoryAndAppBean.isCategory();
        this.isFolded = categoryAndAppBean.isFolded();
        this.categoryId = categoryAndAppBean.getCategoryId();
        this.categoryName = categoryAndAppBean.getCategoryName();
        this.appList.addAll(categoryAndAppBean.getAppList());
        this.appIdList.addAll(categoryAndAppBean.getAppIdList());
        this.appId = categoryAndAppBean.getAppId();
        this.appName = categoryAndAppBean.getAppName();
        this.appIcon = categoryAndAppBean.getAppIcon();
    }

    public CategoryAndAppBean(String str, String str2) {
        this.appList = new ArrayList();
        this.appIdList = new ArrayList();
        this.isCategory = true;
        this.isFolded = true;
        this.categoryId = str;
        this.categoryName = str2;
    }

    public int compareTo(CategoryAndAppBean categoryAndAppBean) {
        return Integer.compare(g.b(getCategoryId()), g.b(categoryAndAppBean.getCategoryId()));
    }

    public String getAppIcon() {
        return this.appIcon;
    }

    public String getAppId() {
        return this.appId;
    }

    public List<String> getAppIdList() {
        return this.appIdList;
    }

    public List<ProfileAppMetadata> getAppList() {
        return this.appList;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public boolean isCategory() {
        return this.isCategory;
    }

    public boolean isCategorySelect(ProfileDpiAppAllow profileDpiAppAllow) {
        boolean z10 = false;
        if (profileDpiAppAllow == null) {
            return false;
        }
        if (profileDpiAppAllow.getCategoryList() != null) {
            z10 = profileDpiAppAllow.getCategoryList().contains(getCategoryId());
        }
        return profileDpiAppAllow.getAppList() != null ? z10 | (!Collections.disjoint(profileDpiAppAllow.getAppList(), getAppIdList())) : z10;
    }

    public boolean isCategorySelect(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        boolean z10 = false;
        if (profileDpiAppLimitRule == null) {
            return false;
        }
        if (profileDpiAppLimitRule.getCategoryList() != null) {
            z10 = profileDpiAppLimitRule.getCategoryList().contains(getCategoryId());
        }
        return profileDpiAppLimitRule.getAppList() != null ? z10 | (!Collections.disjoint(profileDpiAppLimitRule.getAppList(), getAppIdList())) : z10;
    }

    public boolean isFolded() {
        return this.isFolded;
    }

    public void setAppIcon(String str) {
        this.appIcon = str;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppIdList(List<String> list) {
        this.appIdList = list;
    }

    public void setAppList(List<ProfileAppMetadata> list) {
        this.appList = list;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setCategory(boolean z10) {
        this.isCategory = z10;
    }

    public void setCategoryId(String str) {
        this.categoryId = str;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public void setFolded(boolean z10) {
        this.isFolded = z10;
    }
}
