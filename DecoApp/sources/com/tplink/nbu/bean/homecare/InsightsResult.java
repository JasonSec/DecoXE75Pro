package com.tplink.nbu.bean.homecare;

import java.util.List;

public class InsightsResult {
    private int elapsedTime;
    private List<WebsiteBean> filterWebsiteList;
    private int totalTime;
    private List<Integer> trafficSlot;
    private List<WebsiteBean> visitWebsiteList;

    public int getElapsedTime() {
        return this.elapsedTime;
    }

    public List<WebsiteBean> getFilterWebsiteList() {
        return this.filterWebsiteList;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public List<Integer> getTrafficSlot() {
        return this.trafficSlot;
    }

    public List<WebsiteBean> getVisitWebsiteList() {
        return this.visitWebsiteList;
    }

    public void setElapsedTime(int i10) {
        this.elapsedTime = i10;
    }

    public void setFilterWebsiteList(List<WebsiteBean> list) {
        this.filterWebsiteList = list;
    }

    public void setTotalTime(int i10) {
        this.totalTime = i10;
    }

    public void setTrafficSlot(List<Integer> list) {
        this.trafficSlot = list;
    }

    public void setVisitWebsiteList(List<WebsiteBean> list) {
        this.visitWebsiteList = list;
    }
}
