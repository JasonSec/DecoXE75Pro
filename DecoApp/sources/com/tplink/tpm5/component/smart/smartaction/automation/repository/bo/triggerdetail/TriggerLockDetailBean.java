package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.lock.TriggerLockStatusFunction;
import java.io.Serializable;
import java.util.ArrayList;

public class TriggerLockDetailBean implements Serializable, Cloneable {
    private TriggerLockStatusFunction triggerLockStatusFunction;

    public TriggerLockDetailBean() {
    }

    public TriggerLockDetailBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("lock_status")) {
                this.triggerLockStatusFunction = new TriggerLockStatusFunction(t10);
            }
        }
    }

    public TriggerLockDetailBean clone() {
        TriggerLockDetailBean triggerLockDetailBean;
        CloneNotSupportedException e10;
        try {
            triggerLockDetailBean = (TriggerLockDetailBean) super.clone();
            try {
                TriggerLockStatusFunction triggerLockStatusFunction2 = this.triggerLockStatusFunction;
                if (triggerLockStatusFunction2 != null) {
                    triggerLockDetailBean.setTriggerLockStatusFunction(triggerLockStatusFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return triggerLockDetailBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            triggerLockDetailBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return triggerLockDetailBean;
        }
        return triggerLockDetailBean;
    }

    public TriggerLockStatusFunction getTriggerLockStatusFunction() {
        return this.triggerLockStatusFunction;
    }

    public void setTriggerLockStatusFunction(TriggerLockStatusFunction triggerLockStatusFunction2) {
        this.triggerLockStatusFunction = triggerLockStatusFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TriggerLockStatusFunction triggerLockStatusFunction2 = this.triggerLockStatusFunction;
        if (!(triggerLockStatusFunction2 == null || triggerLockStatusFunction2.getLock_status() == null)) {
            arrayList.add("lock_status");
            arrayList2.add(this.triggerLockStatusFunction.getLock_status().toString());
        }
        return b.c(arrayList, arrayList2);
    }
}
