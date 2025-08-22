package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerCOSensorFunction implements Serializable, Cloneable {

    /* renamed from: co  reason: collision with root package name */
    private EnumIotSensorStatus f79311co;

    public TriggerCOSensorFunction() {
    }

    public TriggerCOSensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("co") && (G = t10.Z("co").G()) != null) {
                this.f79311co = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerCOSensorFunction clone() {
        try {
            return (TriggerCOSensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getCo() {
        return this.f79311co;
    }

    public void setCo(EnumIotSensorStatus enumIotSensorStatus) {
        this.f79311co = enumIotSensorStatus;
    }
}
