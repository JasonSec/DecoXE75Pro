package com.tplink.nbu.bean.traffic;

public class TrafficUsageClientResult {
    private String clientId;
    private String clientName;
    private String clientType;
    private boolean iotDevice;
    private long totalDownloadTraffic;
    private long totalUploadTraffic;

    public String getClientId() {
        return this.clientId;
    }

    public String getClientName() {
        return this.clientName;
    }

    public String getClientType() {
        return this.clientType;
    }

    public long getTotalDownloadTraffic() {
        return this.totalDownloadTraffic;
    }

    public long getTotalUploadTraffic() {
        return this.totalUploadTraffic;
    }

    public boolean isIotDevice() {
        return this.iotDevice;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setClientName(String str) {
        this.clientName = str;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setIotDevice(boolean z10) {
        this.iotDevice = z10;
    }

    public void setTotalDownloadTraffic(long j10) {
        this.totalDownloadTraffic = j10;
    }

    public void setTotalUploadTraffic(long j10) {
        this.totalUploadTraffic = j10;
    }
}
