package com.tplink.nbu.bean.homecare;

public class ProfileAvatarInfoBean {
    private String avatarId;
    private ProfileAvatarUrlBean customAvatarInfo;
    private String profileId;

    public String getAvatarId() {
        return this.avatarId;
    }

    public ProfileAvatarUrlBean getCustomAvatarInfo() {
        return this.customAvatarInfo;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public void setAvatarId(String str) {
        this.avatarId = str;
    }

    public void setCustomAvatarInfo(ProfileAvatarUrlBean profileAvatarUrlBean) {
        this.customAvatarInfo = profileAvatarUrlBean;
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }
}
