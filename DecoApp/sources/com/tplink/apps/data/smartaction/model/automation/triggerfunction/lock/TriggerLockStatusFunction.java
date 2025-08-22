package com.tplink.apps.data.smartaction.model.automation.triggerfunction.lock;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotLockStatus;
import java.io.Serializable;

public class TriggerLockStatusFunction implements Serializable, Cloneable {
    private EnumIotLockStatus lock_status;

    public TriggerLockStatusFunction() {
    }

    public TriggerLockStatusFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("lock_status") && (G = t10.Z("lock_status").G()) != null) {
                this.lock_status = EnumIotLockStatus.fromString(G);
            }
        }
    }

    public TriggerLockStatusFunction clone() {
        try {
            return (TriggerLockStatusFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotLockStatus getLock_status() {
        return this.lock_status;
    }

    public void setLock_status(EnumIotLockStatus enumIotLockStatus) {
        this.lock_status = enumIotLockStatus;
    }
}
