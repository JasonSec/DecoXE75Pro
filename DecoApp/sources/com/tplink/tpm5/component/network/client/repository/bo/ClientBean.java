package com.tplink.tpm5.component.network.client.repository.bo;

import android.text.TextUtils;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.SafeIntegerTypeAdapter;
import java.io.Serializable;
import java.util.Objects;

public class ClientBean implements Serializable, Cloneable, Comparable<ClientBean> {
    private static final long serialVersionUID = 6772167531086508858L;
    @SerializedName("access_time")
    private Long accessTime;
    @SerializedName("brand")
    private String brand;
    @SerializedName("client_mesh")
    private Boolean clientMesh;
    @SerializedName("client_type")
    private String clientType;
    private transient String clientTypeBackup;
    @SerializedName("custom_client_type")
    private String customClientType;
    @SerializedName("enable_isolation")
    private Boolean enableIsolation;
    @SerializedName("enable_priority")
    private boolean enablePriority;
    @SerializedName("first_connected")
    private Boolean firstConnected;
    @SerializedName("has_set_client_type")
    private Boolean hasSetClientType;
    @SerializedName("interface")
    private String interfaceType;

    /* renamed from: ip  reason: collision with root package name */
    private String f72469ip;
    @SerializedName("last_online_time")
    private Integer lastOnlineTime;
    @SerializedName("link_priority")
    private LinkPriorityBean linkPriorityBean;
    @SerializedName("linked_device_info")
    private LinkedDeviceBean linkedDeviceInfo;
    private String mac;
    @SerializedName("model")
    private String model;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private Boolean online;
    @SerializedName("online_time")
    private Integer onlineTime;
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("remain_time")
    private int remainTime;
    @SerializedName("space_id")
    private String spaceId = "";
    @SerializedName("speed_limit")
    private SpeedLimitInfoBean speedLimit;
    @SerializedName("system_version")
    private String systemVersion;
    @SerializedName("time_period")
    @JsonAdapter(SafeIntegerTypeAdapter.class)
    private Integer timePeriod;
    @SerializedName("user_set_name_type")
    private boolean userSetNameType;

    public ClientBean() {
    }

    public ClientBean(String str, String str2) {
        this.name = str;
        this.clientType = str2;
    }

    public ClientBean(String str, String str2, String str3) {
        this.name = str;
        this.clientType = str2;
        this.mac = str3;
    }

    public ClientBean clone() {
        try {
            return (ClientBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int compareTo(ClientBean clientBean) {
        if (!clientBean.getName().equals(getName())) {
            return getName().compareToIgnoreCase(clientBean.getName());
        }
        if (clientBean.isOnline() == isOnline()) {
            return 0;
        }
        return clientBean.isOnline() ? 1 : -1;
    }

    public boolean diffClientDetailSettings(ClientBean clientBean) {
        if (clientBean == null || !Objects.equals(this.ownerId, clientBean.getOwnerId())) {
            return true;
        }
        LinkPriorityBean linkPriorityBean2 = this.linkPriorityBean;
        if ((linkPriorityBean2 != null && !linkPriorityBean2.equals(clientBean.getLinkPriorityBean())) || (this.linkPriorityBean == null && clientBean.getLinkPriorityBean() != null)) {
            return true;
        }
        SpeedLimitInfoBean speedLimitInfoBean = this.speedLimit;
        if ((speedLimitInfoBean == null || speedLimitInfoBean.equals(clientBean.getSpeedLimit())) && ((this.speedLimit != null || clientBean.getSpeedLimit() == null) && Objects.equals(this.timePeriod, clientBean.getTimePeriod()) && Objects.equals(Integer.valueOf(this.remainTime), Integer.valueOf(clientBean.getRemainTime())) && Objects.equals(this.clientMesh, clientBean.getClientMesh()) && Objects.equals(this.customClientType, clientBean.getCustomClientType()))) {
            return !Objects.equals(this.enableIsolation, clientBean.getEnableIsolation());
        }
        return true;
    }

    public Long getAccessTime() {
        return this.accessTime;
    }

    public String getBrand() {
        return this.brand;
    }

    public Boolean getClientMesh() {
        return this.clientMesh;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getClientTypeBackup() {
        return this.clientTypeBackup;
    }

    public String getCustomClientType() {
        return this.customClientType;
    }

    public Boolean getEnableIsolation() {
        return this.enableIsolation;
    }

    public Boolean getHasSetClientType() {
        return this.hasSetClientType;
    }

    public String getInterfaceType() {
        return this.interfaceType;
    }

    public String getIp() {
        return this.f72469ip;
    }

    public String getIpv6() {
        return null;
    }

    public Integer getLastOnlineTime() {
        return this.lastOnlineTime;
    }

    public LinkPriorityBean getLinkPriorityBean() {
        return this.linkPriorityBean;
    }

    public LinkedDeviceBean getLinkedDeviceInfo() {
        return this.linkedDeviceInfo;
    }

    public String getMac() {
        return this.mac;
    }

    public String getModel() {
        return this.model;
    }

    public String getName() {
        return this.name;
    }

    public Boolean getOnline() {
        return this.online;
    }

    public Integer getOnlineTime() {
        return this.onlineTime;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public int getRemainTime() {
        return this.remainTime;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public SpeedLimitInfoBean getSpeedLimit() {
        return this.speedLimit;
    }

    public String getSystemVersion() {
        return this.systemVersion;
    }

    public Integer getTimePeriod() {
        return this.timePeriod;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isDefaultName() {
        /*
            r4 = this;
            java.lang.String r0 = r4.name
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0019
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000d
            goto L_0x0019
        L_0x000d:
            java.lang.String r0 = "unknown"
            java.lang.String r3 = r4.name
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L_0x0018
            return r2
        L_0x0018:
            return r1
        L_0x0019:
            java.lang.String r0 = r4.clientType
            if (r0 == 0) goto L_0x0085
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0025
            goto L_0x0085
        L_0x0025:
            java.lang.String r0 = r4.clientType
            int r3 = r0.hashCode()
            switch(r3) {
                case -1109985830: goto L_0x0075;
                case -881377690: goto L_0x006b;
                case -542181465: goto L_0x0061;
                case -314718182: goto L_0x0057;
                case 3571: goto L_0x004d;
                case 106069776: goto L_0x0043;
                case 106642798: goto L_0x0039;
                case 500006792: goto L_0x002f;
                default: goto L_0x002e;
            }
        L_0x002e:
            goto L_0x007f
        L_0x002f:
            java.lang.String r3 = "entertainment"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007f
            r0 = 5
            goto L_0x0080
        L_0x0039:
            java.lang.String r3 = "phone"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007f
            r0 = r1
            goto L_0x0080
        L_0x0043:
            java.lang.String r3 = "other"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007f
            r0 = 7
            goto L_0x0080
        L_0x004d:
            java.lang.String r3 = "pc"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007f
            r0 = 6
            goto L_0x0080
        L_0x0057:
            java.lang.String r3 = "printer"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007f
            r0 = 2
            goto L_0x0080
        L_0x0061:
            java.lang.String r3 = "iot_device"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007f
            r0 = r2
            goto L_0x0080
        L_0x006b:
            java.lang.String r3 = "tablet"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007f
            r0 = 4
            goto L_0x0080
        L_0x0075:
            java.lang.String r3 = "laptop"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x007f
            r0 = 3
            goto L_0x0080
        L_0x007f:
            r0 = -1
        L_0x0080:
            switch(r0) {
                case 0: goto L_0x0084;
                case 1: goto L_0x0084;
                case 2: goto L_0x0084;
                case 3: goto L_0x0084;
                case 4: goto L_0x0084;
                case 5: goto L_0x0084;
                case 6: goto L_0x0084;
                default: goto L_0x0083;
            }
        L_0x0083:
            return r2
        L_0x0084:
            return r1
        L_0x0085:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.repository.bo.ClientBean.isDefaultName():boolean");
    }

    public boolean isEnableIsolation() {
        Boolean bool = this.enableIsolation;
        return bool != null && bool.booleanValue();
    }

    public boolean isEnablePriority() {
        return this.enablePriority;
    }

    public Boolean isFirstConnected() {
        return this.firstConnected;
    }

    public boolean isOnline() {
        return Boolean.TRUE.equals(this.online);
    }

    public boolean isOnlyIPV6Client() {
        return false;
    }

    public boolean isSpeedLimitEnabled() {
        SpeedLimitInfoBean speedLimitInfoBean = this.speedLimit;
        return speedLimitInfoBean != null && speedLimitInfoBean.isEnable();
    }

    public boolean isUnknownClient(String str) {
        return isDefaultName() || str.equalsIgnoreCase(this.name);
    }

    public boolean isUserSetNameType() {
        return this.userSetNameType;
    }

    public void mergeClient(ClientBean clientBean) {
        if (!TextUtils.isEmpty(clientBean.getIp())) {
            this.f72469ip = clientBean.getIp();
        }
        if (!TextUtils.isEmpty(clientBean.getMac())) {
            this.mac = clientBean.getMac();
        }
        if (!TextUtils.isEmpty(clientBean.getName())) {
            this.name = clientBean.getName();
        }
        if (!TextUtils.isEmpty(clientBean.getClientType())) {
            this.clientType = clientBean.getClientType();
        }
        if (clientBean.getOwnerId() != null) {
            this.ownerId = clientBean.getOwnerId();
        }
        if (!TextUtils.isEmpty(clientBean.getSpaceId())) {
            this.spaceId = clientBean.getSpaceId();
        }
        this.enablePriority = clientBean.isEnablePriority();
        this.remainTime = clientBean.getRemainTime();
        if (clientBean.getTimePeriod() != null) {
            this.timePeriod = clientBean.getTimePeriod();
        }
        this.userSetNameType = clientBean.isUserSetNameType();
        if (!TextUtils.isEmpty(clientBean.getInterfaceType())) {
            this.interfaceType = clientBean.getInterfaceType();
        }
        if (clientBean.getClientMesh() != null) {
            this.clientMesh = clientBean.getClientMesh();
        }
        if (clientBean.getLinkedDeviceInfo() != null) {
            this.linkedDeviceInfo = clientBean.getLinkedDeviceInfo();
        }
        if (clientBean.getLinkPriorityBean() != null) {
            this.linkPriorityBean = clientBean.getLinkPriorityBean();
        }
        if (clientBean.getEnableIsolation() != null) {
            this.enableIsolation = clientBean.getEnableIsolation();
        }
        if (clientBean.getSpeedLimit() != null) {
            this.speedLimit = clientBean.getSpeedLimit();
        }
        if (clientBean.getAccessTime() != null) {
            this.accessTime = clientBean.getAccessTime();
        }
        if (clientBean.getHasSetClientType() != null) {
            this.hasSetClientType = clientBean.getHasSetClientType();
        }
        if (clientBean.getCustomClientType() != null) {
            this.customClientType = clientBean.getCustomClientType();
            this.clientType = clientBean.getCustomClientType();
        }
        if (clientBean.getSystemVersion() != null) {
            this.systemVersion = clientBean.getSystemVersion();
        }
        if (clientBean.getBrand() != null) {
            this.brand = clientBean.getBrand();
        }
        if (!TextUtils.isEmpty(clientBean.getClientTypeBackup())) {
            this.clientTypeBackup = clientBean.getClientTypeBackup();
        }
        if (clientBean.isFirstConnected() != null) {
            this.firstConnected = clientBean.isFirstConnected();
        }
        if (clientBean.getOnlineTime() != null) {
            this.onlineTime = clientBean.getOnlineTime();
        }
        if (clientBean.getLastOnlineTime() != null) {
            this.lastOnlineTime = clientBean.getLastOnlineTime();
        }
    }

    public void setAccessTime(Long l10) {
        this.accessTime = l10;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setClientMesh(Boolean bool) {
        this.clientMesh = bool;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setClientTypeBackup(String str) {
        this.clientTypeBackup = str;
    }

    public void setCustomClientType(String str) {
        this.customClientType = str;
    }

    public void setEnableIsolation(Boolean bool) {
        this.enableIsolation = bool;
    }

    public void setEnablePriority(boolean z10) {
        this.enablePriority = z10;
    }

    public void setFirstConnected(boolean z10) {
        this.firstConnected = Boolean.valueOf(z10);
    }

    public void setHasSetClientType(Boolean bool) {
        this.hasSetClientType = bool;
    }

    public void setInterfaceType(String str) {
        this.interfaceType = str;
    }

    public void setIp(String str) {
        this.f72469ip = str;
    }

    public void setLastOnlineTime(int i10) {
        this.lastOnlineTime = Integer.valueOf(i10);
    }

    public void setLinkPriorityBean(LinkPriorityBean linkPriorityBean2) {
        this.linkPriorityBean = linkPriorityBean2;
    }

    public void setLinkedDeviceInfo(LinkedDeviceBean linkedDeviceBean) {
        this.linkedDeviceInfo = linkedDeviceBean;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOnline(Boolean bool) {
        this.online = bool;
    }

    public void setOnlineTime(int i10) {
        this.onlineTime = Integer.valueOf(i10);
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setRemainTime(int i10) {
        this.remainTime = i10;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }

    public void setSpeedLimit(SpeedLimitInfoBean speedLimitInfoBean) {
        this.speedLimit = speedLimitInfoBean;
    }

    public void setSystemVersion(String str) {
        this.systemVersion = str;
    }

    public void setTimePeriod(Integer num) {
        this.timePeriod = num;
    }

    public void setUserSetNameType(boolean z10) {
        this.userSetNameType = z10;
    }
}
