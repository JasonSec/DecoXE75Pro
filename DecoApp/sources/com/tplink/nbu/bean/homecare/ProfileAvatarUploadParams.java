package com.tplink.nbu.bean.homecare;

public class ProfileAvatarUploadParams {
    private String avatarId;
    private ProfileAvatarEncryptionInfoBean customAvatarInfo;
    private String deviceId;
    private String profileId;

    public ProfileAvatarUploadParams() {
    }

    public ProfileAvatarUploadParams(String str, String str2, String str3, ProfileAvatarEncryptionInfoBean profileAvatarEncryptionInfoBean) {
        this.deviceId = str;
        this.profileId = str2;
        this.avatarId = str3;
        this.customAvatarInfo = profileAvatarEncryptionInfoBean;
    }

    public String getAvatarId() {
        return this.avatarId;
    }

    public ProfileAvatarEncryptionInfoBean getCustomAvatarInfo() {
        return this.customAvatarInfo;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public void setAvatarId(String str) {
        this.avatarId = str;
    }

    public void setCustomAvatarInfo(ProfileAvatarEncryptionInfoBean profileAvatarEncryptionInfoBean) {
        this.customAvatarInfo = profileAvatarEncryptionInfoBean;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }
}
