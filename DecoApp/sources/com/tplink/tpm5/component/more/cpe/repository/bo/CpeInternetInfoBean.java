package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class CpeInternetInfoBean implements Serializable {
    @SerializedName("band")
    private List<String> bandList;
    @SerializedName("band_selection")
    private BandBean bandSelection;
    @SerializedName("band_support_list")
    private List<String> bandSupportList;
    @SerializedName("cell_info_lte")
    private CellLockBean cellInfoLte;
    @SerializedName("cell_info_nr")
    private CellLockBean cellInfoNr;
    @SerializedName("dial_setting")
    private CpeProfileBean cpeProfile;
    @SerializedName("data_roaming")
    private Boolean dataRoaming;
    @SerializedName("enable_ping")
    private Boolean enablePing;
    @SerializedName("hide_isp_profile_update")
    private Boolean hideIspProfileUpdate;
    private String iccid;
    private String imei;
    private String imsi;
    @SerializedName("lan_mac")
    private String lanMac;
    @SerializedName("local_phone_number")
    private String localPhoneNumber;
    private String mcc;
    private String mnc;
    @SerializedName("mobile_data")
    private Boolean mobileData;
    @SerializedName("network_mode")
    private String networkMode;
    @SerializedName("network_mode_list")
    private List<String> networkModeList;
    @SerializedName("network_nr_mode_type")
    private String networkNrModeType;
    @SerializedName("network_selection")
    private NetworkSelection networkSelection;
    @SerializedName("network_type")
    private String networkType;
    private OperatorBean operator;
    @SerializedName("roaming_status")
    private Boolean roamingStatus;
    private Integer rsrp;
    private Integer rsrq;
    private Integer rssi;
    @SerializedName("signal_indicator_list")
    private List<SignalIndicator> signalIndicatorList;
    @SerializedName("signal_strength")
    private Integer signalStrength;
    @SerializedName("sim_status")
    private String simStatus;
    private Float snr;
    @SerializedName("tx_power")
    private Integer txPower;
    @SerializedName("upper_layer_indication")
    private Integer upperLayerIndicator5G;
    @SerializedName("voice_status")
    private String voiceStatus;
    @SerializedName("wan_config")
    private WanConfigBean wanConfig;
    @SerializedName("wan_ip")
    private String wanIp;

    @Retention(RetentionPolicy.SOURCE)
    public @interface NetworkMode {
        public static final String ONLY_5G = "only_5g";
        public static final String ONLY_LTE = "only_lte";
        public static final String ONLY_WCDMA = "only_wcdma";
        public static final String PREFER_5G = "prefer_5g";
        public static final String PREFER_LTE = "prefer_lte";
    }

    public CpeInternetInfoBean() {
    }

    public CpeInternetInfoBean(BandBean bandBean) {
        this.bandSelection = bandBean;
    }

    public CpeInternetInfoBean(CpeProfileBean cpeProfileBean) {
        this.cpeProfile = cpeProfileBean;
    }

    public CpeInternetInfoBean(NetworkSelection networkSelection2) {
        this.networkSelection = networkSelection2;
    }

    public List<String> getBandList() {
        return this.bandList;
    }

    public BandBean getBandSelection() {
        return this.bandSelection;
    }

    public List<String> getBandSupportList() {
        return this.bandSupportList;
    }

    public CellLockBean getCellInfoLte() {
        return this.cellInfoLte;
    }

    public CellLockBean getCellInfoNr() {
        return this.cellInfoNr;
    }

    public CpeProfileBean getCpeProfile() {
        return this.cpeProfile;
    }

    public Boolean getDataRoaming() {
        return this.dataRoaming;
    }

    public Boolean getEnablePing() {
        return this.enablePing;
    }

    public Boolean getHideIspProfileUpdate() {
        return this.hideIspProfileUpdate;
    }

    public String getIccid() {
        return this.iccid;
    }

    public String getImei() {
        return this.imei;
    }

    public String getImsi() {
        return this.imsi;
    }

    public String getLanMac() {
        return this.lanMac;
    }

    public String getLocalPhoneNumber() {
        return this.localPhoneNumber;
    }

    public String getMcc() {
        return this.mcc;
    }

    public String getMnc() {
        return this.mnc;
    }

    public Boolean getMobileData() {
        return this.mobileData;
    }

    public String getNetworkMode() {
        return this.networkMode;
    }

    public List<String> getNetworkModeList() {
        return this.networkModeList;
    }

    public String getNetworkNrModeType() {
        return this.networkNrModeType;
    }

    public NetworkSelection getNetworkSelection() {
        return this.networkSelection;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public OperatorBean getOperator() {
        return this.operator;
    }

    public Boolean getRoamingStatus() {
        return this.roamingStatus;
    }

    public Integer getRsrp() {
        return this.rsrp;
    }

    public Integer getRsrq() {
        return this.rsrq;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public List<SignalIndicator> getSignalIndicatorList() {
        return this.signalIndicatorList;
    }

    public Integer getSignalStrength() {
        return this.signalStrength;
    }

    public String getSimStatus() {
        return this.simStatus;
    }

    public Float getSnr() {
        return this.snr;
    }

    public Integer getTxPower() {
        return this.txPower;
    }

    public Integer getUpperLayerIndicator5G() {
        return this.upperLayerIndicator5G;
    }

    public String getVoiceStatus() {
        return this.voiceStatus;
    }

    public WanConfigBean getWanConfig() {
        return this.wanConfig;
    }

    public String getWanIp() {
        return this.wanIp;
    }

    public boolean isHideIspProfileUpdate() {
        Boolean bool = this.hideIspProfileUpdate;
        return bool != null && bool.booleanValue();
    }

    public void setBandList(List<String> list) {
        this.bandList = list;
    }

    public void setBandSelection(BandBean bandBean) {
        this.bandSelection = bandBean;
    }

    public void setBandSupportList(List<String> list) {
        this.bandSupportList = list;
    }

    public void setCellInfoLte(CellLockBean cellLockBean) {
        this.cellInfoLte = cellLockBean;
    }

    public void setCellInfoNr(CellLockBean cellLockBean) {
        this.cellInfoNr = cellLockBean;
    }

    public void setCpeProfile(CpeProfileBean cpeProfileBean) {
        this.cpeProfile = cpeProfileBean;
    }

    public void setDataRoaming(Boolean bool) {
        this.dataRoaming = bool;
    }

    public void setEnablePing(Boolean bool) {
        this.enablePing = bool;
    }

    public void setHideIspProfileUpdate(Boolean bool) {
        this.hideIspProfileUpdate = bool;
    }

    public void setIccid(String str) {
        this.iccid = str;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public void setImsi(String str) {
        this.imsi = str;
    }

    public void setLanMac(String str) {
        this.lanMac = str;
    }

    public void setLocalPhoneNumber(String str) {
        this.localPhoneNumber = str;
    }

    public void setMcc(String str) {
        this.mcc = str;
    }

    public void setMnc(String str) {
        this.mnc = str;
    }

    public void setMobileData(Boolean bool) {
        this.mobileData = bool;
    }

    public void setNetworkMode(String str) {
        this.networkMode = str;
    }

    public void setNetworkModeList(List<String> list) {
        this.networkModeList = list;
    }

    public void setNetworkNrModeType(String str) {
        this.networkNrModeType = str;
    }

    public void setNetworkSelection(NetworkSelection networkSelection2) {
        this.networkSelection = networkSelection2;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setOperator(OperatorBean operatorBean) {
        this.operator = operatorBean;
    }

    public void setRoamingStatus(Boolean bool) {
        this.roamingStatus = bool;
    }

    public void setRsrp(Integer num) {
        this.rsrp = num;
    }

    public void setRsrq(Integer num) {
        this.rsrq = num;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSignalIndicatorList(List<SignalIndicator> list) {
        this.signalIndicatorList = list;
    }

    public void setSignalStrength(Integer num) {
        this.signalStrength = num;
    }

    public void setSimStatus(String str) {
        this.simStatus = str;
    }

    public void setSnr(Float f10) {
        this.snr = f10;
    }

    public void setTxPower(Integer num) {
        this.txPower = num;
    }

    public void setUpperLayerIndicator5G(Integer num) {
        this.upperLayerIndicator5G = num;
    }

    public void setVoiceStatus(String str) {
        this.voiceStatus = str;
    }

    public void setWanConfig(WanConfigBean wanConfigBean) {
        this.wanConfig = wanConfigBean;
    }

    public void setWanIp(String str) {
        this.wanIp = str;
    }
}
