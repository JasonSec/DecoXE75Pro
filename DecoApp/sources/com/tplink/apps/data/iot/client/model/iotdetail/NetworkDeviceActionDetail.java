package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotfunction.networkdevice.NetworkDeviceFunction;
import com.tplink.apps.data.iot.client.util.a;
import java.io.Serializable;
import java.util.ArrayList;

public class NetworkDeviceActionDetail implements Serializable, Cloneable {
    private NetworkDeviceFunction networkDeviceFunction;

    public NetworkDeviceActionDetail() {
    }

    public NetworkDeviceActionDetail(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("enable_priority") || t10.d0("remain_time")) {
                this.networkDeviceFunction = new NetworkDeviceFunction(t10);
            }
        }
    }

    public NetworkDeviceActionDetail clone() {
        try {
            return (NetworkDeviceActionDetail) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public NetworkDeviceFunction getNetworkDeviceFunction() {
        return this.networkDeviceFunction;
    }

    public int getRemain_time() {
        NetworkDeviceFunction networkDeviceFunction2 = this.networkDeviceFunction;
        if (networkDeviceFunction2 != null) {
            return networkDeviceFunction2.getRemain_time();
        }
        return 0;
    }

    public boolean isEnable_priority() {
        NetworkDeviceFunction networkDeviceFunction2 = this.networkDeviceFunction;
        return networkDeviceFunction2 != null && networkDeviceFunction2.isEnable_priority().booleanValue();
    }

    public boolean isHighPriorityLevel() {
        NetworkDeviceFunction networkDeviceFunction2 = this.networkDeviceFunction;
        return networkDeviceFunction2 != null && "high".equals(networkDeviceFunction2.getPriorityLevel()) && this.networkDeviceFunction.isEnable_priority().booleanValue();
    }

    public boolean isLowPriorityLevel() {
        NetworkDeviceFunction networkDeviceFunction2 = this.networkDeviceFunction;
        return networkDeviceFunction2 != null && "low".equals(networkDeviceFunction2.getPriorityLevel()) && this.networkDeviceFunction.isEnable_priority().booleanValue();
    }

    public boolean isMiddlePriorityLevel() {
        NetworkDeviceFunction networkDeviceFunction2 = this.networkDeviceFunction;
        return networkDeviceFunction2 != null && ("middle".equals(networkDeviceFunction2.getPriorityLevel()) || !this.networkDeviceFunction.isEnable_priority().booleanValue());
    }

    public void setNetworkDeviceFunction(NetworkDeviceFunction networkDeviceFunction2) {
        this.networkDeviceFunction = networkDeviceFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.networkDeviceFunction != null) {
            arrayList.add("enable_priority");
            arrayList2.add(this.networkDeviceFunction.isEnable_priority());
            arrayList.add("remain_time");
            arrayList2.add(Integer.valueOf(this.networkDeviceFunction.getRemain_time()));
            arrayList.add("priority_level");
            arrayList2.add(this.networkDeviceFunction.getPriorityLevel());
        }
        return a.a(arrayList, arrayList2);
    }
}
