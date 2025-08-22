package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class FanTimerFunction implements Serializable, Cloneable {
    private Integer fan_remaining_time;
    private Boolean fan_timer_active;
    private Integer fan_timer_duration;

    public FanTimerFunction() {
    }

    public FanTimerFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("fan_timer_active")) {
                this.fan_timer_active = Boolean.valueOf(kVar.Z("fan_timer_active").f());
            }
            if (kVar.d0("fan_timer_duration")) {
                this.fan_timer_duration = Integer.valueOf(kVar.Z("fan_timer_duration").o());
            }
            if (kVar.d0("fan_remaining_time")) {
                this.fan_remaining_time = Integer.valueOf(kVar.Z("fan_remaining_time").o());
            }
        }
    }

    public FanTimerFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("fan_timer_active")) {
                this.fan_timer_active = Boolean.valueOf(jSONObject.optBoolean("fan_timer_active"));
            }
            if (jSONObject.has("fan_timer_duration")) {
                this.fan_timer_duration = Integer.valueOf(jSONObject.optInt("fan_timer_duration"));
            }
            if (jSONObject.has("fan_remaining_time")) {
                this.fan_remaining_time = Integer.valueOf(jSONObject.optInt("fan_remaining_time"));
            }
        }
    }

    public FanTimerFunction clone() {
        try {
            return (FanTimerFunction) super.clone();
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
        if (!(obj instanceof FanTimerFunction)) {
            return false;
        }
        FanTimerFunction fanTimerFunction = (FanTimerFunction) obj;
        return c.a(this.fan_timer_active, fanTimerFunction.isFan_timer_active()) && c.a(this.fan_remaining_time, fanTimerFunction.getFan_remaining_time()) && c.a(this.fan_timer_duration, fanTimerFunction.getFan_timer_duration());
    }

    public Integer getFan_remaining_time() {
        return this.fan_remaining_time;
    }

    public Integer getFan_timer_duration() {
        return this.fan_timer_duration;
    }

    public Boolean isFan_timer_active() {
        return this.fan_timer_active;
    }

    public void setFan_remaining_time(int i10) {
        this.fan_remaining_time = Integer.valueOf(i10);
    }

    public void setFan_timer_active(boolean z10) {
        this.fan_timer_active = Boolean.valueOf(z10);
    }

    public void setFan_timer_duration(int i10) {
        this.fan_timer_duration = Integer.valueOf(i10);
    }
}
