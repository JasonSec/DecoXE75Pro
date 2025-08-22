package com.tplink.nbu.bean.homecare;

import java.util.List;

public class AdFilteringInsight {
    private List<BlockedClientBean> blockedClientDevices;
    private List<BlockedWebsiteBean> blockedWebsites;
    private List<Integer> countInRecent7daysList;
    private int totalCountInRecent7days;

    public List<BlockedClientBean> getBlockedClientDevices() {
        return this.blockedClientDevices;
    }

    public List<BlockedWebsiteBean> getBlockedWebsites() {
        return this.blockedWebsites;
    }

    public List<Integer> getCountInRecent7daysList() {
        return this.countInRecent7daysList;
    }

    public int getTotalCountInRecent7days() {
        return this.totalCountInRecent7days;
    }

    public void setBlockedClientDevices(List<BlockedClientBean> list) {
        this.blockedClientDevices = list;
    }

    public void setBlockedWebsites(List<BlockedWebsiteBean> list) {
        this.blockedWebsites = list;
    }

    public void setCountInRecent7daysList(List<Integer> list) {
        this.countInRecent7daysList = list;
    }

    public void setTotalCountInRecent7days(int i10) {
        this.totalCountInRecent7days = i10;
    }
}
