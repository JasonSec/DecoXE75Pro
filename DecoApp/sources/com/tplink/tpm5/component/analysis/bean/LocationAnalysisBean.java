package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class LocationAnalysisBean {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    @SerializedName("nickname")
    private NicknameBean nicknameBean;
    @SerializedName("software_ver")
    private String softwareVer;

    public static class NicknameBean {
        @SerializedName("custom_nickname")
        @JsonAdapter(Base64TypeAdapter.class)
        private String customNickname;
        @SerializedName("nickname")
        private String nickname;

        public NicknameBean(String str, String str2) {
            this.nickname = str;
            this.customNickname = str2;
        }

        public String getCustomNickname() {
            return this.customNickname;
        }

        public String getNickname() {
            return this.nickname;
        }

        public void setCustomNickname(String str) {
            this.customNickname = str;
        }

        public void setNickname(String str) {
            this.nickname = str;
        }
    }

    public LocationAnalysisBean(String str, NicknameBean nicknameBean2) {
        this.deviceModel = str;
        this.nicknameBean = nicknameBean2;
    }

    public LocationAnalysisBean(String str, String str2, NicknameBean nicknameBean2) {
        this.deviceModel = str;
        this.hardwareVer = str2;
        this.nicknameBean = nicknameBean2;
    }

    public LocationAnalysisBean(String str, String str2, String str3) {
        this.deviceModel = str;
        this.hardwareVer = str2;
        this.softwareVer = str3;
    }

    public LocationAnalysisBean(String str, String str2, String str3, NicknameBean nicknameBean2) {
        this.deviceModel = str;
        this.hardwareVer = str2;
        this.softwareVer = str3;
        this.nicknameBean = nicknameBean2;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public NicknameBean getNicknameBean() {
        return this.nicknameBean;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setNicknameBean(NicknameBean nicknameBean2) {
        this.nicknameBean = nicknameBean2;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }
}
