package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerContactSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus open;

    public TriggerContactSensorFunction() {
    }

    public TriggerContactSensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("open") && (G = t10.Z("open").G()) != null) {
                this.open = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerContactSensorFunction clone() {
        try {
            return (TriggerContactSensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getOpen() {
        return this.open;
    }

    public void setOpen(EnumIotSensorStatus enumIotSensorStatus) {
        this.open = enumIotSensorStatus;
    }
}
