package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.common;

import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;

public class TriggerOnOffFunction implements Serializable, Cloneable {
    private boolean is_on;

    public TriggerOnOffFunction() {
    }

    public TriggerOnOffFunction(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("is_on")) {
                this.is_on = t10.Z("is_on").f();
            }
        }
    }

    public TriggerOnOffFunction clone() {
        try {
            return (TriggerOnOffFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean is_on() {
        return this.is_on;
    }

    public void setIs_on(boolean z10) {
        this.is_on = z10;
    }
}
