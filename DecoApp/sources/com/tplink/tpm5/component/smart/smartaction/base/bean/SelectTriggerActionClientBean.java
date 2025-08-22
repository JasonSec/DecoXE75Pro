package com.tplink.tpm5.component.smart.smartaction.base.bean;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean;

public class SelectTriggerActionClientBean extends TriggerActionClientBean implements Comparable<SelectTriggerActionClientBean> {
    private ClientSampleModel clientModel;

    /* renamed from: ip  reason: collision with root package name */
    private String f79336ip;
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

    public int compareTo(SelectTriggerActionClientBean selectTriggerActionClientBean) {
        String name = getName();
        String name2 = selectTriggerActionClientBean.getName();
        boolean z10 = true;
        boolean z11 = isOnlineNetworkDevice() || isOnlineIoTDevice();
        if (!selectTriggerActionClientBean.isOnlineNetworkDevice() && !selectTriggerActionClientBean.isOnlineIoTDevice()) {
            z10 = false;
        }
        return q7.h(name, z11, getMac(), name2, z10, selectTriggerActionClientBean.getMac());
    }

    public ClientSampleModel getClientModel() {
        return this.clientModel;
    }

    public String getIp() {
        return this.f79336ip;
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

    public void setClientModel(ClientSampleModel clientSampleModel) {
        this.clientModel = clientSampleModel;
    }

    public void setIp(String str) {
        this.f79336ip = str;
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
