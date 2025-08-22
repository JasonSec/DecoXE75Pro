package com.tplink.nbu.bean.homecare;

import java.util.List;

public class ProfileAvatarUpdateParams {
    private String deviceId;
    private List<String> profileIdList;

    public ProfileAvatarUpdateParams() {
    }

    public ProfileAvatarUpdateParams(String str, List<String> list) {
        this.deviceId = str;
        this.profileIdList = list;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public List<String> getProfileIdList() {
        return this.profileIdList;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setProfileIdList(List<String> list) {
        this.profileIdList = list;
    }
}
