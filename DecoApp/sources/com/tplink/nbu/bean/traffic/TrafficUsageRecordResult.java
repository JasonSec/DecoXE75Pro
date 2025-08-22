package com.tplink.nbu.bean.traffic;

public class TrafficUsageRecordResult {
    private long time;
    private long traffic;

    public long getTime() {
        return this.time;
    }

    public long getTraffic() {
        return this.traffic;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setTraffic(long j10) {
        this.traffic = j10;
    }
}
