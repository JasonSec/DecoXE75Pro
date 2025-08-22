package com.tplink.apps.data.iot.client.model.network;

import android.text.TextUtils;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;
import java.util.List;

public class SimpleClientBean implements Serializable, Cloneable, Comparable<SimpleClientBean> {
    private boolean block;
    private boolean cameraBlock;
    @SerializedName("client_type")
    private String clientType;
    private List<EnumIoTClientConnectionType> connectionType;

    /* renamed from: ip  reason: collision with root package name */
    private String f28407ip;
    private String mac;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private Boolean online;
    private boolean priority;
    private int prioritySignal;
    private boolean speedLimit;

    public SimpleClientBean() {
    }

    public SimpleClientBean(String str, String str2) {
        this.name = str;
        this.clientType = str2;
    }

    public SimpleClientBean(String str, String str2, String str3) {
        this.name = str2;
        this.clientType = str3;
        this.mac = str;
    }

    public SimpleClientBean(String str, String str2, String str3, String str4, Boolean bool) {
        this.f28407ip = str;
        this.mac = str2;
        this.name = str3;
        this.clientType = str4;
        this.online = bool;
    }

    public SimpleClientBean clone() {
        try {
            return (SimpleClientBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int compareTo(SimpleClientBean simpleClientBean) {
        if (!simpleClientBean.getName().equals(getName())) {
            return getName().compareToIgnoreCase(simpleClientBean.getName());
        }
        if (simpleClientBean.isOnline() == isOnline()) {
            return 0;
        }
        return simpleClientBean.isOnline() ? 1 : -1;
    }

    public String getClientType() {
        return this.clientType;
    }

    public List<EnumIoTClientConnectionType> getConnectionType() {
        return this.connectionType;
    }

    public String getIp() {
        return this.f28407ip;
    }

    public String getMac() {
        return this.mac;
    }

    public String getName() {
        return this.name;
    }

    public Boolean getOnline() {
        return this.online;
    }

    public int getPrioritySignal() {
        return this.prioritySignal;
    }

    public boolean isBlock() {
        return this.block;
    }

    public boolean isCameraBlock() {
        return this.cameraBlock;
    }

    public boolean isOnline() {
        return Boolean.TRUE.equals(this.online);
    }

    public boolean isPriority() {
        return this.priority;
    }

    public boolean isSpeedLimit() {
        return this.speedLimit;
    }

    public void mergeClient(SimpleClientBean simpleClientBean) {
        if (!TextUtils.isEmpty(simpleClientBean.getIp())) {
            this.f28407ip = simpleClientBean.getIp();
        }
        if (!TextUtils.isEmpty(simpleClientBean.getMac())) {
            this.mac = simpleClientBean.getMac();
        }
        if (!TextUtils.isEmpty(simpleClientBean.getName())) {
            this.name = simpleClientBean.getName();
        }
        if (!TextUtils.isEmpty(simpleClientBean.getClientType())) {
            this.clientType = simpleClientBean.getClientType();
        }
        this.block = simpleClientBean.block;
        this.cameraBlock = simpleClientBean.cameraBlock;
        this.priority = simpleClientBean.priority;
        this.speedLimit = simpleClientBean.speedLimit;
        this.connectionType = simpleClientBean.connectionType;
        this.prioritySignal = simpleClientBean.prioritySignal;
    }

    public void setBlock(boolean z10) {
        this.block = z10;
    }

    public void setCameraBlock(boolean z10) {
        this.cameraBlock = z10;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setConnectionType(List<EnumIoTClientConnectionType> list) {
        this.connectionType = list;
    }

    public void setIp(String str) {
        this.f28407ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOnline(Boolean bool) {
        this.online = bool;
    }

    public void setPriority(boolean z10) {
        this.priority = z10;
    }

    public void setPrioritySignal(int i10) {
        this.prioritySignal = i10;
    }

    public void setSpeedLimit(boolean z10) {
        this.speedLimit = z10;
    }
}
