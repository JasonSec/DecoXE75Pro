package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class StandCIESensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus alarm;
    private Long cie_last_trigger_time;

    public StandCIESensorFunction() {
    }

    public StandCIESensorFunction(k kVar) {
        String G;
        if (kVar != null) {
            if (kVar.d0("alarm") && (G = kVar.Z("alarm").G()) != null) {
                this.alarm = EnumIotSensorStatus.fromString(G);
            }
            if (kVar.d0("cie_last_trigger_time")) {
                this.cie_last_trigger_time = Long.valueOf(kVar.Z("cie_last_trigger_time").v());
            }
        }
    }

    public StandCIESensorFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null) {
            if (jSONObject.has("alarm") && (optString = jSONObject.optString("alarm")) != null) {
                this.alarm = EnumIotSensorStatus.fromString(optString);
            }
            if (jSONObject.has("cie_last_trigger_time")) {
                this.cie_last_trigger_time = Long.valueOf(jSONObject.optLong("cie_last_trigger_time"));
            }
        }
    }

    public StandCIESensorFunction clone() {
        try {
            return (StandCIESensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StandCIESensorFunction)) {
            return false;
        }
        StandCIESensorFunction standCIESensorFunction = (StandCIESensorFunction) obj;
        return c.a(this.alarm, standCIESensorFunction.getAlarm()) && c.a(this.cie_last_trigger_time, standCIESensorFunction.getCie_last_trigger_time());
    }

    public EnumIotSensorStatus getAlarm() {
        return this.alarm;
    }

    public Long getCie_last_trigger_time() {
        return this.cie_last_trigger_time;
    }

    public void setAlarm(EnumIotSensorStatus enumIotSensorStatus) {
        this.alarm = enumIotSensorStatus;
    }

    public void setCie_last_trigger_time(long j10) {
        this.cie_last_trigger_time = Long.valueOf(j10);
    }
}
