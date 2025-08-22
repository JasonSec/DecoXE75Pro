package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerCOSmokeSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus co_smoke;

    public TriggerCOSmokeSensorFunction() {
    }

    public TriggerCOSmokeSensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("co_smoke") && (G = t10.Z("co_smoke").G()) != null) {
                this.co_smoke = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerCOSmokeSensorFunction clone() {
        try {
            return (TriggerCOSmokeSensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getCo_smoke() {
        return this.co_smoke;
    }

    public void setCo_smoke(EnumIotSensorStatus enumIotSensorStatus) {
        this.co_smoke = enumIotSensorStatus;
    }
}
