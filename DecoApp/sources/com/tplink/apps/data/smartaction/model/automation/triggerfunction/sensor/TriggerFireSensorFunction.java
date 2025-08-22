package com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerFireSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus fire;

    public TriggerFireSensorFunction() {
    }

    public TriggerFireSensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("fire") && (G = t10.Z("fire").G()) != null) {
                this.fire = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerFireSensorFunction clone() {
        try {
            return (TriggerFireSensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getFire() {
        return this.fire;
    }

    public void setFire(EnumIotSensorStatus enumIotSensorStatus) {
        this.fire = enumIotSensorStatus;
    }
}
