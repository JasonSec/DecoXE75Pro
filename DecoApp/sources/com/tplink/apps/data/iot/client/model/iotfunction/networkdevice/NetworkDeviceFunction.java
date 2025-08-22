package com.tplink.apps.data.iot.client.model.iotfunction.networkdevice;

import com.google.gson.annotations.SerializedName;
import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;

public class NetworkDeviceFunction implements Serializable, Cloneable {
    private Boolean enable_priority;
    @SerializedName("priority_level")
    private String priorityLevel;
    private int remain_time;

    public NetworkDeviceFunction() {
    }

    public NetworkDeviceFunction(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("enable_priority")) {
                this.enable_priority = Boolean.valueOf(t10.Z("enable_priority").f());
            }
            if (t10.d0("remain_time")) {
                this.remain_time = t10.Z("remain_time").o();
            }
            if (t10.d0("priority_level")) {
                this.priorityLevel = t10.Z("priority_level").G();
            }
        }
    }

    public NetworkDeviceFunction clone() {
        try {
            return (NetworkDeviceFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getPriorityLevel() {
        return this.priorityLevel;
    }

    public int getRemain_time() {
        return this.remain_time;
    }

    public Boolean isEnable_priority() {
        return this.enable_priority;
    }

    public void setEnable_priority(Boolean bool) {
        this.enable_priority = bool;
    }

    public void setPriorityLevel(String str) {
        this.priorityLevel = str;
    }

    public void setRemain_time(int i10) {
        this.remain_time = i10;
    }
}
