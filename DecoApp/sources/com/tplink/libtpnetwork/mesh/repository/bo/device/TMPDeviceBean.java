package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.cloud.basic.device.TCMeshDeviceBean;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumNetworkWarningMsg;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import java.io.Serializable;
import java.util.List;
import xd.a;
import xd.b;

public class TMPDeviceBean extends TMPDeviceBaseBean implements Serializable {
    @SerializedName("default_password")
    @JsonAdapter(Base64TypeAdapter.class)
    private String defaultPassword;
    @SerializedName("default_ssid")
    @JsonAdapter(Base64TypeAdapter.class)
    private String defaultSsid;
    private DeviceDetailBean detail = new DeviceDetailBean();
    @SerializedName("device_color")
    private String deviceColor;
    @SerializedName("combo_port")
    private DeviceComboBean deviceComboBean;
    @SerializedName("dns_mode_state")
    private String dnsModeState;
    @SerializedName("enable_gateway_feature")
    private boolean enableGatewayFeature = true;
    @SerializedName("eth_bkhl_ports")
    private List<Integer> ethernetBackhaulPorts;
    @SerializedName("extra_isp")
    private ProviderExtraBean extraISP;
    @SerializedName("fixed_wan_port")
    private Integer fixedWanPort;
    @SerializedName("group_status")
    private EnumGroupStatus groupStatus = EnumGroupStatus.CONNECTED;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    private String imei;
    @SerializedName("inet_connection_type")
    private EnumInetConnectionType inetConnectionType = EnumInetConnectionType.EWAN;
    @SerializedName("inet_error_msg")
    private EnumDeviceInternetErrorType inetErrorMsg;
    @SerializedName("is_backup_device")
    private boolean isBackupDevice = false;
    @SerializedName("set_gateway_support")
    private boolean isGatewaySupport = true;
    @SerializedName("speed_get_support")
    private boolean isSpeedSupport = false;
    @SerializedName("is_wired")
    private boolean isWired = false;
    @SerializedName("last_online_timestamp")
    private Long lastOnlineTimestamp;
    @SerializedName("master_device_id")
    private String masterDeviceId;
    @SerializedName("online_time")
    private Integer onlineTime;
    @SerializedName("oversized_firmware")
    private boolean oversizedFirmware;
    @SerializedName("owner_transfer")
    private boolean ownerTransfer;
    @SerializedName("port_count")
    private Integer portCount;
    @SerializedName("resource_interval")
    private Integer resourceInterval;
    @SerializedName("resource_support")
    private Boolean resourceSupport;
    private EnumDeviceRole role = EnumDeviceRole.ROLE_MASTER;
    private Integer runtime;
    @SerializedName("rx_rate")
    private Integer rxRate;
    @SerializedName("second_parent_device_id")
    private String secondParentDeviceId;
    @SerializedName("speed_diagnose")
    private Boolean speedDiagnose;
    @SerializedName("support_plc")
    private boolean supportPlc;
    private DeviceTopologyBean topology;
    @SerializedName("tx_rate")
    private Integer txRate;
    private transient List<EnumNetworkWarningMsg> warningMsgList;
    @SerializedName("wlan_cert_info")
    private WlanCertInfoBean wlanCertInfo;
    @SerializedName("zigbee_role")
    private EnumZigbeeRole zigbeeRole = EnumZigbeeRole.ZIGBEE_NONE;

    public String getDefaultPassword() {
        return this.defaultPassword;
    }

    public String getDefaultSsid() {
        return this.defaultSsid;
    }

    public DeviceDetailBean getDetail() {
        return this.detail;
    }

    public String getDeviceColor() {
        return this.deviceColor;
    }

    public DeviceComboBean getDeviceComboBean() {
        return this.deviceComboBean;
    }

    public String getDnsModeState() {
        return this.dnsModeState;
    }

    public List<Integer> getEthernetBackhaulPorts() {
        return this.ethernetBackhaulPorts;
    }

    public ProviderExtraBean getExtraISP() {
        return this.extraISP;
    }

    public Integer getFixedWanPort() {
        return this.fixedWanPort;
    }

    public EnumGroupStatus getGroupStatus() {
        return this.groupStatus;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public String getImei() {
        return this.imei;
    }

    public EnumInetConnectionType getInetConnectionType() {
        return this.inetConnectionType;
    }

    public EnumDeviceInternetErrorType getInetErrorMsg() {
        return this.inetErrorMsg;
    }

    public Long getLastOnlineTimestamp() {
        return this.lastOnlineTimestamp;
    }

    public String getMasterDeviceId() {
        return this.masterDeviceId;
    }

    public Integer getOnlineTime() {
        return this.onlineTime;
    }

    public Integer getPortCount() {
        return this.portCount;
    }

    public Integer getResourceInterval() {
        return this.resourceInterval;
    }

    public Boolean getResourceSupport() {
        return this.resourceSupport;
    }

    public EnumDeviceRole getRole() {
        return this.role;
    }

    public Integer getRuntime() {
        return this.runtime;
    }

    public Integer getRxRate() {
        return this.rxRate;
    }

    public String getSecondParentDeviceId() {
        return this.secondParentDeviceId;
    }

    public Boolean getSpeedDiagnose() {
        return this.speedDiagnose;
    }

    public DeviceTopologyBean getTopology() {
        return this.topology;
    }

    public Integer getTxRate() {
        return this.txRate;
    }

    public List<EnumNetworkWarningMsg> getWarningMsgList() {
        return this.warningMsgList;
    }

    public WlanCertInfoBean getWlanCertInfo() {
        return this.wlanCertInfo;
    }

    public EnumZigbeeRole getZigbeeRole() {
        return this.zigbeeRole;
    }

    public boolean isBackupDevice() {
        return this.isBackupDevice;
    }

    public boolean isDeviceOnlineTimeEmpty() {
        return this.runtime == null && this.onlineTime == null && this.lastOnlineTimestamp == null;
    }

    public boolean isEnableGatewayFeature() {
        return this.enableGatewayFeature;
    }

    public boolean isGatewaySupport() {
        return this.isGatewaySupport;
    }

    public boolean isInetAvailable() {
        return EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE == getInetStatus() || EnumDeviceInternetErrorType.INTERNET_WELL == this.inetErrorMsg;
    }

    public boolean isInetBackupOnline() {
        EnumDeviceInternetErrorType enumDeviceInternetErrorType = EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE;
        EnumDeviceInternetErrorType enumDeviceInternetErrorType2 = this.inetErrorMsg;
        return enumDeviceInternetErrorType == enumDeviceInternetErrorType2 || EnumDeviceInternetErrorType.MOBILE_5G_BACKUP_ONLINE == enumDeviceInternetErrorType2;
    }

    public boolean isInetReBackupOnline() {
        EnumInetConnectionType enumInetConnectionType = EnumInetConnectionType.RE_NR_BACKUP;
        EnumInetConnectionType enumInetConnectionType2 = this.inetConnectionType;
        return enumInetConnectionType == enumInetConnectionType2 || EnumInetConnectionType.RE_LTE_BACKUP == enumInetConnectionType2;
    }

    public boolean isMaster() {
        return EnumDeviceRole.ROLE_MASTER == this.role;
    }

    public boolean isNetworkStateCpeError() {
        return EnumDeviceInternetErrorType.SIM_PIN_LOCK.equals(this.inetErrorMsg) || EnumDeviceInternetErrorType.SIM_PUK_LOCK.equals(this.inetErrorMsg) || EnumDeviceInternetErrorType.SIM_UNPLUGGED.equals(this.inetErrorMsg) || EnumDeviceInternetErrorType.SIM_BLOCKED.equals(this.inetErrorMsg) || EnumDeviceInternetErrorType.SIM_NO_SERVICE.equals(this.inetErrorMsg) || EnumDeviceInternetErrorType.CPE_DATA_DISABLE.equals(this.inetErrorMsg);
    }

    public boolean isOversizedFirmware() {
        return this.oversizedFirmware;
    }

    public boolean isOwnerTransfer() {
        return this.ownerTransfer;
    }

    public boolean isResourceSupport() {
        return Boolean.TRUE.equals(this.resourceSupport);
    }

    public boolean isSpeedSupport() {
        return this.isSpeedSupport;
    }

    public boolean isSupportPlc() {
        return this.supportPlc;
    }

    public boolean isWired() {
        return this.isWired;
    }

    public boolean isZigbeeMaster() {
        return EnumZigbeeRole.ZIGBEE_MASTER == this.zigbeeRole;
    }

    public void mergeCloudDevice(TCMeshDeviceBean tCMeshDeviceBean) {
        setDeviceId(tCMeshDeviceBean.getDeviceId());
        setMasterDeviceId(tCMeshDeviceBean.getMasterDeviceId());
        setDeviceModel(tCMeshDeviceBean.getDeviceName());
        setHwId(tCMeshDeviceBean.getHwId());
        setOemId(tCMeshDeviceBean.getOemId());
        setHardwareVer(tCMeshDeviceBean.getDeviceHwVer());
        setSoftwareVer(tCMeshDeviceBean.getFwVer());
        setMac(tCMeshDeviceBean.getDeviceMac());
        String location = tCMeshDeviceBean.getLocation();
        if (b.i(location)) {
            location = tCMeshDeviceBean.getAlias();
        }
        if (!b.i(location)) {
            EnumDeviceNicknameType fromString = EnumDeviceNicknameType.fromString(location);
            if (fromString != null) {
                setNickname(fromString);
            } else if (location.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$")) {
                String a10 = a.a(location);
                EnumDeviceNicknameType fromString2 = EnumDeviceNicknameType.fromString(a10);
                if (fromString2 != null) {
                    setNickname(fromString2);
                    return;
                }
                setNickname(EnumDeviceNicknameType.CUSTOM);
                setCustomNickname(a10);
            }
        }
    }

    public void setBackupDevice(Boolean bool) {
        this.isBackupDevice = bool.booleanValue();
    }

    public void setDefaultPassword(String str) {
        this.defaultPassword = str;
    }

    public void setDefaultSsid(String str) {
        this.defaultSsid = str;
    }

    public void setDetail(DeviceDetailBean deviceDetailBean) {
        this.detail = deviceDetailBean;
    }

    public void setDeviceColor(String str) {
        this.deviceColor = str;
    }

    public void setDeviceComboBean(DeviceComboBean deviceComboBean2) {
        this.deviceComboBean = deviceComboBean2;
    }

    public void setDnsModeState(String str) {
        this.dnsModeState = str;
    }

    public void setEnableGatewayFeature(boolean z10) {
        this.enableGatewayFeature = z10;
    }

    public void setEthernetBackhaulPorts(List<Integer> list) {
        this.ethernetBackhaulPorts = list;
    }

    public void setExtraISP(ProviderExtraBean providerExtraBean) {
        this.extraISP = providerExtraBean;
    }

    public void setFixedWanPort(Integer num) {
        this.fixedWanPort = num;
    }

    public void setGatewaySupport(boolean z10) {
        this.isGatewaySupport = z10;
    }

    public void setGroupStatus(EnumGroupStatus enumGroupStatus) {
        this.groupStatus = enumGroupStatus;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public void setInetConnectionType(EnumInetConnectionType enumInetConnectionType) {
        this.inetConnectionType = enumInetConnectionType;
    }

    public void setInetErrorMsg(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        this.inetErrorMsg = enumDeviceInternetErrorType;
    }

    public void setLastOnlineTimestamp(Long l10) {
        this.lastOnlineTimestamp = l10;
    }

    public void setMasterDeviceId(String str) {
        this.masterDeviceId = str;
    }

    public void setOnlineTime(Integer num) {
        this.onlineTime = num;
    }

    public void setOversizedFirmware(boolean z10) {
        this.oversizedFirmware = z10;
    }

    public void setOwnerTransfer(boolean z10) {
        this.ownerTransfer = z10;
    }

    public void setPortCount(Integer num) {
        this.portCount = num;
    }

    public void setResourceInterval(Integer num) {
        this.resourceInterval = num;
    }

    public void setResourceSupport(Boolean bool) {
        this.resourceSupport = bool;
    }

    public void setRole(EnumDeviceRole enumDeviceRole) {
        this.role = enumDeviceRole;
    }

    public void setRuntime(Integer num) {
        this.runtime = num;
    }

    public void setRxRate(Integer num) {
        this.rxRate = num;
    }

    public void setSecondParentDeviceId(String str) {
        this.secondParentDeviceId = str;
    }

    public void setSpeedDiagnose(Boolean bool) {
        this.speedDiagnose = bool;
    }

    public void setSpeedSupport(boolean z10) {
        this.isSpeedSupport = z10;
    }

    public void setSupportPlc(boolean z10) {
        this.supportPlc = z10;
    }

    public void setTopology(DeviceTopologyBean deviceTopologyBean) {
        this.topology = deviceTopologyBean;
    }

    public void setTxRate(Integer num) {
        this.txRate = num;
    }

    public void setWarningMsgList(List<EnumNetworkWarningMsg> list) {
        this.warningMsgList = list;
    }

    public void setWired(boolean z10) {
        this.isWired = z10;
    }

    public void setWlanCertInfo(WlanCertInfoBean wlanCertInfoBean) {
        this.wlanCertInfo = wlanCertInfoBean;
    }

    public void setZigbeeRole(EnumZigbeeRole enumZigbeeRole) {
        this.zigbeeRole = enumZigbeeRole;
    }
}
