package com.tplink.nbu.bean.homecare;

import java.util.List;

public class ProfileAvatarListResult {
    private Integer avatarSizeLimit;
    private List<ProfileAvatarInfoBean> profileAvatarList;

    public Integer getAvatarSizeLimit() {
        return this.avatarSizeLimit;
    }

    public List<ProfileAvatarInfoBean> getProfileAvatarList() {
        return this.profileAvatarList;
    }

    public void setAvatarSizeLimit(Integer num) {
        this.avatarSizeLimit = num;
    }

    public void setProfileAvatarList(List<ProfileAvatarInfoBean> list) {
        this.profileAvatarList = list;
    }
}
