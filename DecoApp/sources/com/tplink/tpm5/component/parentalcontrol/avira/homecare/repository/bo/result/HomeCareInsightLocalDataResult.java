package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareCategoryAppBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareWebsiteBean;
import java.util.List;

public class HomeCareInsightLocalDataResult {
    @SerializedName("filter_website_list")
    private List<HomeCareWebsiteBean> filterWebsiteList;
    @SerializedName("online_time")
    private int onlineTime;
    @SerializedName("used_app_list")
    private List<HomeCareAppBean> usedAppList;
    @SerializedName("used_category_list")
    private List<HomeCareCategoryAppBean> usedCategoryList;
    @SerializedName("visit_website_list")
    private List<HomeCareWebsiteBean> visitWebsiteList;

    public List<HomeCareWebsiteBean> getFilterWebsiteList() {
        return this.filterWebsiteList;
    }

    public int getOnlineTime() {
        return this.onlineTime;
    }

    public List<HomeCareAppBean> getUsedAppList() {
        return this.usedAppList;
    }

    public List<HomeCareCategoryAppBean> getUsedCategoryList() {
        return this.usedCategoryList;
    }

    public List<HomeCareWebsiteBean> getVisitWebsiteList() {
        return this.visitWebsiteList;
    }

    public void setFilterWebsiteList(List<HomeCareWebsiteBean> list) {
        this.filterWebsiteList = list;
    }

    public void setOnlineTime(int i10) {
        this.onlineTime = i10;
    }

    public void setUsedAppList(List<HomeCareAppBean> list) {
        this.usedAppList = list;
    }

    public void setUsedCategoryList(List<HomeCareCategoryAppBean> list) {
        this.usedCategoryList = list;
    }

    public void setVisitWebsiteList(List<HomeCareWebsiteBean> list) {
        this.visitWebsiteList = list;
    }
}
