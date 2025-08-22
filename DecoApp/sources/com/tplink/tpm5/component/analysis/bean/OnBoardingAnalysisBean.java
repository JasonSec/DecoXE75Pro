package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class OnBoardingAnalysisBean {
    @SerializedName("agent_connection_type")
    private String agentConnectionType;
    @SerializedName("device_model")
    private String deviceModel;
    private String dialType;
    private String entry;
    private String foundDevice;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    @SerializedName("ipv6")
    private IpInfoAnalysisBean ipInfoAnalysisBean;
    private Boolean isConfiguredIptvVlan;
    private Boolean isModifiedMacAddress;
    private String onboardingType;
    private EnumOperationMode operationMode;
    @SerializedName("password_strength")
    private WirelessPasswordStrengthAnalysisBean passwordStrength;
    @SerializedName("software_ver")
    private String softwareVer;
    @SerializedName("special_device")
    private List<String> specialDeviceList;
    private long time;

    @Retention(RetentionPolicy.SOURCE)
    public @interface APEntry {
        public static final String AUTO = "auto";
        public static final String BLUETOOTH = "bluetooth";
        public static final String MANUAL = "manual";
        public static final String QRCODE = "QRcode";
    }

    public static class WirelessPasswordStrengthAnalysisBean {
        private String band6;
        private String main;
        private String mlo;

        public WirelessPasswordStrengthAnalysisBean() {
        }

        public WirelessPasswordStrengthAnalysisBean(String str) {
            this.main = str;
        }

        public WirelessPasswordStrengthAnalysisBean(String str, String str2, String str3) {
            initPasswordStrength(str, str2, str3);
        }

        private void initPasswordStrength(String str, String str2, String str3) {
            if (str != null) {
                this.main = PwdLUDSScoreUtil.r(str).name().toLowerCase();
            }
            if (str2 != null) {
                this.band6 = PwdLUDSScoreUtil.r(str2).name().toLowerCase();
            }
            if (str3 != null) {
                this.mlo = PwdLUDSScoreUtil.r(str3).name().toLowerCase();
            }
        }

        public String getBand6() {
            return this.band6;
        }

        public String getMain() {
            return this.main;
        }

        public String getMlo() {
            return this.mlo;
        }

        public void setBand6(String str) {
            this.band6 = str;
        }

        public void setMain(String str) {
            this.main = str;
        }

        public void setMlo(String str) {
            this.mlo = str;
        }
    }

    public String getAgentConnectionType() {
        return this.agentConnectionType;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDialType() {
        return this.dialType;
    }

    public String getEntry() {
        return this.entry;
    }

    public String getFoundDevice() {
        return this.foundDevice;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public IpInfoAnalysisBean getIpInfoAnalysisBean() {
        return this.ipInfoAnalysisBean;
    }

    public String getOnboardingType() {
        return this.onboardingType;
    }

    public EnumOperationMode getOperationMode() {
        return this.operationMode;
    }

    public WirelessPasswordStrengthAnalysisBean getPasswordStrength() {
        return this.passwordStrength;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public List<String> getSpecialDeviceList() {
        return this.specialDeviceList;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isConfigureIptvVlan() {
        return this.isConfiguredIptvVlan.booleanValue();
    }

    public boolean isModifiedMacAddress() {
        return this.isModifiedMacAddress.booleanValue();
    }

    public void setAgentConnectionType(String str) {
        this.agentConnectionType = str;
    }

    public void setConfigureIptvVlan(boolean z10) {
        this.isConfiguredIptvVlan = Boolean.valueOf(z10);
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setEntry(String str) {
        this.entry = str;
    }

    public void setFoundDevice(String str) {
        this.foundDevice = str;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setIpInfoAnalysisBean(IpInfoAnalysisBean ipInfoAnalysisBean2) {
        this.ipInfoAnalysisBean = ipInfoAnalysisBean2;
    }

    public void setModifiedMacAddress(boolean z10) {
        this.isModifiedMacAddress = Boolean.valueOf(z10);
    }

    public void setOnboardingType(String str) {
        this.onboardingType = str;
    }

    public void setOperationMode(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }

    public void setPasswordStrength(WirelessPasswordStrengthAnalysisBean wirelessPasswordStrengthAnalysisBean) {
        this.passwordStrength = wirelessPasswordStrengthAnalysisBean;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }

    public void setSpecialDeviceList(List<String> list) {
        this.specialDeviceList = list;
    }

    public void setSpecialDeviceList(boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add("poe");
        }
        if (z11) {
            arrayList.add("outdoor");
        }
        this.specialDeviceList = arrayList;
    }

    public void setTime(long j10) {
        this.time = j10;
    }
}
