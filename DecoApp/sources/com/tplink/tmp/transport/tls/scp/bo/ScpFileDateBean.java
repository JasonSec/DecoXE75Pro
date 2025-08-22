package com.tplink.tmp.transport.tls.scp.bo;

import com.google.gson.annotations.SerializedName;

public class ScpFileDateBean {
    @SerializedName("access_time")
    private long accessTime;
    @SerializedName("change_time")
    private long changeTime;

    public ScpFileDateBean() {
    }

    public ScpFileDateBean(long j10, long j11) {
        this.accessTime = j10;
        this.changeTime = j11;
    }

    public long getAccessTime() {
        return this.accessTime;
    }

    public long getChangeTime() {
        return this.changeTime;
    }

    public void setAccessTime(long j10) {
        this.accessTime = j10;
    }

    public void setChangeTime(long j10) {
        this.changeTime = j10;
    }
}
