package com.tplink.tpm5.component.quicksetup.bean;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.quicksetup.repository.bo.ComponentExtraInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetComboBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetCpeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetVLanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;

public class MeshInfoBean {
    private String currentBSSID;
    private OnboardingDeviceModel detectDeviceModel;
    private EnumOperationMode detectDeviceOnBoardingMode;
    private String dslMode;
    private String frontModem;
    private InternetComboBean internetComboBean;
    private InternetCpeBean internetCpeBean;
    private boolean isCheckEponymousSuccess;
    private boolean isWifiSock;
    private QsIspBean isp;
    private String masterInternetStatus;
    private Integer mtuSize;
    private QsNegotiationResult negotiationResult;
    private String passwordWifiOnBoarding;
    private String ssidWifiOnBoarding;
    private Boolean supportMtuSize;
    private String tipMessage;
    private int tipType;
    private Boolean usernameAppendSupported;
    private InternetVLanBean vlanBean;

    public MeshInfoBean() {
    }

    public MeshInfoBean(QsNegotiationResult qsNegotiationResult) {
        this.negotiationResult = qsNegotiationResult;
    }

    public String getCurrentBSSID() {
        return this.currentBSSID;
    }

    public QsIspBean getDefaultIspInfo() {
        return this.isp;
    }

    public OnboardingDeviceModel getDetectDeviceModel() {
        return this.detectDeviceModel;
    }

    public EnumOperationMode getDetectDeviceOnBoardingMode() {
        return this.detectDeviceOnBoardingMode;
    }

    public String getDeviceModel() {
        QsNegotiationResult qsNegotiationResult = this.negotiationResult;
        if (qsNegotiationResult == null || qsNegotiationResult.getExtraInfo() == null) {
            return null;
        }
        return this.negotiationResult.getExtraInfo().getDeviceModel();
    }

    public int getDeviceVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.DEVICE);
    }

    public int getDsLiteVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.DS_LITE);
    }

    public String getDslMode() {
        return this.dslMode;
    }

    public ComponentExtraInfoBean getExtraInfoBean() {
        return this.negotiationResult.getExtraInfo();
    }

    public String getFrontModem() {
        return this.frontModem;
    }

    public InternetComboBean getInternetComboBean() {
        return this.internetComboBean;
    }

    public InternetCpeBean getInternetCpeBean() {
        return this.internetCpeBean;
    }

    public int getL2tpVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.L2TP);
    }

    public int getMacCloneVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.MAC_CLONE);
    }

    public String getMasterInternetStatus() {
        return this.masterInternetStatus;
    }

    public Integer getMtuSize() {
        return this.mtuSize;
    }

    public QsNegotiationResult getNegotiationResult() {
        return this.negotiationResult;
    }

    public int getOnBoardingVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP);
    }

    public String getPasswordWifiOnBoarding() {
        return this.passwordWifiOnBoarding;
    }

    public int getPppoeServiceVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.PPPOE_SERVICE);
    }

    public int getPptpVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.PPTP);
    }

    public String getSsidWifiOnBoarding() {
        return this.ssidWifiOnBoarding;
    }

    public Boolean getSupportMtuSize() {
        return this.supportMtuSize;
    }

    public int getSupportREModelVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.QS_SUPPORT_RE_MODEL);
    }

    public String getTipMessage() {
        return this.tipMessage;
    }

    public int getTipType() {
        return this.tipType;
    }

    public Boolean getUsernameAppendSupported() {
        return this.usernameAppendSupported;
    }

    public int getV6PlusVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.V6_PLUS);
    }

    public InternetVLanBean getVlanBean() {
        return this.vlanBean;
    }

    public int getVlanVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.VLAN);
    }

    public int getWanVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.WAN);
    }

    public int getWirelessVersion() {
        return this.negotiationResult.getComponentVersion(EnumComponent.WIRELESS);
    }

    public boolean is6rdSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.IPV6_6RD) > 0;
    }

    public boolean isAPModeEnable() {
        return this.negotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP_AP_MODE) > 0;
    }

    public boolean isAfcSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.AFC) > 0;
    }

    public boolean isAvsSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.ALEXA_VOICE_SERVICE) > 0;
    }

    public boolean isCheckEponymousSuccess() {
        return this.isCheckEponymousSuccess;
    }

    public boolean isConfigBackupSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.CONFIG_BACKUP) > 0;
    }

    public boolean isCpeModeEnable() {
        return this.negotiationResult.getComponentVersion(EnumComponent.MOBILE_CPE) > 0;
    }

    public boolean isDSLiteDSLiteTypeSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.DS_LITE) >= 3;
    }

    public boolean isDataAnalysisEnableSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.DATA_ANALYSIS) > 0;
    }

    public boolean isDectSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.DECT) > 0;
    }

    public boolean isDefaultApModeSetup() {
        return isAPModeEnable() && getExtraInfoBean() != null && getExtraInfoBean().getOperationMode() == EnumOperationMode.MODE_AP;
    }

    public boolean isDsLiteSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.DS_LITE) > 0;
    }

    public boolean isDslModeEnable() {
        return this.negotiationResult.getComponentVersion(EnumComponent.DSL_QUICK_SETUP) > 0;
    }

    public boolean isEasyMeshQuickSetupSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.EASY_MESH_QUICK_SETUP) > 0;
    }

    public boolean isEnableAutoUpdate() {
        return this.negotiationResult.getComponentVersion(EnumComponent.FIRMWARE_AUTO) > 0;
    }

    public boolean isFapIptvPortSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.FAP_IPTV_PORT) > 0;
    }

    public boolean isIspOnBoarding() {
        return this.negotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP_ISP) >= 1;
    }

    public boolean isJapanRegion() {
        QsNegotiationResult qsNegotiationResult = this.negotiationResult;
        return (qsNegotiationResult == null || qsNegotiationResult.getExtraInfo() == null || this.negotiationResult.getExtraInfo().getRegion() == null || !RegionCode.JP.getRegionCode().equals(this.negotiationResult.getExtraInfo().getRegion().getDevice())) ? false : true;
    }

    public boolean isLocationCustomSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.LOCATION_CUSTOM) > 0;
    }

    public boolean isPinSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.PIN) > 0;
    }

    public boolean isQuickSetupIPv6Support() {
        return this.negotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP_IPV6) > 0;
    }

    public boolean isRegionSupport() {
        return (this.negotiationResult.getExtraInfo() == null || this.negotiationResult.getExtraInfo().getSupportRegion() == null || this.negotiationResult.getExtraInfo().getSupportRegion().intValue() != 1) ? false : true;
    }

    public boolean isSyncConfigSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.SYNC_CONFIG) > 0;
    }

    public boolean isTelephonySupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.TELEPHONY) > 0;
    }

    public boolean isV6PlusCarrierSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.V6_PLUS) >= 2;
    }

    public boolean isV6PlusSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.V6_PLUS) > 0;
    }

    public boolean isVodafoneCoBrand() {
        ProviderExtraBean extraIsp = this.negotiationResult.getExtraInfo() == null ? null : this.negotiationResult.getExtraInfo().getExtraIsp();
        return extraIsp != null && ("nzvdf".equals(extraIsp.getProvider()) || "One NZ".equals(extraIsp.getProvider()));
    }

    public boolean isWanIspSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.WAN_ISP) > 0;
    }

    public boolean isWifiSock() {
        return this.isWifiSock;
    }

    public boolean isWifiStatusSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.WIFI_STATUS) > 0;
    }

    public boolean isWireless6gSyncAfcSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.WIRELESS_6G_SYNC_AFC) > 0;
    }

    public boolean isWirelessBand6gSupport() {
        return this.negotiationResult.getComponentVersion(EnumComponent.WIRELESS_BAND_6G) > 0;
    }

    public boolean isWirelessMloSupport() {
        return false;
    }

    public void setCheckEponymousSuccess(boolean z10) {
        this.isCheckEponymousSuccess = z10;
    }

    public void setCurrentBSSID(String str) {
        this.currentBSSID = str;
    }

    public void setDefaultIspInfo(QsIspBean qsIspBean) {
        this.isp = qsIspBean;
    }

    public void setDetectDeviceModel(OnboardingDeviceModel onboardingDeviceModel) {
        this.detectDeviceModel = onboardingDeviceModel;
    }

    public void setDetectDeviceOnBoardingMode(EnumOperationMode enumOperationMode) {
        this.detectDeviceOnBoardingMode = enumOperationMode;
    }

    public void setDslMode(String str) {
        this.dslMode = str;
    }

    public void setFrontModem(String str) {
        this.frontModem = str;
    }

    public void setInternetComboBean(InternetComboBean internetComboBean2) {
        this.internetComboBean = internetComboBean2;
    }

    public void setInternetCpeBean(InternetCpeBean internetCpeBean2) {
        this.internetCpeBean = internetCpeBean2;
    }

    public void setMasterInternetStatus(String str) {
        this.masterInternetStatus = str;
    }

    public void setMtuSize(Integer num) {
        this.mtuSize = num;
    }

    public void setNegotiationResult(QsNegotiationResult qsNegotiationResult) {
        this.negotiationResult = qsNegotiationResult;
    }

    public void setPasswordWifiOnBoarding(String str) {
        this.passwordWifiOnBoarding = str;
    }

    public void setSsidWifiOnBoarding(String str) {
        this.ssidWifiOnBoarding = str;
    }

    public void setSupportMtuSize(Boolean bool) {
        this.supportMtuSize = bool;
    }

    public void setTipMessage(String str) {
        this.tipMessage = str;
    }

    public void setTipType(int i10) {
        this.tipType = i10;
    }

    public void setUsernameAppendSupported(Boolean bool) {
        this.usernameAppendSupported = bool;
    }

    public void setVlanBean(InternetVLanBean internetVLanBean) {
        this.vlanBean = internetVLanBean;
    }

    public void setWifiSock(boolean z10) {
        this.isWifiSock = z10;
    }
}
