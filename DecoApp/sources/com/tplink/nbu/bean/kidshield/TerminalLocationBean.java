package com.tplink.nbu.bean.kidshield;

public class TerminalLocationBean {
    private double latitude;
    private double longitude;
    private long timestamp;

    public TerminalLocationBean() {
    }

    public TerminalLocationBean(double d10, double d11, long j10) {
        this.latitude = d10;
        this.longitude = d11;
        this.timestamp = j10;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setLatitude(double d10) {
        this.latitude = d10;
    }

    public void setLongitude(double d10) {
        this.longitude = d10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
