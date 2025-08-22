package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.security.TriggerSecurityFunction;
import java.io.Serializable;
import java.util.ArrayList;

public class TriggerSecurityDetailBean implements Serializable, Cloneable {
    private TriggerSecurityFunction triggerSecurityFunction;

    public TriggerSecurityDetailBean() {
    }

    public TriggerSecurityDetailBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("security_type")) {
                this.triggerSecurityFunction = new TriggerSecurityFunction(t10);
            }
        }
    }

    public TriggerSecurityDetailBean clone() {
        TriggerSecurityDetailBean triggerSecurityDetailBean;
        CloneNotSupportedException e10;
        try {
            triggerSecurityDetailBean = (TriggerSecurityDetailBean) super.clone();
            try {
                TriggerSecurityFunction triggerSecurityFunction2 = this.triggerSecurityFunction;
                if (triggerSecurityFunction2 != null) {
                    triggerSecurityDetailBean.setTriggerSecurityFunction(triggerSecurityFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return triggerSecurityDetailBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            triggerSecurityDetailBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return triggerSecurityDetailBean;
        }
        return triggerSecurityDetailBean;
    }

    public TriggerSecurityFunction getTriggerSecurityFunction() {
        return this.triggerSecurityFunction;
    }

    public void setTriggerSecurityFunction(TriggerSecurityFunction triggerSecurityFunction2) {
        this.triggerSecurityFunction = triggerSecurityFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.triggerSecurityFunction != null) {
            arrayList.add("security_type");
            arrayList2.add(this.triggerSecurityFunction.getSecurity_type());
        }
        return b.c(arrayList, arrayList2);
    }
}
