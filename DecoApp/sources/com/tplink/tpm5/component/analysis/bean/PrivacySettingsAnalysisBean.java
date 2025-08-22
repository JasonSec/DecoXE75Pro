package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class PrivacySettingsAnalysisBean {
    @SerializedName("privacy_setting_info")
    private PrivacySettingsInfoAnalysisBean privacySettingInfo;

    public static class PrivacySettingsInfoAnalysisBean {
        @SerializedName("app_cloud_enable")
        boolean appCloudEnable;
        @SerializedName("device_enable")
        boolean deviceEnable;

        public PrivacySettingsInfoAnalysisBean() {
        }

        public PrivacySettingsInfoAnalysisBean(boolean z10, boolean z11) {
            this.appCloudEnable = z10;
            this.deviceEnable = z11;
        }

        public boolean isAppCloudEnable() {
            return this.appCloudEnable;
        }

        public boolean isDeviceEnable() {
            return this.deviceEnable;
        }

        public void setAppCloudEnable(boolean z10) {
            this.appCloudEnable = z10;
        }

        public void setDeviceEnable(boolean z10) {
            this.deviceEnable = z10;
        }

        public String toString() {
            return b.a().z(this);
        }
    }

    public PrivacySettingsAnalysisBean() {
    }

    public PrivacySettingsAnalysisBean(PrivacySettingsInfoAnalysisBean privacySettingsInfoAnalysisBean) {
        this.privacySettingInfo = privacySettingsInfoAnalysisBean;
    }

    public PrivacySettingsInfoAnalysisBean getPrivacySettingInfo() {
        return this.privacySettingInfo;
    }

    public void setPrivacySettingInfo(PrivacySettingsInfoAnalysisBean privacySettingsInfoAnalysisBean) {
        this.privacySettingInfo = privacySettingsInfoAnalysisBean;
    }

    public String toString() {
        return b.a().z(this);
    }
}
