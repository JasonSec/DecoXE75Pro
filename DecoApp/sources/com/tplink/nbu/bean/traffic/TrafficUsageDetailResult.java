package com.tplink.nbu.bean.traffic;

import java.util.List;

public class TrafficUsageDetailResult {
    private List<TrafficUsageAppResult> appUsageList;
    private List<TrafficUsageCategoryResult> categoryUsageList;
    private List<TrafficUsageRecordResult> downloadTraffic;
    private List<TrafficUsageRecordResult> uploadTraffic;

    public List<TrafficUsageAppResult> getAppUsageList() {
        return this.appUsageList;
    }

    public List<TrafficUsageCategoryResult> getCategoryUsageList() {
        return this.categoryUsageList;
    }

    public List<TrafficUsageRecordResult> getDownloadTraffic() {
        return this.downloadTraffic;
    }

    public List<TrafficUsageRecordResult> getUploadTraffic() {
        return this.uploadTraffic;
    }

    public void setAppUsageList(List<TrafficUsageAppResult> list) {
        this.appUsageList = list;
    }

    public void setCategoryUsageList(List<TrafficUsageCategoryResult> list) {
        this.categoryUsageList = list;
    }

    public void setDownloadTraffic(List<TrafficUsageRecordResult> list) {
        this.downloadTraffic = list;
    }

    public void setUploadTraffic(List<TrafficUsageRecordResult> list) {
        this.uploadTraffic = list;
    }
}
