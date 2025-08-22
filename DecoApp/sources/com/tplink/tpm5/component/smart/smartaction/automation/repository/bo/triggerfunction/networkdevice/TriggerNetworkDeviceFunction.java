package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.networkdevice;

import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;

public class TriggerNetworkDeviceFunction implements Serializable, Cloneable {
    private boolean connected;

    public TriggerNetworkDeviceFunction() {
    }

    public TriggerNetworkDeviceFunction(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("connected")) {
                this.connected = t10.Z("connected").f();
            }
        }
    }

    public TriggerNetworkDeviceFunction clone() {
        try {
            return (TriggerNetworkDeviceFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean isConnected() {
        return this.connected;
    }

    public void setConnected(boolean z10) {
        this.connected = z10;
    }
}
