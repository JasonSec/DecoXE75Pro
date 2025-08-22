package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.common.TriggerOnOffFunction;
import java.io.Serializable;
import java.util.ArrayList;

public class TriggerLightStripDetailBean implements Serializable, Cloneable {
    private TriggerOnOffFunction triggerOnOffFunction;

    public TriggerLightStripDetailBean() {
    }

    public TriggerLightStripDetailBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("is_on")) {
                this.triggerOnOffFunction = new TriggerOnOffFunction(t10);
            }
        }
    }

    public TriggerLightStripDetailBean clone() {
        TriggerLightStripDetailBean triggerLightStripDetailBean;
        CloneNotSupportedException e10;
        try {
            triggerLightStripDetailBean = (TriggerLightStripDetailBean) super.clone();
            try {
                TriggerOnOffFunction triggerOnOffFunction2 = this.triggerOnOffFunction;
                if (triggerOnOffFunction2 != null) {
                    triggerLightStripDetailBean.setTriggerOnOffFunction(triggerOnOffFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return triggerLightStripDetailBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            triggerLightStripDetailBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return triggerLightStripDetailBean;
        }
        return triggerLightStripDetailBean;
    }

    public TriggerOnOffFunction getTriggerOnOffFunction() {
        return this.triggerOnOffFunction;
    }

    public void setTriggerOnOffFunction(TriggerOnOffFunction triggerOnOffFunction2) {
        this.triggerOnOffFunction = triggerOnOffFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.triggerOnOffFunction != null) {
            arrayList.add("is_on");
            arrayList2.add(Boolean.valueOf(this.triggerOnOffFunction.is_on()));
        }
        return b.c(arrayList, arrayList2);
    }
}
