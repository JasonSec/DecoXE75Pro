package com.tplink.tpm5.component.more.usb.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TimeMachineBean implements Serializable {
    @SerializedName("device_id")
    private String deviceId;
    private boolean enable;

    /* renamed from: id  reason: collision with root package name */
    private String f65640id;
    @SerializedName("storage_limit")
    private long storageLimit;
    @SerializedName("usb_list")
    private List<TimeMachineUsbBean> usbList = new ArrayList();
    private String uuid;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getId() {
        return this.f65640id;
    }

    public long getStorageLimit() {
        return this.storageLimit;
    }

    public List<TimeMachineUsbBean> getUsbList() {
        return this.usbList;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void merge(TimeMachineBean timeMachineBean) {
        String str = timeMachineBean.f65640id;
        if (str != null) {
            this.f65640id = str;
        }
        String str2 = timeMachineBean.uuid;
        if (str2 != null) {
            this.uuid = str2;
        }
        String str3 = timeMachineBean.deviceId;
        if (str3 != null) {
            this.deviceId = str3;
        }
        this.enable = timeMachineBean.enable;
        this.storageLimit = timeMachineBean.storageLimit;
        HashMap hashMap = new HashMap(this.usbList.size());
        for (TimeMachineUsbBean next : this.usbList) {
            hashMap.put(next.getId(), next);
        }
        for (TimeMachineUsbBean next2 : timeMachineBean.usbList) {
            TimeMachineUsbBean timeMachineUsbBean = (TimeMachineUsbBean) hashMap.get(next2.getId());
            if (timeMachineUsbBean != null) {
                timeMachineUsbBean.merge(next2);
            }
        }
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setId(String str) {
        this.f65640id = str;
    }

    public void setStorageLimit(long j10) {
        this.storageLimit = j10;
    }

    public void setUsbList(List<TimeMachineUsbBean> list) {
        this.usbList = list;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }
}
