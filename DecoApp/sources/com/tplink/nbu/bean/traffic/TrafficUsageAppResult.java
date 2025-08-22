package com.tplink.nbu.bean.traffic;

import java.util.List;

public class TrafficUsageAppResult {
    private String appId;
    private String appName;
    private String categoryId;
    private List<TrafficUsageRecordResult> downloadTraffic;
    private long totalDownloadTraffic;
    private long totalUploadTraffic;
    private List<TrafficUsageRecordResult> uploadTraffic;

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public List<TrafficUsageRecordResult> getDownloadTraffic() {
        return this.downloadTraffic;
    }

    public long getTotalDownloadTraffic() {
        return this.totalDownloadTraffic;
    }

    public long getTotalUploadTraffic() {
        return this.totalUploadTraffic;
    }

    public List<TrafficUsageRecordResult> getUploadTraffic() {
        return this.uploadTraffic;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setCategoryId(String str) {
        this.categoryId = str;
    }

    public void setDownloadTraffic(List<TrafficUsageRecordResult> list) {
        this.downloadTraffic = list;
    }

    public void setTotalDownloadTraffic(long j10) {
        this.totalDownloadTraffic = j10;
    }

    public void setTotalUploadTraffic(long j10) {
        this.totalUploadTraffic = j10;
    }

    public void setUploadTraffic(List<TrafficUsageRecordResult> list) {
        this.uploadTraffic = list;
    }
}
