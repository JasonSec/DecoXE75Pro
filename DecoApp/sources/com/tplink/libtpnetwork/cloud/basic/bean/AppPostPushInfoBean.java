package com.tplink.libtpnetwork.cloud.basic.bean;

public class AppPostPushInfoBean {
    private String appPostPushInfoMd5;
    private long timestamp;

    public AppPostPushInfoBean() {
    }

    public AppPostPushInfoBean(String str, long j10) {
        this.appPostPushInfoMd5 = str;
        this.timestamp = j10;
    }

    public String getAppPostPushInfoMd5() {
        return this.appPostPushInfoMd5;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setAppPostPushInfoMd5(String str) {
        this.appPostPushInfoMd5 = str;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
