package com.tplink.apps.data.smartaction.model.automation.triggerdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.util.a;
import com.tplink.apps.data.smartaction.model.automation.triggerfunction.common.TriggerOnOffFunction;
import java.io.Serializable;
import java.util.ArrayList;

public class TriggerSwitchDetailBean implements Serializable, Cloneable {
    private TriggerOnOffFunction triggerOnOffFunction;

    public TriggerSwitchDetailBean() {
    }

    public TriggerSwitchDetailBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("is_on")) {
                this.triggerOnOffFunction = new TriggerOnOffFunction(t10);
            }
        }
    }

    public TriggerSwitchDetailBean clone() {
        TriggerSwitchDetailBean triggerSwitchDetailBean;
        CloneNotSupportedException e10;
        try {
            triggerSwitchDetailBean = (TriggerSwitchDetailBean) super.clone();
            try {
                TriggerOnOffFunction triggerOnOffFunction2 = this.triggerOnOffFunction;
                if (triggerOnOffFunction2 != null) {
                    triggerSwitchDetailBean.setTriggerOnOffFunction(triggerOnOffFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return triggerSwitchDetailBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            triggerSwitchDetailBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return triggerSwitchDetailBean;
        }
        return triggerSwitchDetailBean;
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
        return a.a(arrayList, arrayList2);
    }
}
