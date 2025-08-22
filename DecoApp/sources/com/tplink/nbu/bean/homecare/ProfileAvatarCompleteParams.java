package com.tplink.nbu.bean.homecare;

public class ProfileAvatarCompleteParams {
    private String deviceId;
    private String digest;
    private String profileId;
    private String uid;

    public ProfileAvatarCompleteParams() {
    }

    public ProfileAvatarCompleteParams(String str, String str2, String str3, String str4) {
        this.uid = str;
        this.deviceId = str2;
        this.profileId = str3;
        this.digest = str4;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDigest() {
        return this.digest;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public String getUid() {
        return this.uid;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDigest(String str) {
        this.digest = str;
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }
}
