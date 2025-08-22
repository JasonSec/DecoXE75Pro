package com.tplink.tpm5.component.smart.client.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.i;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;

public class BaseIotDeviceBean {
    @SerializedName("access_time")
    private Long accessTime;
    private String avatar;
    private EnumIotBindStatus bind_status;
    @SerializedName("brand")
    private String brand;
    private String brief_state;
    private EnumIotCategoryType category;
    private Boolean client_mesh;
    private i detail;
    @SerializedName("enable_isolation")
    private Boolean enableIsolation;
    @SerializedName("first_connected")
    private Boolean firstConnected;
    private IoTDeviceGroupBean group;
    private EnumIotInetStatus inet_status;
    @SerializedName("inner_status")
    private String innerStatus;
    @SerializedName("interface")
    private String interfaceType;
    private String iot_client_id;
    @SerializedName("last_online_time")
    private Integer lastOnlineTime;
    @SerializedName("link_priority")
    private LinkPriorityBean linkPriorityBean;
    private LinkedDeviceBean linked_device_info;
    @SerializedName("model")
    private String model;
    private EnumIotModuleType module;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("online_time")
    private Integer onlineTime;
    private String space_id;
    @SerializedName("speed_limit")
    private SpeedLimitInfoBean speedLimit;
    private Integer subcategory;
    @SerializedName("system_version")
    private String systemVersion;
    private Integer trigger_type;
    @JsonAdapter(Base64TypeAdapter.class)
    private String type_name;

    public Long getAccessTime() {
        return this.accessTime;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public EnumIotBindStatus getBind_status() {
        return this.bind_status;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getBrief_state() {
        return this.brief_state;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public Boolean getClient_mesh() {
        return this.client_mesh;
    }

    public i getDetail() {
        return this.detail;
    }

    public Boolean getEnableIsolation() {
        return this.enableIsolation;
    }

    public IoTDeviceGroupBean getGroup() {
        return this.group;
    }

    public EnumIotInetStatus getInet_status() {
        return this.inet_status;
    }

    public String getInnerStatus() {
        return this.innerStatus;
    }

    public String getInterfaceType() {
        return this.interfaceType;
    }

    public String getIot_client_id() {
        return this.iot_client_id;
    }

    public Integer getLastOnlineTime() {
        return this.lastOnlineTime;
    }

    public LinkPriorityBean getLinkPriorityBean() {
        return this.linkPriorityBean;
    }

    public LinkedDeviceBean getLinked_device_info() {
        return this.linked_device_info;
    }

    public String getModel() {
        return this.model;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public String getName() {
        return this.name;
    }

    public Integer getOnlineTime() {
        return this.onlineTime;
    }

    public String getSpace_id() {
        return this.space_id;
    }

    public SpeedLimitInfoBean getSpeedLimit() {
        return this.speedLimit;
    }

    public Integer getSubcategory() {
        return this.subcategory;
    }

    public String getSystemVersion() {
        return this.systemVersion;
    }

    public Integer getTrigger_type() {
        return this.trigger_type;
    }

    public String getType_name() {
        return this.type_name;
    }

    public Boolean isFirstConnected() {
        return this.firstConnected;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r0 = r3.detail;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isValidForModifyAction() {
        /*
            r3 = this;
            java.lang.String r0 = r3.iot_client_id
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 != 0) goto L_0x003c
            com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r0 = r3.module
            if (r0 == 0) goto L_0x003c
            com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r0 = r3.category
            if (r0 != 0) goto L_0x0012
            goto L_0x003c
        L_0x0012:
            java.lang.String r0 = r3.name
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 1
            if (r0 == 0) goto L_0x0037
            com.google.gson.i r0 = r3.detail
            if (r0 == 0) goto L_0x0025
            boolean r0 = r0.J()
            if (r0 == 0) goto L_0x0037
        L_0x0025:
            com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean r0 = r3.linkPriorityBean
            if (r0 != 0) goto L_0x0037
            java.lang.Boolean r0 = r3.enableIsolation
            if (r0 != 0) goto L_0x0037
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean r0 = r3.speedLimit
            if (r0 != 0) goto L_0x0037
            java.lang.Boolean r0 = r3.firstConnected
            if (r0 != 0) goto L_0x0037
            r0 = r2
            goto L_0x0038
        L_0x0037:
            r0 = r1
        L_0x0038:
            if (r0 == 0) goto L_0x003b
            return r1
        L_0x003b:
            return r2
        L_0x003c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean.isValidForModifyAction():boolean");
    }

    public void setAccessTime(Long l10) {
        this.accessTime = l10;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBind_status(EnumIotBindStatus enumIotBindStatus) {
        this.bind_status = enumIotBindStatus;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setBrief_state(String str) {
        this.brief_state = str;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setClient_mesh(Boolean bool) {
        this.client_mesh = bool;
    }

    public void setDetail(i iVar) {
        this.detail = iVar;
    }

    public void setEnableIsolation(Boolean bool) {
        this.enableIsolation = bool;
    }

    public void setFirstConnected(Boolean bool) {
        this.firstConnected = bool;
    }

    public void setGroup(IoTDeviceGroupBean ioTDeviceGroupBean) {
        this.group = ioTDeviceGroupBean;
    }

    public void setInet_status(EnumIotInetStatus enumIotInetStatus) {
        this.inet_status = enumIotInetStatus;
    }

    public void setInnerStatus(String str) {
        this.innerStatus = str;
    }

    public void setInterfaceType(String str) {
        this.interfaceType = str;
    }

    public void setIot_client_id(String str) {
        this.iot_client_id = str;
    }

    public void setLastOnlineTime(Integer num) {
        this.lastOnlineTime = num;
    }

    public void setLinkPriorityBean(LinkPriorityBean linkPriorityBean2) {
        this.linkPriorityBean = linkPriorityBean2;
    }

    public void setLinked_device_info(LinkedDeviceBean linkedDeviceBean) {
        this.linked_device_info = linkedDeviceBean;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOnlineTime(Integer num) {
        this.onlineTime = num;
    }

    public void setSpace_id(String str) {
        this.space_id = str;
    }

    public void setSpeedLimit(SpeedLimitInfoBean speedLimitInfoBean) {
        this.speedLimit = speedLimitInfoBean;
    }

    public void setSubcategory(Integer num) {
        this.subcategory = num;
    }

    public void setSystemVersion(String str) {
        this.systemVersion = str;
    }

    public void setTrigger_type(Integer num) {
        this.trigger_type = num;
    }

    public void setType_name(String str) {
        this.type_name = str;
    }
}
