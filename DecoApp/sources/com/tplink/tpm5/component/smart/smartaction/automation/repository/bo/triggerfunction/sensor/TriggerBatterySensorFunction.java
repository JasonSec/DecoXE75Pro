package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerBatterySensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus battery;

    public TriggerBatterySensorFunction() {
    }

    public TriggerBatterySensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("battery") && (G = t10.Z("battery").G()) != null) {
                this.battery = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerBatterySensorFunction clone() {
        try {
            return (TriggerBatterySensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getBattery() {
        return this.battery;
    }

    public void setBattery(EnumIotSensorStatus enumIotSensorStatus) {
        this.battery = enumIotSensorStatus;
    }
}
