package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.occupancytag;

import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;

public class TriggerOccupancyArrivalFunction implements Serializable, Cloneable {
    private boolean is_arrival;

    public TriggerOccupancyArrivalFunction() {
    }

    public TriggerOccupancyArrivalFunction(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("is_arrival")) {
                this.is_arrival = t10.Z("is_arrival").f();
            }
        }
    }

    public TriggerOccupancyArrivalFunction clone() {
        try {
            return (TriggerOccupancyArrivalFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean is_arrival() {
        return this.is_arrival;
    }

    public void setIs_arrival(boolean z10) {
        this.is_arrival = z10;
    }
}
