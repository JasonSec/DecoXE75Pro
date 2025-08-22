package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.analysis.bean.functionusage.UserRole;
import java.util.List;

public class MeshAnalysisBean {
    private List<String> cardList;
    @SerializedName("client_list")
    private List<ClientAnalysisBean> clientList;
    @SerializedName("device_list")
    private List<DeviceAnalysisBean> deviceList;
    private HomeShieldAnalysisBean homeShield;
    private String inetStatus;
    @SerializedName("iot_client_list")
    private List<IoTClientAnalysisBean> iotClientList;
    @SerializedName("operation_mode")
    private String mode;
    private String networkId;
    @SerializedName("non_deco_device_list")
    private List<DeviceAnalysisBean> nonDecoDeviceList;
    @SerializedName("parentalControls")
    private ParentalCtrlAnalysisBean parentalCtrl;
    private QosAnalysisBean qos;
    private Integer role;
    private SecurityAnalysisBean security;
    @SerializedName("tm_report")
    private List<MonthlyReportAnalysisBean> tmReport;
    @SerializedName("connection_type")
    private ConnectionType type;
    private String userId;
    @SerializedName("weak_device_list")
    private List<String> weakDeviceList;
    private WirelessInfoAnalysisBean wireless;

    public void clearAllData() {
        this.userId = null;
        this.role = null;
        this.networkId = null;
        this.mode = null;
        this.type = null;
        this.inetStatus = null;
        this.deviceList = null;
        this.clientList = null;
        this.iotClientList = null;
        this.homeShield = null;
        this.security = null;
        this.parentalCtrl = null;
        this.wireless = null;
        this.qos = null;
        this.cardList = null;
        this.weakDeviceList = null;
        this.tmReport = null;
    }

    public List<String> getCardList() {
        return this.cardList;
    }

    public List<ClientAnalysisBean> getClientList() {
        return this.clientList;
    }

    public List<DeviceAnalysisBean> getDeviceList() {
        return this.deviceList;
    }

    public HomeShieldAnalysisBean getHomeShield() {
        return this.homeShield;
    }

    public String getInetStatus() {
        return this.inetStatus;
    }

    public List<IoTClientAnalysisBean> getIotClientList() {
        return this.iotClientList;
    }

    public String getMode() {
        return this.mode;
    }

    public String getNetworkId() {
        return this.networkId;
    }

    public List<DeviceAnalysisBean> getNonDecoDeviceList() {
        return this.nonDecoDeviceList;
    }

    public ParentalCtrlAnalysisBean getParentalCtrl() {
        return this.parentalCtrl;
    }

    public QosAnalysisBean getQos() {
        return this.qos;
    }

    public UserRole getRole() {
        return this.role.intValue() == 0 ? UserRole.ROLE_OWNER : UserRole.ROLE_MANAGER;
    }

    public SecurityAnalysisBean getSecurity() {
        return this.security;
    }

    public List<MonthlyReportAnalysisBean> getTmReport() {
        return this.tmReport;
    }

    public ConnectionType getType() {
        return this.type;
    }

    public String getUserId() {
        return this.userId;
    }

    public List<String> getWeakDeviceList() {
        return this.weakDeviceList;
    }

    public WirelessInfoAnalysisBean getWireless() {
        return this.wireless;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.deviceList;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isEnableAnalysis() {
        /*
            r1 = this;
            java.lang.String r0 = r1.networkId
            if (r0 == 0) goto L_0x001a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x001a
            java.util.List<com.tplink.tpm5.component.analysis.bean.DeviceAnalysisBean> r0 = r1.deviceList
            if (r0 == 0) goto L_0x001a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x001a
            java.lang.String r0 = r1.mode
            if (r0 == 0) goto L_0x001a
            r0 = 1
            goto L_0x001b
        L_0x001a:
            r0 = 0
        L_0x001b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.analysis.bean.MeshAnalysisBean.isEnableAnalysis():boolean");
    }

    public void setCardList(List<String> list) {
        this.cardList = list;
    }

    public void setClientList(List<ClientAnalysisBean> list) {
        this.clientList = list;
    }

    public void setDeviceList(List<DeviceAnalysisBean> list) {
        this.deviceList = list;
    }

    public void setHomeShield(HomeShieldAnalysisBean homeShieldAnalysisBean) {
        this.homeShield = homeShieldAnalysisBean;
    }

    public void setInetStatus(String str) {
        this.inetStatus = str;
    }

    public void setIotClientList(List<IoTClientAnalysisBean> list) {
        this.iotClientList = list;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setNetworkId(String str) {
        this.networkId = str;
    }

    public void setNonDecoDeviceList(List<DeviceAnalysisBean> list) {
        this.nonDecoDeviceList = list;
    }

    public void setParentalCtrl(ParentalCtrlAnalysisBean parentalCtrlAnalysisBean) {
        this.parentalCtrl = parentalCtrlAnalysisBean;
    }

    public void setQos(QosAnalysisBean qosAnalysisBean) {
        this.qos = qosAnalysisBean;
    }

    public void setRole(UserRole userRole) {
        this.role = Integer.valueOf(UserRole.ROLE_OWNER.equals(userRole) ^ true ? 1 : 0);
    }

    public void setSecurity(SecurityAnalysisBean securityAnalysisBean) {
        this.security = securityAnalysisBean;
    }

    public void setTmReport(List<MonthlyReportAnalysisBean> list) {
        this.tmReport = list;
    }

    public void setType(ConnectionType connectionType) {
        this.type = connectionType;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setWeakDeviceList(List<String> list) {
        this.weakDeviceList = list;
    }

    public void setWireless(WirelessInfoAnalysisBean wirelessInfoAnalysisBean) {
        this.wireless = wirelessInfoAnalysisBean;
    }
}
