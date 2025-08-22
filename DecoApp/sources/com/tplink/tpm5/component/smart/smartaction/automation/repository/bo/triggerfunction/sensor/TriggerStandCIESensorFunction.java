package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerStandCIESensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus alarm;

    public TriggerStandCIESensorFunction() {
    }

    public TriggerStandCIESensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("alarm") && (G = t10.Z("alarm").G()) != null) {
                this.alarm = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerStandCIESensorFunction clone() {
        try {
            return (TriggerStandCIESensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getAlarm() {
        return this.alarm;
    }

    public void setAlarm(EnumIotSensorStatus enumIotSensorStatus) {
        this.alarm = enumIotSensorStatus;
    }
}
