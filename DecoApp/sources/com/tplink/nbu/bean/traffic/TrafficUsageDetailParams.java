package com.tplink.nbu.bean.traffic;

public class TrafficUsageDetailParams {
    private String clientId;
    private String dataType;
    private String deviceId;
    private String groupId;
    private TrafficUsagePeriodParams period;
    private String timeZone;

    public TrafficUsageDetailParams() {
    }

    public TrafficUsageDetailParams(String str, String str2, String str3, String str4, String str5, TrafficUsagePeriodParams trafficUsagePeriodParams) {
        this.deviceId = str;
        this.clientId = str2;
        this.groupId = str3;
        this.dataType = str4;
        this.timeZone = str5;
        this.period = trafficUsagePeriodParams;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public TrafficUsagePeriodParams getPeriod() {
        return this.period;
    }

    public String getTimeZone() {
        return this.timeZone;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setDataType(String str) {
        this.dataType = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setPeriod(TrafficUsagePeriodParams trafficUsagePeriodParams) {
        this.period = trafficUsagePeriodParams;
    }

    public void setTimeZone(String str) {
        this.timeZone = str;
    }
}
