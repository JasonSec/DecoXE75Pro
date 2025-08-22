package com.tplink.apps.data.iot.client.model.iotfunction.common;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class TimeUsageFunction implements Serializable, Cloneable {
    private Double time_usage_past30;
    private Double time_usage_past7;
    private Double time_usage_today;

    public TimeUsageFunction() {
    }

    public TimeUsageFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("time_usage_today")) {
                this.time_usage_today = Double.valueOf(kVar.Z("time_usage_today").m());
            }
            if (kVar.d0("time_usage_past7")) {
                this.time_usage_past7 = Double.valueOf(kVar.Z("time_usage_past7").m());
            }
            if (kVar.d0("time_usage_past30")) {
                this.time_usage_past30 = Double.valueOf(kVar.Z("time_usage_past30").m());
            }
        }
    }

    public TimeUsageFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("time_usage_today")) {
                this.time_usage_today = Double.valueOf(jSONObject.optDouble("time_usage_today"));
            }
            if (jSONObject.has("time_usage_past7")) {
                this.time_usage_past7 = Double.valueOf(jSONObject.optDouble("time_usage_past7"));
            }
            if (jSONObject.has("time_usage_past30")) {
                this.time_usage_past30 = Double.valueOf(jSONObject.optDouble("time_usage_past30"));
            }
        }
    }

    public TimeUsageFunction clone() {
        try {
            return (TimeUsageFunction) super.clone();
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
        if (!(obj instanceof TimeUsageFunction)) {
            return false;
        }
        TimeUsageFunction timeUsageFunction = (TimeUsageFunction) obj;
        return c.a(this.time_usage_past7, timeUsageFunction.getTime_usage_past7()) && c.a(this.time_usage_today, timeUsageFunction.getTime_usage_today()) && c.a(this.time_usage_past30, timeUsageFunction.getTime_usage_past30());
    }

    public Double getTime_usage_past30() {
        return this.time_usage_past30;
    }

    public Double getTime_usage_past7() {
        return this.time_usage_past7;
    }

    public Double getTime_usage_today() {
        return this.time_usage_today;
    }

    public void setTime_usage_past30(Double d10) {
        this.time_usage_past30 = d10;
    }

    public void setTime_usage_past7(Double d10) {
        this.time_usage_past7 = d10;
    }

    public void setTime_usage_today(Double d10) {
        this.time_usage_today = d10;
    }
}
