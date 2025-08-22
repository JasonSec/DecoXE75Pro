package com.tplink.tpm5.component.network.scaffold.bean;

import android.text.SpannableString;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSignalLevelBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class NetworkDeviceBean implements Serializable {
    private boolean changed;
    private ClientBean clientBean;
    private int clientContentType;
    private String clientType;
    private String customClientType;
    private int downSpeed;
    private boolean enablePriority;
    private boolean inHnat;
    private String interfaceType;
    private IotClientBean iotClient;

    /* renamed from: ip  reason: collision with root package name */
    private String f74764ip;
    private SpannableString ipWithColor;
    private String ipv6;
    private boolean isBlocked;
    private boolean isCameraSecurityBlocked;
    private boolean isIotDevice;
    private boolean isLinkAgentDevice;
    private boolean isSpeedLimitEnabled;
    private String mac;
    private SpannableString macWithColor;
    private String name;
    private SpannableString nameWithColor;
    private boolean online;
    private String ownerName;
    private int remainTime;
    private int signalLevel;
    private String spaceId;
    private int upSpeed;
    private boolean userSetNameType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ClientContentType {
        public static final int CLIENT_CONTENT_TYPE_IP = 1;
        public static final int CLIENT_CONTENT_TYPE_MAC = 2;
        public static final int CLIENT_CONTENT_TYPE_SPEED = 0;
    }

    public NetworkDeviceBean() {
    }

    public NetworkDeviceBean(IotClientBean iotClientBean) {
        this.iotClient = iotClientBean;
        this.name = iotClientBean.getName();
        this.mac = ExtensionsKt.o(iotClientBean);
        this.online = iotClientBean.isOnline();
        this.isIotDevice = true;
        this.clientType = "iot_device";
        this.interfaceType = iotClientBean.getInterfaceType() == null ? h0.f73000b : iotClientBean.getInterfaceType();
        this.isSpeedLimitEnabled = iotClientBean.isSpeedLimited();
    }

    public NetworkDeviceBean(ClientBean clientBean2) {
        this.clientBean = clientBean2;
        this.name = clientBean2.getName();
        this.online = clientBean2.isOnline();
        this.isIotDevice = false;
        this.clientType = clientBean2.getClientType();
        this.customClientType = clientBean2.getCustomClientType();
        this.interfaceType = clientBean2.getInterfaceType() == null ? h0.f73000b : clientBean2.getInterfaceType();
        this.isSpeedLimitEnabled = clientBean2.isSpeedLimitEnabled();
    }

    public NetworkDeviceBean(ClientBean clientBean2, ClientSpeedBean clientSpeedBean, String str, boolean z10, boolean z11, boolean z12) {
        this.clientBean = clientBean2;
        this.f74764ip = clientBean2.getIp();
        this.ipv6 = clientBean2.getIpv6();
        this.clientType = clientBean2.getClientType() != null ? clientBean2.getClientType() : "other";
        this.customClientType = clientBean2.getCustomClientType();
        this.mac = clientBean2.getMac();
        this.name = clientBean2.getName();
        this.ownerName = str;
        this.remainTime = clientBean2.getRemainTime();
        this.online = clientBean2.isOnline();
        this.spaceId = clientBean2.getSpaceId();
        this.interfaceType = clientBean2.getInterfaceType();
        this.enablePriority = !z11 && clientBean2.isEnablePriority();
        this.isSpeedLimitEnabled = clientBean2.isSpeedLimitEnabled();
        this.isLinkAgentDevice = z12;
        if (!z10 || clientSpeedBean == null) {
            this.downSpeed = -1;
            this.upSpeed = -1;
            this.inHnat = false;
            return;
        }
        this.downSpeed = clientSpeedBean.getDownSpeed();
        this.upSpeed = clientSpeedBean.getUpSpeed();
        this.inHnat = clientSpeedBean.getInHnat().booleanValue();
    }

    private int getMaxSignalLevel(ClientSignalLevelBean clientSignalLevelBean) {
        if (clientSignalLevelBean != null) {
            return Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(clientSignalLevelBean.getBand2G4(), clientSignalLevelBean.getBand5G()), clientSignalLevelBean.getBand5G1()), clientSignalLevelBean.getBand5G2()), clientSignalLevelBean.getBand6G()), clientSignalLevelBean.getBand25G()), clientSignalLevelBean.getBand26G()), clientSignalLevelBean.getBand56G()), clientSignalLevelBean.getBand256G());
        }
        return -1;
    }

    public ClientBean getClientBean() {
        return this.clientBean;
    }

    public int getClientContentType() {
        return this.clientContentType;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getCustomClientType() {
        return this.customClientType;
    }

    public int getDownSpeed() {
        return this.downSpeed;
    }

    public boolean getInHnat() {
        return this.inHnat;
    }

    public String getInterfaceType() {
        return this.interfaceType;
    }

    public IotClientBean getIotClient() {
        return this.iotClient;
    }

    public String getIp() {
        return this.f74764ip;
    }

    public SpannableString getIpWithColor() {
        return this.ipWithColor;
    }

    public String getIpv6() {
        return this.ipv6;
    }

    public String getLinkedDeviceId() {
        IotClientBean iotClientBean;
        if (!this.isIotDevice || (iotClientBean = this.iotClient) == null) {
            ClientBean clientBean2 = this.clientBean;
            if (clientBean2 == null || clientBean2.getLinkedDeviceInfo() == null) {
                return null;
            }
            return this.clientBean.getLinkedDeviceInfo().getDeviceId();
        } else if (iotClientBean.getLinked_device_info() != null) {
            return this.iotClient.getLinked_device_info().getDeviceId();
        } else {
            return null;
        }
    }

    public String getMac() {
        return this.mac;
    }

    public SpannableString getMacWithColor() {
        return this.macWithColor;
    }

    public String getName() {
        return this.name;
    }

    public SpannableString getNameWithColor() {
        return this.nameWithColor;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public int getRemainTime() {
        return this.remainTime;
    }

    public int getSignalLevel() {
        int i10;
        ClientBean clientBean2;
        if (this.isIotDevice || (clientBean2 = this.clientBean) == null || clientBean2.getLinkedDeviceInfo() == null) {
            IotClientBean iotClientBean = this.iotClient;
            if (!(iotClientBean == null || iotClientBean.getLinked_device_info() == null)) {
                i10 = this.iotClient.getLinked_device_info().getPrioritySignal();
            }
            return this.signalLevel;
        }
        i10 = getMaxSignalLevel(this.clientBean.getLinkedDeviceInfo().getSignalLevel());
        this.signalLevel = i10;
        return this.signalLevel;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public int getUpSpeed() {
        return this.upSpeed;
    }

    public boolean isBlocked() {
        return this.isBlocked;
    }

    public boolean isCameraSecurityBlocked() {
        return this.isCameraSecurityBlocked;
    }

    public boolean isChanged() {
        return this.changed;
    }

    public boolean isEnablePriority() {
        return this.enablePriority;
    }

    public boolean isIotDevice() {
        return this.isIotDevice;
    }

    public boolean isLinkedAgentDevice() {
        return this.isLinkAgentDevice;
    }

    public boolean isOnline() {
        return this.online;
    }

    public boolean isSpeedLimitEnabled() {
        return this.isSpeedLimitEnabled;
    }

    public boolean isUserSetNameType() {
        return this.userSetNameType;
    }

    public boolean isWiredConnected() {
        IotClientBean iotClientBean;
        if (!this.isIotDevice || (iotClientBean = this.iotClient) == null) {
            ClientBean clientBean2 = this.clientBean;
            if (clientBean2 == null || clientBean2.getLinkedDeviceInfo() == null) {
                return false;
            }
            return this.clientBean.getLinkedDeviceInfo().isWiredConnected();
        } else if (iotClientBean.getLinked_device_info() != null) {
            return this.iotClient.getLinked_device_info().isWiredConnected();
        } else {
            return false;
        }
    }

    public boolean isWirelessGuestConnected() {
        String interfaceType2;
        IotClientBean iotClientBean;
        if (!this.isIotDevice || (iotClientBean = this.iotClient) == null) {
            ClientBean clientBean2 = this.clientBean;
            if (clientBean2 == null) {
                return false;
            }
            interfaceType2 = clientBean2.getInterfaceType();
        } else {
            interfaceType2 = iotClientBean.getInterfaceType();
        }
        return "guest".equals(interfaceType2);
    }

    public void setBlocked(boolean z10) {
        this.isBlocked = z10;
    }

    public void setCameraSecurityBlocked(boolean z10) {
        this.isCameraSecurityBlocked = z10;
    }

    public void setChanged(boolean z10) {
        this.changed = z10;
    }

    public void setClientBean(ClientBean clientBean2) {
        this.clientBean = clientBean2;
    }

    public void setClientContentType(int i10) {
        this.clientContentType = i10;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setCustomClientType(String str) {
        this.customClientType = str;
    }

    public void setDownSpeed(int i10) {
        this.downSpeed = i10;
    }

    public void setEnablePriority(boolean z10) {
        this.enablePriority = z10;
    }

    public void setInHnat(boolean z10) {
        this.inHnat = z10;
    }

    public void setInterfaceType(String str) {
        this.interfaceType = str;
    }

    public void setIotClient(IotClientBean iotClientBean) {
        this.iotClient = iotClientBean;
    }

    public void setIotDevice(boolean z10) {
        this.isIotDevice = z10;
    }

    public void setIp(String str) {
        this.f74764ip = str;
    }

    public void setIpWithColor(SpannableString spannableString) {
        this.ipWithColor = spannableString;
    }

    public void setIpv6(String str) {
        this.ipv6 = str;
    }

    public void setLinkedAgentDevice(boolean z10) {
        this.isLinkAgentDevice = z10;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setMacWithColor(SpannableString spannableString) {
        this.macWithColor = spannableString;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNameWithColor(SpannableString spannableString) {
        this.nameWithColor = spannableString;
    }

    public void setOnline(boolean z10) {
        this.online = z10;
    }

    public void setOwnerName(String str) {
        this.ownerName = str;
    }

    public void setRemainTime(int i10) {
        this.remainTime = i10;
    }

    public void setSignalLevel(int i10) {
        this.signalLevel = i10;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }

    public void setSpeedLimitEnabled(boolean z10) {
        this.isSpeedLimitEnabled = z10;
    }

    public void setUpSpeed(int i10) {
        this.upSpeed = i10;
    }

    public void setUserSetNameType(boolean z10) {
        this.userSetNameType = z10;
    }
}
