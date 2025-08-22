package com.tplink.tpm5.component.smart.space.repository.bo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SpaceBean implements Serializable, Cloneable {
    @SerializedName("avatar")
    @JsonAdapter(Base64TypeAdapter.class)
    private String avatar;
    @SerializedName("device_list")
    @Expose(deserialize = false)
    private List<DeviceInfoBean> deviceList = new ArrayList();
    @SerializedName("iot_info")
    private IotInfoBean iotInfoBean;
    @SerializedName("iot_list")
    @Expose(deserialize = false)
    private List<IotInfoBean> iotInfoList = new ArrayList();
    @SerializedName("is_default")
    @Expose(serialize = false)
    private boolean isDefaultAvatar;
    @SerializedName("monitor_type")
    private EnumSpaceMonitorType monitorType;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("space_id")
    private String spaceId;

    public SpaceBean clone() {
        try {
            return (SpaceBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getAvatar() {
        return this.avatar;
    }

    public List<DeviceInfoBean> getDeviceList() {
        return this.deviceList;
    }

    public IotInfoBean getIotInfoBean() {
        return this.iotInfoBean;
    }

    public List<IotInfoBean> getIotInfoList() {
        return this.iotInfoList;
    }

    public EnumSpaceMonitorType getMonitorType() {
        return this.monitorType;
    }

    public String getName() {
        return this.name;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public boolean isDefaultAvatar() {
        return this.isDefaultAvatar;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setDefaultAvatar(boolean z10) {
        this.isDefaultAvatar = z10;
    }

    public void setDeviceList(List<DeviceInfoBean> list) {
        this.deviceList = list;
    }

    public void setIotInfoBean(IotInfoBean iotInfoBean2) {
        this.iotInfoBean = iotInfoBean2;
    }

    public void setIotInfoList(List<IotInfoBean> list) {
        this.iotInfoList = list;
    }

    public void setMonitorType(EnumSpaceMonitorType enumSpaceMonitorType) {
        this.monitorType = enumSpaceMonitorType;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }
}
