package com.tplink.apps.data.smartaction.model.automation.triggerfunction.sensor;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import java.io.Serializable;

public class TriggerCOSensorFunction implements Serializable, Cloneable {

    /* renamed from: co  reason: collision with root package name */
    private EnumIotSensorStatus f29234co;

    public TriggerCOSensorFunction() {
    }

    public TriggerCOSensorFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("co") && (G = t10.Z("co").G()) != null) {
                this.f29234co = EnumIotSensorStatus.fromString(G);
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
        return this.f29234co;
    }

    public void setCo(EnumIotSensorStatus enumIotSensorStatus) {
        this.f29234co = enumIotSensorStatus;
    }
}
