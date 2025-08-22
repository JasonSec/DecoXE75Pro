package com.tplink.nbu.bean.homecare;

public class ProfileAvatarEncryptionInfoBean {
    private String clientEncryption;
    private String clientEncryptionDataKey;
    private String compatibility;
    private String contentType;

    public ProfileAvatarEncryptionInfoBean() {
    }

    public ProfileAvatarEncryptionInfoBean(String str, String str2, String str3, String str4) {
        this.clientEncryptionDataKey = str;
        this.clientEncryption = str2;
        this.compatibility = str3;
        this.contentType = str4;
    }

    public String getClientEncryption() {
        return this.clientEncryption;
    }

    public String getClientEncryptionDataKey() {
        return this.clientEncryptionDataKey;
    }

    public String getCompatibility() {
        return this.compatibility;
    }

    public String getContentType() {
        return this.contentType;
    }

    public void setClientEncryption(String str) {
        this.clientEncryption = str;
    }

    public void setClientEncryptionDataKey(String str) {
        this.clientEncryptionDataKey = str;
    }

    public void setCompatibility(String str) {
        this.compatibility = str;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }
}
