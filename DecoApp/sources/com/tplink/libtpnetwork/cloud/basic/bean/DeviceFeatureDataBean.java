package com.tplink.libtpnetwork.cloud.basic.bean;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumZigbeeRole;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import java.util.ArrayList;
import java.util.List;

public class DeviceFeatureDataBean {
    @SerializedName("device_color")
    private String deviceColor;
    @SerializedName("extra_isp")
    private ProviderExtraBean extraISP;
    @SerializedName("group_id")
    private String groupId;
    @SerializedName("group_info")
    private String groupInfo;
    @SerializedName("group_key")
    private String groupKey;
    @SerializedName("group_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String groupName;
    private String location;
    @SerializedName("master_device_id")
    private String masterDeviceId;
    @SerializedName("re_list")
    private List<DeviceFeatureReDataBean> reList = new ArrayList();
    private EnumDeviceRole role = EnumDeviceRole.ROLE_MASTER;
    @SerializedName("zigbee_role")
    private EnumZigbeeRole zigBeeRole = EnumZigbeeRole.ZIGBEE_NONE;

    public String getDeviceColor() {
        return this.deviceColor;
    }

    public ProviderExtraBean getExtraISP() {
        return this.extraISP;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupInfo() {
        return this.groupInfo;
    }

    public String getGroupKey() {
        return this.groupKey;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public String getLocation() {
        return this.location;
    }

    public String getMasterDeviceId() {
        return this.masterDeviceId;
    }

    public List<DeviceFeatureReDataBean> getReList() {
        return this.reList;
    }

    public EnumDeviceRole getRole() {
        return this.role;
    }

    public EnumZigbeeRole getZigBeeRole() {
        return this.zigBeeRole;
    }

    public void setDeviceColor(String str) {
        this.deviceColor = str;
    }

    public void setExtraISP(ProviderExtraBean providerExtraBean) {
        this.extraISP = providerExtraBean;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGroupInfo(String str) {
        this.groupInfo = str;
    }

    public void setGroupKey(String str) {
        this.groupKey = str;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setMasterDeviceId(String str) {
        this.masterDeviceId = str;
    }

    public void setReList(List<DeviceFeatureReDataBean> list) {
        this.reList = list;
    }

    public void setRole(EnumDeviceRole enumDeviceRole) {
        this.role = enumDeviceRole;
    }

    public void setZigBeeRole(EnumZigbeeRole enumZigbeeRole) {
        this.zigBeeRole = enumZigbeeRole;
    }
}
