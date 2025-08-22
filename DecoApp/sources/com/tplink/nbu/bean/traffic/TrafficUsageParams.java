package com.tplink.nbu.bean.traffic;

public class TrafficUsageParams {
    private String deviceId;
    private String groupId;
    private boolean includeTotalTrafficUsage;
    private TrafficUsagePageParams paginator;
    private TrafficUsagePeriodParams period;
    private String sortType;
    private String timeZone;

    public TrafficUsageParams() {
    }

    public TrafficUsageParams(String str, String str2, String str3, String str4, boolean z10, TrafficUsagePeriodParams trafficUsagePeriodParams, TrafficUsagePageParams trafficUsagePageParams) {
        this.deviceId = str;
        this.groupId = str2;
        this.sortType = str3;
        this.timeZone = str4;
        this.includeTotalTrafficUsage = z10;
        this.period = trafficUsagePeriodParams;
        this.paginator = trafficUsagePageParams;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public TrafficUsagePageParams getPaginator() {
        return this.paginator;
    }

    public TrafficUsagePeriodParams getPeriod() {
        return this.period;
    }

    public String getSortType() {
        return this.sortType;
    }

    public String getTimeZone() {
        return this.timeZone;
    }

    public boolean isIncludeTotalTrafficUsage() {
        return this.includeTotalTrafficUsage;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setIncludeTotalTrafficUsage(boolean z10) {
        this.includeTotalTrafficUsage = z10;
    }

    public void setPaginator(TrafficUsagePageParams trafficUsagePageParams) {
        this.paginator = trafficUsagePageParams;
    }

    public void setPeriod(TrafficUsagePeriodParams trafficUsagePeriodParams) {
        this.period = trafficUsagePeriodParams;
    }

    public void setSortType(String str) {
        this.sortType = str;
    }

    public void setTimeZone(String str) {
        this.timeZone = str;
    }
}
