package com.tplink.apps.data.iot.client.model.base;

import a5.a;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.EnumIotBindStatus;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotInetStatus;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.IoTClientGroupBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkPriorityBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean;
import com.tplink.apps.data.iot.client.model.network.SimpleSpeedLimitBean;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;

public class IotClientBean implements Serializable, Comparable<IotClientBean>, Cloneable {
    static final int IOT_SUBCATEGORY_BIT_0 = 1;
    static final int IOT_SUBCATEGORY_BIT_1 = 2;
    static final int IOT_SUBCATEGORY_BIT_2 = 4;
    static final int IOT_SUBCATEGORY_BIT_3 = 8;
    static final int IOT_SUBCATEGORY_BIT_4 = 16;
    static final int IOT_SUBCATEGORY_BIT_5 = 32;
    static final int IOT_SUBCATEGORY_BIT_6 = 64;
    static final int IOT_SUBCATEGORY_BIT_7 = 128;
    static final int IOT_SUBCATEGORY_BIT_8 = 256;
    static final int IOT_SUBCATEGORY_BIT_9 = 512;
    static final int IOT_SUBCATEGORY_BIT_A = 1024;
    static final int IOT_SUBCATEGORY_BIT_B = 2048;
    static final int IOT_SUBCATEGORY_BIT_C = 4096;
    static final int IOT_SUBCATEGORY_BIT_D = 8192;
    static final int IOT_SUBCATEGORY_BIT_E = 16384;
    static final int IOT_SUBCATEGORY_BIT_F = 32768;
    @SerializedName("access_time")
    private Long accessTime;
    private String avatar;
    private EnumIotBindStatus bind_status;
    @SerializedName("brand")
    private String brand;
    private String brief_state;
    private EnumIotCategoryType category;
    private Boolean client_mesh;
    @SerializedName("enable_isolation")
    private Boolean enableIsolation;
    @SerializedName("first_connected")
    private Boolean firstConnected;
    private IoTClientGroupBean group;
    private EnumIotInetStatus inet_status;
    @SerializedName("inner_status")
    private String innerStatus;
    @SerializedName("interface")
    private String interfaceType;
    private String iot_client_id;
    @SerializedName("is_inherit")
    private Boolean isInherit;
    @SerializedName("last_online_time")
    private Integer lastOnlineTime;
    private SimpleLinkedDeviceBean linked_device_info;
    @SerializedName("model")
    private String model;
    private EnumIotModuleType module;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("online_time")
    private Integer onlineTime;
    private ScheduleBean schedule;
    @SerializedName("link_priority")
    private SimpleLinkPriorityBean simpleLinkPriorityBean;
    private String space_id;
    @SerializedName("speed_limit")
    private SimpleSpeedLimitBean speedLimit;
    private Integer subcategory;
    private SystemLocationBean system;
    @SerializedName("system_version")
    private String systemVersion;
    private TimeZoneBean time;
    private Integer trigger_type;
    @JsonAdapter(Base64TypeAdapter.class)
    private String type_name;

    public IotClientBean clone() {
        try {
            return (IotClientBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int compareTo(@NonNull IotClientBean iotClientBean) {
        if (TextUtils.isEmpty(this.space_id)) {
            return 0;
        }
        return (!TextUtils.isEmpty(iotClientBean.getSpace_id()) && this.space_id.compareTo(iotClientBean.getSpace_id()) <= 0) ? 0 : 1;
    }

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

    public Object getDetail() {
        return null;
    }

    public Boolean getEnableIsolation() {
        return this.enableIsolation;
    }

    public IoTClientGroupBean getGroup() {
        return this.group;
    }

    public EnumIotInetStatus getInet_status() {
        return this.inet_status;
    }

    public Boolean getInherit() {
        return this.isInherit;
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

    public String getIp() {
        if (this instanceof a) {
            return ((a) this).getIp();
        }
        if (this instanceof y4.a) {
            return ((y4.a) this).getIp();
        }
        return null;
    }

    public Integer getLastOnlineTime() {
        return this.lastOnlineTime;
    }

    public SimpleLinkPriorityBean getLinkPriorityBean() {
        return this.simpleLinkPriorityBean;
    }

    public SimpleLinkedDeviceBean getLinked_device_info() {
        return this.linked_device_info;
    }

    public String getMac() {
        if (this instanceof a) {
            return ((a) this).getMac();
        }
        if (this instanceof com.tplink.apps.data.iot.client.model.base.hue.a) {
            return ((com.tplink.apps.data.iot.client.model.base.hue.a) this).getMac();
        }
        if (this instanceof y4.a) {
            return ((y4.a) this).getMac();
        }
        return null;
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

    public ScheduleBean getSchedule() {
        return this.schedule;
    }

    public String getSpace_id() {
        return this.space_id;
    }

    public SimpleSpeedLimitBean getSpeedLimit() {
        return this.speedLimit;
    }

    public Integer getSubcategory() {
        return this.subcategory;
    }

    public SystemLocationBean getSystem() {
        return this.system;
    }

    public String getSystemVersion() {
        return this.systemVersion;
    }

    public TimeZoneBean getTime() {
        return this.time;
    }

    public Integer getTrigger_type() {
        return this.trigger_type;
    }

    public String getType_name() {
        return this.type_name;
    }

    public boolean isEnableIsolation() {
        Boolean bool = this.enableIsolation;
        return bool != null && bool.booleanValue();
    }

    public Boolean isFirstConnected() {
        return this.firstConnected;
    }

    public boolean isOnline() {
        return EnumIotInetStatus.ONLINE == getInet_status();
    }

    public boolean isSameClient(IotClientBean iotClientBean) {
        return (iotClientBean == null || iotClientBean.getIot_client_id() == null || iotClientBean.getModule() == null || !iotClientBean.getIot_client_id().equals(getIot_client_id()) || !iotClientBean.getModule().equals(getModule())) ? false : true;
    }

    public boolean isSameGroupClient(IotClientBean iotClientBean) {
        if (iotClientBean == null || iotClientBean.getGroup() == null || getGroup() == null) {
            return false;
        }
        return iotClientBean.getGroup().getId().equals(getGroup().getId());
    }

    public boolean isSpeedLimited() {
        SimpleSpeedLimitBean simpleSpeedLimitBean = this.speedLimit;
        return simpleSpeedLimitBean != null && simpleSpeedLimitBean.isEnable();
    }

    public boolean isZigbeeClient() {
        return EnumIotModuleType.ZIGBEE == getModule();
    }

    public void mergeClientBean(IotClientBean iotClientBean) {
        if (this.module == null) {
            this.module = iotClientBean.getModule();
        }
        if (this.type_name == null) {
            this.type_name = iotClientBean.getType_name();
        }
        if (this.name == null) {
            this.name = iotClientBean.getName();
        }
        if (this.inet_status == null) {
            this.inet_status = iotClientBean.getInet_status();
        }
        if (this.bind_status == null) {
            this.bind_status = iotClientBean.getBind_status();
        }
        if (this.space_id == null) {
            this.space_id = iotClientBean.getSpace_id();
        }
        if (this.brief_state == null) {
            this.brief_state = iotClientBean.getBrief_state();
        }
        if (this.category == null) {
            this.category = iotClientBean.getCategory();
        }
        if (this.subcategory == null) {
            this.subcategory = iotClientBean.getSubcategory();
        }
        if (this.trigger_type == null) {
            this.trigger_type = iotClientBean.getTrigger_type();
        }
        if (this.linked_device_info == null) {
            this.linked_device_info = iotClientBean.getLinked_device_info();
        }
        if (this.client_mesh == null) {
            this.client_mesh = iotClientBean.getClient_mesh();
        }
        if (this.group == null) {
            this.group = iotClientBean.getGroup();
        }
        if (this.simpleLinkPriorityBean == null) {
            this.simpleLinkPriorityBean = iotClientBean.getLinkPriorityBean();
        }
        if (this.interfaceType == null) {
            this.interfaceType = iotClientBean.getInterfaceType();
        }
        if (this.enableIsolation == null) {
            this.enableIsolation = iotClientBean.getEnableIsolation();
        }
        if (this.interfaceType == null) {
            this.interfaceType = iotClientBean.getInterfaceType();
        }
        if (this.speedLimit == null) {
            this.speedLimit = iotClientBean.getSpeedLimit();
        }
        if (this.accessTime == null) {
            this.accessTime = iotClientBean.getAccessTime();
        }
        if (this.innerStatus == null && iotClientBean.getInnerStatus() != null) {
            this.innerStatus = iotClientBean.getInnerStatus();
        }
        if (this.model == null) {
            this.model = iotClientBean.getModel();
        }
        if (this.brand == null) {
            this.brand = iotClientBean.getBrand();
        }
        if (this.systemVersion == null) {
            this.systemVersion = iotClientBean.getSystemVersion();
        }
        if (this.firstConnected == null) {
            this.firstConnected = iotClientBean.isFirstConnected();
        }
        if (this.onlineTime == null) {
            this.onlineTime = iotClientBean.getOnlineTime();
        }
        if (this.lastOnlineTime == null) {
            this.lastOnlineTime = iotClientBean.getLastOnlineTime();
        }
    }

    public boolean needPwdToControl() {
        return "need_pwd_to_control".equals(this.innerStatus);
    }

    public boolean needUpdateIoTFirmware() {
        return "need_update_iot_firmware".equals(this.innerStatus);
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

    public void setDetail(Object obj) {
    }

    public void setEnableIsolation(Boolean bool) {
        this.enableIsolation = bool;
    }

    public void setFirstConnected(Boolean bool) {
        this.firstConnected = bool;
    }

    public void setGroup(IoTClientGroupBean ioTClientGroupBean) {
        this.group = ioTClientGroupBean;
    }

    public void setInet_status(EnumIotInetStatus enumIotInetStatus) {
        this.inet_status = enumIotInetStatus;
    }

    public void setInherit(Boolean bool) {
        this.isInherit = bool;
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

    public void setLinkPriorityBean(SimpleLinkPriorityBean simpleLinkPriorityBean2) {
        this.simpleLinkPriorityBean = simpleLinkPriorityBean2;
    }

    public void setLinked_device_info(SimpleLinkedDeviceBean simpleLinkedDeviceBean) {
        this.linked_device_info = simpleLinkedDeviceBean;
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

    public void setSchedule(ScheduleBean scheduleBean) {
        this.schedule = scheduleBean;
    }

    public void setSpace_id(String str) {
        this.space_id = str;
    }

    public void setSpeedLimit(SimpleSpeedLimitBean simpleSpeedLimitBean) {
        this.speedLimit = simpleSpeedLimitBean;
    }

    public void setSubcategory(Integer num) {
        this.subcategory = num;
    }

    public void setSystem(SystemLocationBean systemLocationBean) {
        this.system = systemLocationBean;
    }

    public void setSystemVersion(String str) {
        this.systemVersion = str;
    }

    public void setTime(TimeZoneBean timeZoneBean) {
        this.time = timeZoneBean;
    }

    public void setTrigger_type(Integer num) {
        this.trigger_type = num;
    }

    public void setType_name(String str) {
        this.type_name = str;
    }
}
