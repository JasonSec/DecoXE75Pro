package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.occupancytag.TriggerOccupancyArrivalFunction;
import java.io.Serializable;
import java.util.ArrayList;

public class TriggerOccupancyTagDetailBean implements Serializable, Cloneable {
    private TriggerOccupancyArrivalFunction triggerOccupancyArrivalFunction;

    public TriggerOccupancyTagDetailBean() {
    }

    public TriggerOccupancyTagDetailBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("is_arrival")) {
                this.triggerOccupancyArrivalFunction = new TriggerOccupancyArrivalFunction(t10);
            }
        }
    }

    public TriggerOccupancyTagDetailBean clone() {
        TriggerOccupancyTagDetailBean triggerOccupancyTagDetailBean;
        CloneNotSupportedException e10;
        try {
            triggerOccupancyTagDetailBean = (TriggerOccupancyTagDetailBean) super.clone();
            try {
                TriggerOccupancyArrivalFunction triggerOccupancyArrivalFunction2 = this.triggerOccupancyArrivalFunction;
                if (triggerOccupancyArrivalFunction2 != null) {
                    triggerOccupancyTagDetailBean.setTriggerOccupancyArrivalFunction(triggerOccupancyArrivalFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return triggerOccupancyTagDetailBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            triggerOccupancyTagDetailBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return triggerOccupancyTagDetailBean;
        }
        return triggerOccupancyTagDetailBean;
    }

    public TriggerOccupancyArrivalFunction getTriggerOccupancyArrivalFunction() {
        return this.triggerOccupancyArrivalFunction;
    }

    public void setTriggerOccupancyArrivalFunction(TriggerOccupancyArrivalFunction triggerOccupancyArrivalFunction2) {
        this.triggerOccupancyArrivalFunction = triggerOccupancyArrivalFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.triggerOccupancyArrivalFunction != null) {
            arrayList.add("is_arrival");
            arrayList2.add(Boolean.valueOf(this.triggerOccupancyArrivalFunction.is_arrival()));
        }
        return b.c(arrayList, arrayList2);
    }
}
