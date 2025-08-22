package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerWaterSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus water;

    public TriggerWaterSensorFunction() {
    }

    public TriggerWaterSensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("water") && (G = t10.Z("water").G()) != null) {
                this.water = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerWaterSensorFunction clone() {
        try {
            return (TriggerWaterSensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getWater() {
        return this.water;
    }

    public void setWater(EnumIotSensorStatus enumIotSensorStatus) {
        this.water = enumIotSensorStatus;
    }
}
