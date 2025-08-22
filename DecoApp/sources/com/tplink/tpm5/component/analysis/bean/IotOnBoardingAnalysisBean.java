package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import com.tplink.tpm5.component.smart.iotonboarding.bean.a;
import java.util.List;
import rd.b;

public class IotOnBoardingAnalysisBean {
    private String category;
    @SerializedName("time")
    private Long costTime;
    @SerializedName("iot_device_model")
    private String deviceModel;
    @SerializedName("entry_type")
    private String entryType;
    @SerializedName("flow_type")
    private String flowType;
    @SerializedName("iot_device_list")
    private List<DeviceInfoBean> iotDeviceList;
    @SerializedName("location_name")
    private String locationName;
    @SerializedName("fap_device")
    private DeviceInfoBean masterDevice;
    private String network;
    @SerializedName("network_list")
    private List<NetworkAttributesBean> networkList;
    @SerializedName("nick_name")
    private String nickName;
    @SerializedName("payload_source")
    private String payloadSource;
    @SerializedName("save_result")
    private String saveResult;
    @SerializedName("type_name")
    private String typeName;

    public IotOnBoardingAnalysisBean() {
    }

    public IotOnBoardingAnalysisBean(DeviceInfoBean deviceInfoBean, List<DeviceInfoBean> list) {
        this.masterDevice = deviceInfoBean;
        this.iotDeviceList = list;
    }

    public IotOnBoardingAnalysisBean(a aVar) {
        String str;
        String b10 = aVar.b();
        if ("NETWORK_MAIN".equals(b10)) {
            str = h0.f73000b;
        } else if ("NETWORK_IOT".equals(b10)) {
            str = "iot";
        } else if ("NETWORK_GUEST".equals(b10)) {
            str = "guest";
        } else {
            return;
        }
        this.network = str;
    }

    public IotOnBoardingAnalysisBean(String str) {
        this.locationName = str;
    }

    public IotOnBoardingAnalysisBean(String str, String str2) {
        this.nickName = str;
        this.deviceModel = str2;
    }

    public IotOnBoardingAnalysisBean(List<NetworkAttributesBean> list) {
        this.networkList = list;
    }

    public IotOnBoardingAnalysisBean(boolean z10) {
        this.saveResult = z10 ? "success" : "failure";
    }

    public String getCategory() {
        return this.category;
    }

    public Long getCostTime() {
        return this.costTime;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getEntryType() {
        return this.entryType;
    }

    public String getFlowType() {
        return this.flowType;
    }

    public List<DeviceInfoBean> getIotDeviceList() {
        return this.iotDeviceList;
    }

    public String getLocationName() {
        return this.locationName;
    }

    public DeviceInfoBean getMasterDevice() {
        return this.masterDevice;
    }

    public String getNetwork() {
        return this.network;
    }

    public List<NetworkAttributesBean> getNetworkList() {
        return this.networkList;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getPayloadSource() {
        return this.payloadSource;
    }

    public String getSaveResult() {
        return this.saveResult;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setCostTime(Long l10) {
        this.costTime = l10;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setEntryType(String str) {
        this.entryType = str;
    }

    public void setFlowType(String str) {
        this.flowType = str;
    }

    public void setIotDeviceList(List<DeviceInfoBean> list) {
        this.iotDeviceList = list;
    }

    public void setLocationName(String str) {
        this.locationName = str;
    }

    public void setMasterDevice(DeviceInfoBean deviceInfoBean) {
        this.masterDevice = deviceInfoBean;
    }

    public void setNetwork(String str) {
        this.network = str;
    }

    public void setNetworkList(List<NetworkAttributesBean> list) {
        this.networkList = list;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setPayloadSource(String str) {
        this.payloadSource = str;
    }

    public void setSaveResult(String str) {
        this.saveResult = str;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
