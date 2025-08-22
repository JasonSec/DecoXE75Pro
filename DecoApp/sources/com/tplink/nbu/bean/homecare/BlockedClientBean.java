package com.tplink.nbu.bean.homecare;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BlockedClientBean {
    @SerializedName("clientBlockedWebsites")
    private List<BlockedWebsiteBean> blockedWebsites;
    private int count;
    private String sourceMac;
    private String sourceName;
    private long updateTime;

    public List<BlockedWebsiteBean> getBlockedWebsites() {
        return this.blockedWebsites;
    }

    public int getCount() {
        return this.count;
    }

    public String getSourceMac() {
        return this.sourceMac;
    }

    public String getSourceName() {
        return this.sourceName;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setBlockedWebsites(List<BlockedWebsiteBean> list) {
        this.blockedWebsites = list;
    }

    public void setCount(int i10) {
        this.count = i10;
    }

    public void setSourceMac(String str) {
        this.sourceMac = str;
    }

    public void setSourceName(String str) {
        this.sourceName = str;
    }

    public void setUpdateTime(long j10) {
        this.updateTime = j10;
    }
}
