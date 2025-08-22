package com.tplink.base.entity.wireless.roaming;

import java.io.Serializable;

public class RoamingInfo implements Serializable {
    private Integer accessStrength;
    private String bssid;
    private Integer currentStrength;
    private FrequencyType frequencyType;
    private Long lossPackageNum;
    private Long roamingDuration;
    private String ssid;
    private RoamingInfoType type;

    public RoamingInfo() {
    }

    public RoamingInfo(FrequencyType frequencyType2, String str, String str2, Integer num, Integer num2) {
        this.type = RoamingInfoType.UPDATE;
        this.frequencyType = frequencyType2;
        this.ssid = str;
        this.bssid = str2;
        this.accessStrength = num;
        this.currentStrength = num2;
    }

    public RoamingInfo(Long l10, Long l11) {
        this.type = RoamingInfoType.ADD;
        this.lossPackageNum = l10;
        this.roamingDuration = l11;
    }

    public Integer getAccessStrength() {
        return this.accessStrength;
    }

    public String getBssid() {
        return this.bssid;
    }

    public Integer getCurrentStrength() {
        return this.currentStrength;
    }

    public FrequencyType getFrequencyType() {
        return this.frequencyType;
    }

    public Long getLossPackageNum() {
        return this.lossPackageNum;
    }

    public Long getRoamingDuration() {
        return this.roamingDuration;
    }

    public String getSsid() {
        return this.ssid;
    }

    public RoamingInfoType getType() {
        return this.type;
    }

    public void setAccessStrength(Integer num) {
        this.accessStrength = num;
    }

    public void setBssid(String str) {
        this.bssid = str;
    }

    public void setCurrentStrength(Integer num) {
        this.currentStrength = num;
    }

    public void setFrequencyType(FrequencyType frequencyType2) {
        this.frequencyType = frequencyType2;
    }

    public void setLossPackageNum(Long l10) {
        this.lossPackageNum = l10;
    }

    public void setRoamingDuration(Long l10) {
        this.roamingDuration = l10;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setType(RoamingInfoType roamingInfoType) {
        this.type = roamingInfoType;
    }
}
