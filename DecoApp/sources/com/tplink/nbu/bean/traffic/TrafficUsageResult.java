package com.tplink.nbu.bean.traffic;

import java.util.List;

public class TrafficUsageResult {
    private List<TrafficUsageClientResult> clientUsageList;
    private List<TrafficUsageRecordResult> downloadTraffic;
    private TrafficUsagePageResult paginator;
    private long totalDownloadTraffic;
    private long totalUploadTraffic;
    private List<TrafficUsageRecordResult> uploadTraffic;

    public List<TrafficUsageClientResult> getClientUsageList() {
        return this.clientUsageList;
    }

    public List<TrafficUsageRecordResult> getDownloadTraffic() {
        return this.downloadTraffic;
    }

    public TrafficUsagePageResult getPaginator() {
        return this.paginator;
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

    public void setClientUsageList(List<TrafficUsageClientResult> list) {
        this.clientUsageList = list;
    }

    public void setDownloadTraffic(List<TrafficUsageRecordResult> list) {
        this.downloadTraffic = list;
    }

    public void setPaginator(TrafficUsagePageResult trafficUsagePageResult) {
        this.paginator = trafficUsagePageResult;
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
