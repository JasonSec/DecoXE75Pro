package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessSpecBean;

public class ComponentExtraInfoBean {
    @SerializedName("ble_mtu_custom")
    private Boolean bleMtuCustom;
    @SerializedName("default_wifi_setting")
    private boolean defaultWifiSetting;
    @SerializedName("device_color")
    private String deviceColor;
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("device_type")
    private String deviceType;
    @SerializedName("extra_isp")
    private ProviderExtraBean extraIsp;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    @SerializedName("independent_web_password")
    private boolean independentWebPassword;
    @SerializedName("isp_profile_ver")
    private String ispProfileVer;
    @SerializedName("nickname_category")
    private Integer nicknameCategory;
    @SerializedName("operation_mode")
    private EnumOperationMode operationMode = EnumOperationMode.MODE_ROUTER;
    private AccountRegionBean region;
    @SerializedName("support_region")
    private Integer supportRegion;
    @SerializedName("topology_limit")
    private Boolean topologyLimit;
    @SerializedName("wireless_spec")
    private WirelessSpecBean wirelessSpec;

    public Boolean getBleMtuCustom() {
        return this.bleMtuCustom;
    }

    public String getDeviceColor() {
        return this.deviceColor;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public ProviderExtraBean getExtraIsp() {
        return this.extraIsp;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public String getIspProfileVer() {
        return this.ispProfileVer;
    }

    public Integer getNicknameCategory() {
        return this.nicknameCategory;
    }

    public EnumOperationMode getOperationMode() {
        return this.operationMode;
    }

    public String getPassword() {
        WirelessSpecBean wirelessSpecBean = this.wirelessSpec;
        if (wirelessSpecBean != null) {
            return wirelessSpecBean.getPassword();
        }
        return null;
    }

    public AccountRegionBean getRegion() {
        return this.region;
    }

    public String getSsid() {
        WirelessSpecBean wirelessSpecBean = this.wirelessSpec;
        if (wirelessSpecBean != null) {
            return wirelessSpecBean.getSsid();
        }
        return null;
    }

    public Integer getSupportRegion() {
        return this.supportRegion;
    }

    public Boolean getTopologyLimit() {
        return this.topologyLimit;
    }

    public WirelessSpecBean getWirelessSpec() {
        return this.wirelessSpec;
    }

    public boolean isDefaultWifiSetting() {
        return this.defaultWifiSetting;
    }

    public boolean isIndependentWebPassword() {
        return this.independentWebPassword;
    }

    public boolean isIspStrongPsw() {
        WirelessSpecBean wirelessSpecBean = this.wirelessSpec;
        return (wirelessSpecBean == null || wirelessSpecBean.getPswValidRegx() == null) ? false : true;
    }

    public boolean isRequireStrongPassword() {
        WirelessSpecBean wirelessSpecBean = this.wirelessSpec;
        return wirelessSpecBean != null && wirelessSpecBean.isRequireStrongPassword();
    }

    public boolean isTopologyLimit() {
        Boolean bool = this.topologyLimit;
        return bool != null && bool.booleanValue();
    }

    public void setBleMtuCustom(Boolean bool) {
        this.bleMtuCustom = bool;
    }

    public void setDefaultWifiSetting(boolean z10) {
        this.defaultWifiSetting = z10;
    }

    public void setDeviceColor(String str) {
        this.deviceColor = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setExtraIsp(ProviderExtraBean providerExtraBean) {
        this.extraIsp = providerExtraBean;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setIndependentWebPassword(boolean z10) {
        this.independentWebPassword = z10;
    }

    public void setIspProfileVer(String str) {
        this.ispProfileVer = str;
    }

    public void setNicknameCategory(Integer num) {
        this.nicknameCategory = num;
    }

    public void setOperationMode(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }

    public void setRegion(AccountRegionBean accountRegionBean) {
        this.region = accountRegionBean;
    }

    public void setSupportRegion(Integer num) {
        this.supportRegion = num;
    }

    public void setTopologyLimit(Boolean bool) {
        this.topologyLimit = bool;
    }

    public void setWirelessSpec(WirelessSpecBean wirelessSpecBean) {
        this.wirelessSpec = wirelessSpecBean;
    }
}
