package com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerSmokeSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus smoke;

    public TriggerSmokeSensorFunction() {
    }

    public TriggerSmokeSensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("smoke") && (G = t10.Z("smoke").G()) != null) {
                this.smoke = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerSmokeSensorFunction clone() {
        try {
            return (TriggerSmokeSensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getSmoke() {
        return this.smoke;
    }

    public void setSmoke(EnumIotSensorStatus enumIotSensorStatus) {
        this.smoke = enumIotSensorStatus;
    }
}
