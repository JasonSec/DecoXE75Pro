package com.tplink.nbu.bean.homecare;

import java.util.List;

public class ProfileAvatarListParams {
    private String deviceId;
    private List<ProfileAvatarParams> profileList;

    public static class ProfileAvatarParams {
        private long appLastUpdateTimestamp;
        private String profileId;

        public ProfileAvatarParams() {
        }

        public ProfileAvatarParams(String str, long j10) {
            this.profileId = str;
            this.appLastUpdateTimestamp = j10;
        }

        public long getAppLastUpdateTimestamp() {
            return this.appLastUpdateTimestamp;
        }

        public String getProfileId() {
            return this.profileId;
        }

        public void setAppLastUpdateTimestamp(long j10) {
            this.appLastUpdateTimestamp = j10;
        }

        public void setProfileId(String str) {
            this.profileId = str;
        }
    }

    public ProfileAvatarListParams() {
    }

    public ProfileAvatarListParams(String str, List<ProfileAvatarParams> list) {
        this.deviceId = str;
        this.profileList = list;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public List<ProfileAvatarParams> getProfileList() {
        return this.profileList;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setProfileList(List<ProfileAvatarParams> list) {
        this.profileList = list;
    }
}
