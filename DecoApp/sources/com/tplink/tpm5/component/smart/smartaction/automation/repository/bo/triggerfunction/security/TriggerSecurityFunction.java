package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.security;

import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;

public class TriggerSecurityFunction implements Serializable, Cloneable {
    private String security_type;

    public TriggerSecurityFunction() {
    }

    public TriggerSecurityFunction(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("security_type")) {
                this.security_type = t10.Z("security_type").G();
            }
        }
    }

    public TriggerSecurityFunction clone() {
        try {
            return (TriggerSecurityFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getSecurity_type() {
        return this.security_type;
    }

    public void setSecurity_type(String str) {
        this.security_type = str;
    }
}
