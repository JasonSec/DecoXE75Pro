package com.tplink.apps.data.smartaction.model.automation.triggerdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.util.a;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.networkdevice.TriggerNetworkDeviceFunction;
import java.io.Serializable;
import java.util.ArrayList;

public class TriggerNetworkDeviceDetailBean implements Serializable, Cloneable {
    private TriggerNetworkDeviceFunction triggerNetworkDeviceFunction;

    public TriggerNetworkDeviceDetailBean() {
    }

    public TriggerNetworkDeviceDetailBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("connected")) {
                this.triggerNetworkDeviceFunction = new TriggerNetworkDeviceFunction(t10);
            }
        }
    }

    public TriggerNetworkDeviceDetailBean clone() {
        TriggerNetworkDeviceDetailBean triggerNetworkDeviceDetailBean;
        CloneNotSupportedException e10;
        try {
            triggerNetworkDeviceDetailBean = (TriggerNetworkDeviceDetailBean) super.clone();
            try {
                TriggerNetworkDeviceFunction triggerNetworkDeviceFunction2 = this.triggerNetworkDeviceFunction;
                if (triggerNetworkDeviceFunction2 != null) {
                    triggerNetworkDeviceDetailBean.setTriggerNetworkDeviceFunction(triggerNetworkDeviceFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return triggerNetworkDeviceDetailBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            triggerNetworkDeviceDetailBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return triggerNetworkDeviceDetailBean;
        }
        return triggerNetworkDeviceDetailBean;
    }

    public TriggerNetworkDeviceFunction getTriggerNetworkDeviceFunction() {
        return this.triggerNetworkDeviceFunction;
    }

    public void setTriggerNetworkDeviceFunction(TriggerNetworkDeviceFunction triggerNetworkDeviceFunction2) {
        this.triggerNetworkDeviceFunction = triggerNetworkDeviceFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.triggerNetworkDeviceFunction != null) {
            arrayList.add("connected");
            arrayList2.add(Boolean.valueOf(this.triggerNetworkDeviceFunction.isConnected()));
        }
        return a.a(arrayList, arrayList2);
    }
}
