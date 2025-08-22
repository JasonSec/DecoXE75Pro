package com.tplink.nbu.bean.homecare;

import com.google.gson.annotations.SerializedName;

public class SecurityEventBean {
    private String attackType;
    @SerializedName("time")
    private long createTime;
    private String sourceIp;
    private String sourceMac;
    private String targetIp;

    public String getAttackType() {
        return this.attackType;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getSourceIp() {
        return this.sourceIp;
    }

    public String getSourceMac() {
        return this.sourceMac;
    }

    public String getTargetIp() {
        return this.targetIp;
    }

    public void setAttackType(String str) {
        this.attackType = str;
    }

    public void setCreateTime(long j10) {
        this.createTime = j10;
    }

    public void setSourceIp(String str) {
        this.sourceIp = str;
    }

    public void setSourceMac(String str) {
        this.sourceMac = str;
    }

    public void setTargetIp(String str) {
        this.targetIp = str;
    }
}
