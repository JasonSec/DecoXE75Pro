package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.WebsiteBean;
import java.util.List;

public class InsightLocalDataResult {
    @SerializedName("filter_website_list")
    private List<WebsiteBean> filterWebsiteList;
    @SerializedName("online_time")
    private int onlineTime;
    @SerializedName("total_time")
    private int totalTime;
    @SerializedName("visit_website_list")
    private List<WebsiteBean> visitWebsiteList;

    public List<WebsiteBean> getFilterWebsiteList() {
        return this.filterWebsiteList;
    }

    public int getOnlineTime() {
        return this.onlineTime;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public List<WebsiteBean> getVisitWebsiteList() {
        return this.visitWebsiteList;
    }

    public void setFilterWebsiteList(List<WebsiteBean> list) {
        this.filterWebsiteList = list;
    }

    public void setOnlineTime(int i10) {
        this.onlineTime = i10;
    }

    public void setTotalTime(int i10) {
        this.totalTime = i10;
    }

    public void setVisitWebsiteList(List<WebsiteBean> list) {
        this.visitWebsiteList = list;
    }
}
