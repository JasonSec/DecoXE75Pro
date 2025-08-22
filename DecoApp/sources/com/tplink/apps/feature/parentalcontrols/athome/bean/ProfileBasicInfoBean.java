package com.tplink.apps.feature.parentalcontrols.athome.bean;

import java.io.Serializable;
import java.util.List;

public class ProfileBasicInfoBean implements Serializable {
    private Integer ageWheelPosition;
    private long avatarTimestamp;
    private String avatarType;
    private String customAvatarBase64;
    private String customPath;
    private String profileName;
    private List<String> selectList;

    public ProfileBasicInfoBean() {
    }

    public ProfileBasicInfoBean(String str, Integer num) {
        this.avatarType = str;
        this.ageWheelPosition = num;
    }

    public ProfileBasicInfoBean(String str, Integer num, String str2) {
        this.profileName = str;
        this.ageWheelPosition = num;
        this.avatarType = str2;
    }

    public Integer getAgeWheelPosition() {
        return this.ageWheelPosition;
    }

    public long getAvatarTimestamp() {
        return this.avatarTimestamp;
    }

    public String getAvatarType() {
        return this.avatarType;
    }

    public String getCustomAvatarBase64() {
        return this.customAvatarBase64;
    }

    public String getCustomPath() {
        return this.customPath;
    }

    public String getProfileName() {
        String str = this.profileName;
        return str == null ? "" : str;
    }

    public List<String> getSelectList() {
        return this.selectList;
    }

    public void setAgeWheelPosition(Integer num) {
        this.ageWheelPosition = num;
    }

    public void setAvatarTimestamp(long j10) {
        this.avatarTimestamp = j10;
    }

    public void setAvatarType(String str) {
        this.avatarType = str;
    }

    public void setCustomAvatarBase64(String str) {
        this.customAvatarBase64 = str;
    }

    public void setCustomPath(String str) {
        this.customPath = str;
    }

    public void setProfileName(String str) {
        this.profileName = str;
    }

    public void setSelectList(List<String> list) {
        this.selectList = list;
    }
}
