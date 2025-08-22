package com.tplink.apps.feature.smart.smartaction.base.bean;

import com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;

public class SelectTriggerActionClientBean extends TriggerActionClientBean implements Comparable<SelectTriggerActionClientBean> {
    private ClientSimpleModel clientModel;

    /* renamed from: ip  reason: collision with root package name */
    private String f42509ip;
    private boolean isOnlineIoTDevice;
    private Boolean isOnlineNetworkDevice;
    private boolean isSelect;
    private String mac;

    public SelectTriggerActionClientBean() {
    }

    public SelectTriggerActionClientBean(TriggerActionClientBean triggerActionClientBean) {
        super(triggerActionClientBean);
        this.isSelect = false;
    }

    public SelectTriggerActionClientBean(TriggerActionClientBean triggerActionClientBean, boolean z10) {
        super(triggerActionClientBean);
        this.isSelect = z10;
    }

    public SelectTriggerActionClientBean(boolean z10) {
        this.isSelect = z10;
    }

    private int compareOnlineThenName(String str, boolean z10, String str2, String str3, boolean z11, String str4) {
        if (str == null && str3 == null) {
            if (str2 == null && str4 == null) {
                return 0;
            }
            if (str2 == null) {
                return 1;
            }
            if (str4 == null) {
                return -1;
            }
            return str2.compareToIgnoreCase(str4);
        } else if (str == null) {
            return 1;
        } else {
            if (str3 == null) {
                return -1;
            }
            return z10 == z11 ? str.compareToIgnoreCase(str3) : z11 ? 1 : -1;
        }
    }

    public int compareTo(SelectTriggerActionClientBean selectTriggerActionClientBean) {
        return compareOnlineThenName(getName(), isOnlineNetworkDevice() || isOnlineIoTDevice(), getMac(), selectTriggerActionClientBean.getName(), selectTriggerActionClientBean.isOnlineNetworkDevice() || selectTriggerActionClientBean.isOnlineIoTDevice(), selectTriggerActionClientBean.getMac());
    }

    public ClientSimpleModel getClientModel() {
        return this.clientModel;
    }

    public String getIp() {
        return this.f42509ip;
    }

    public Boolean getIsOnlineNetworkDevice() {
        return this.isOnlineNetworkDevice;
    }

    public String getMac() {
        return this.mac;
    }

    public boolean isOnlineIoTDevice() {
        return this.isOnlineIoTDevice;
    }

    public boolean isOnlineNetworkDevice() {
        return Boolean.TRUE.equals(this.isOnlineNetworkDevice);
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setClientModel(ClientSimpleModel clientSimpleModel) {
        this.clientModel = clientSimpleModel;
    }

    public void setIp(String str) {
        this.f42509ip = str;
    }

    public void setIsOnlineNetworkDevice(Boolean bool) {
        this.isOnlineNetworkDevice = bool;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setOnlineIoTDevice(boolean z10) {
        this.isOnlineIoTDevice = z10;
    }

    public void setSelect(boolean z10) {
        this.isSelect = z10;
    }
}
