package com.tplink.nbu.bean.homecare;

public class AdFilteringUrlBean {
    private long createDate;
    private String sourceMac;
    private String sourceName;
    private String url;

    public long getCreateDate() {
        return this.createDate;
    }

    public String getSourceMac() {
        return this.sourceMac;
    }

    public String getSourceName() {
        return this.sourceName;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCreateDate(long j10) {
        this.createDate = j10;
    }

    public void setSourceMac(String str) {
        this.sourceMac = str;
    }

    public void setSourceName(String str) {
        this.sourceName = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
