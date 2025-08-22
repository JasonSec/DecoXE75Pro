package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class MotionSensorFunction implements Serializable, Cloneable {
    private Long motion_last_trigger_time;
    private EnumIotSensorStatus presence;

    public MotionSensorFunction() {
    }

    public MotionSensorFunction(k kVar) {
        String G;
        if (kVar != null) {
            if (kVar.d0("presence") && (G = kVar.Z("presence").G()) != null) {
                this.presence = EnumIotSensorStatus.fromString(G);
            }
            if (kVar.d0("motion_last_trigger_time")) {
                this.motion_last_trigger_time = Long.valueOf(kVar.Z("motion_last_trigger_time").v());
            }
        }
    }

    public MotionSensorFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null) {
            if (jSONObject.has("presence") && (optString = jSONObject.optString("presence")) != null) {
                this.presence = EnumIotSensorStatus.fromString(optString);
            }
            if (jSONObject.has("motion_last_trigger_time")) {
                this.motion_last_trigger_time = Long.valueOf(jSONObject.optLong("motion_last_trigger_time"));
            }
        }
    }

    public MotionSensorFunction clone() {
        try {
            return (MotionSensorFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MotionSensorFunction)) {
            return false;
        }
        MotionSensorFunction motionSensorFunction = (MotionSensorFunction) obj;
        return c.a(this.presence, motionSensorFunction.getPresence()) && c.a(this.motion_last_trigger_time, motionSensorFunction.getMotion_last_trigger_time());
    }

    public Long getMotion_last_trigger_time() {
        return this.motion_last_trigger_time;
    }

    public EnumIotSensorStatus getPresence() {
        return this.presence;
    }

    public void setMotion_last_trigger_time(long j10) {
        this.motion_last_trigger_time = Long.valueOf(j10);
    }

    public void setPresence(EnumIotSensorStatus enumIotSensorStatus) {
        this.presence = enumIotSensorStatus;
    }
}
