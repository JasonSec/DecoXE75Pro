package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerMotionSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus presence;

    public TriggerMotionSensorFunction() {
    }

    public TriggerMotionSensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("presence") && (G = t10.Z("presence").G()) != null) {
                this.presence = EnumIotSensorStatus.fromString(G);
            }
        }
    }

    public TriggerMotionSensorFunction clone() {
        try {
            return (TriggerMotionSensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotSensorStatus getPresence() {
        return this.presence;
    }

    public void setPresence(EnumIotSensorStatus enumIotSensorStatus) {
        this.presence = enumIotSensorStatus;
    }
}
