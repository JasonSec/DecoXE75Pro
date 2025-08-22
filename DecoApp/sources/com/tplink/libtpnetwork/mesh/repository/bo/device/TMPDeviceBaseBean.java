package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumNetworkWarningMsg;
import com.tplink.libtpnetwork.mesh.repository.bo.LocationBase64TypeAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TMPDeviceBaseBean implements Serializable {
    @SerializedName("connection_type")
    private List<EnumConnectionType> connectionTypes;
    @SerializedName("custom_nickname")
    @JsonAdapter(LocationBase64TypeAdapter.class)
    private String customNickname;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("device_type")
    private String deviceType = "HOMEWIFISYSTEM";
    @SerializedName("easymesh_role")
    private EnumEasyMeshRole easymeshRole;
    @SerializedName("eth_port_info_support")
    private boolean ethernetPortInfoSupport = false;
    @SerializedName("hw_id")
    private String hwId;
    @SerializedName("inet_status")
    private EnumDeviceInetStatus inetStatus = EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE;

    /* renamed from: ip  reason: collision with root package name */
    private String f56625ip;
    private String mac;
    private EnumDeviceNicknameType nickname = EnumDeviceNicknameType.CUSTOM;
    @SerializedName("oem_id")
    private String oemId;
    @SerializedName("parent_device_id")
    private String parentDeviceId;
    @SerializedName("signal_level")
    private DeviceSignalBean signalLevel;
    @SerializedName("signal_strength")
    private DeviceSignalBean signalStrength;
    @SerializedName("software_ver")
    private String softwareVer;
    @SerializedName("support_easy_mesh")
    private boolean supportEasyMesh;

    public List<EnumConnectionType> getConnectionTypes() {
        return this.connectionTypes;
    }

    public String getCustomNickname() {
        return this.customNickname;
    }

    public String getDefaultPassword() {
        return "";
    }

    public String getDefaultSsid() {
        return "";
    }

    public DeviceDetailBean getDetail() {
        return null;
    }

    public String getDeviceColor() {
        return "";
    }

    public DeviceComboBean getDeviceComboBean() {
        return null;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public EnumEasyMeshRole getEasymeshRole() {
        return this.easymeshRole;
    }

    public List<Integer> getEthernetBackhaulPorts() {
        return new ArrayList();
    }

    public ProviderExtraBean getExtraISP() {
        return null;
    }

    public Integer getFixedWanPort() {
        return null;
    }

    public EnumGroupStatus getGroupStatus() {
        return isInetAvailable() ? EnumGroupStatus.CONNECTED : EnumGroupStatus.DISCONNECTED;
    }

    public String getHardwareVer() {
        return "";
    }

    public String getHwId() {
        return this.hwId;
    }

    public String getImei() {
        return "";
    }

    public EnumInetConnectionType getInetConnectionType() {
        return EnumInetConnectionType.EWAN;
    }

    public EnumDeviceInternetErrorType getInetErrorMsg() {
        return isInetAvailable() ? EnumDeviceInternetErrorType.INTERNET_WELL : EnumDeviceInternetErrorType.INTERNET_DISCONNECTED;
    }

    public EnumDeviceInetStatus getInetStatus() {
        return this.inetStatus;
    }

    public String getIp() {
        return this.f56625ip;
    }

    public Long getLastOnlineTimestamp() {
        return null;
    }

    public String getMac() {
        return this.mac;
    }

    public EnumDeviceNicknameType getNickname() {
        return this.nickname;
    }

    public String getOemId() {
        return this.oemId;
    }

    public Integer getOnlineTime() {
        return null;
    }

    public String getParentDeviceId() {
        return this.parentDeviceId;
    }

    public Integer getPortCount() {
        return null;
    }

    public Integer getResourceInterval() {
        return null;
    }

    public Boolean getResourceSupport() {
        return Boolean.FALSE;
    }

    public EnumDeviceRole getRole() {
        return EnumDeviceRole.ROLE_SLAVE;
    }

    public Integer getRuntime() {
        return null;
    }

    public String getSecondParentDeviceId() {
        return null;
    }

    public DeviceSignalBean getSignalLevel() {
        return this.signalLevel;
    }

    public DeviceSignalBean getSignalStrength() {
        return this.signalStrength;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public Boolean getSpeedDiagnose() {
        return Boolean.FALSE;
    }

    public DeviceTopologyBean getTopology() {
        return null;
    }

    public List<EnumNetworkWarningMsg> getWarningMsgList() {
        return new ArrayList();
    }

    public boolean isBackupDevice() {
        return false;
    }

    public boolean isDeviceOnlineTimeEmpty() {
        return true;
    }

    public boolean isEnableGatewayFeature() {
        return false;
    }

    public boolean isEthernetPortInfoSupport() {
        return this.ethernetPortInfoSupport;
    }

    public boolean isGatewaySupport() {
        return false;
    }

    public boolean isGroupConnected() {
        return getGroupStatus() == EnumGroupStatus.CONNECTED;
    }

    public boolean isInetAvailable() {
        return EnumDeviceInetStatus.DEVICE_INET_STATUS_ONLINE == this.inetStatus;
    }

    public boolean isInetBackupOnline() {
        return false;
    }

    public boolean isInetReBackupOnline() {
        return false;
    }

    public boolean isMaster() {
        return false;
    }

    public boolean isNetworkStateCpeError() {
        return false;
    }

    public boolean isOversizedFirmware() {
        return false;
    }

    public boolean isOwnerTransfer() {
        return false;
    }

    public boolean isRebootSupport() {
        return false;
    }

    public boolean isResetSupport() {
        return false;
    }

    public boolean isSpeedSupport() {
        return false;
    }

    public boolean isSupportEasyMesh() {
        return this.supportEasyMesh;
    }

    public boolean isThirdPartDevice() {
        return false;
    }

    public boolean isZigbeeMaster() {
        return false;
    }

    public void setConnectionTypes(List<EnumConnectionType> list) {
        this.connectionTypes = list;
    }

    public void setCustomNickname(String str) {
        this.customNickname = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setEasymeshRole(EnumEasyMeshRole enumEasyMeshRole) {
        this.easymeshRole = enumEasyMeshRole;
    }

    public void setEthernetPortInfoSupport(boolean z10) {
        this.ethernetPortInfoSupport = z10;
    }

    public void setHwId(String str) {
        this.hwId = str;
    }

    public void setInetErrorMsg(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
    }

    public void setInetStatus(EnumDeviceInetStatus enumDeviceInetStatus) {
        this.inetStatus = enumDeviceInetStatus;
    }

    public void setIp(String str) {
        this.f56625ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setNickname(EnumDeviceNicknameType enumDeviceNicknameType) {
        this.nickname = enumDeviceNicknameType;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setParentDeviceId(String str) {
        this.parentDeviceId = str;
    }

    public void setSignalLevel(DeviceSignalBean deviceSignalBean) {
        this.signalLevel = deviceSignalBean;
    }

    public void setSignalStrength(DeviceSignalBean deviceSignalBean) {
        this.signalStrength = deviceSignalBean;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }

    public void setSupportEasyMesh(boolean z10) {
        this.supportEasyMesh = z10;
    }

    public void setTopology(DeviceTopologyBean deviceTopologyBean) {
    }

    public void setWarningMsgList(List<EnumNetworkWarningMsg> list) {
    }
}
