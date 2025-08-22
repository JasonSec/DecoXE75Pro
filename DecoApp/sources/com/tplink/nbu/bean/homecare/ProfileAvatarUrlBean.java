package com.tplink.nbu.bean.homecare;

public class ProfileAvatarUrlBean {
    private String avatarUrl;
    private long avatarUrlExpiredTime;
    private String encryptionDataKey;

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public long getAvatarUrlExpiredTime() {
        return this.avatarUrlExpiredTime;
    }

    public String getEncryptionDataKey() {
        return this.encryptionDataKey;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setAvatarUrlExpiredTime(long j10) {
        this.avatarUrlExpiredTime = j10;
    }

    public void setEncryptionDataKey(String str) {
        this.encryptionDataKey = str;
    }
}
