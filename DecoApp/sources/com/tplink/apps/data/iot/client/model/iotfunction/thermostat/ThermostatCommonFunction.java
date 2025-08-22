package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class ThermostatCommonFunction implements Serializable, Cloneable {
    private Float amb_temp;
    private Boolean is_energy_saving_state;
    private Float valid_temp_range_c_max;
    private Float valid_temp_range_c_min;
    private Float valid_temp_range_f_max;
    private Float valid_temp_range_f_min;

    public ThermostatCommonFunction() {
    }

    public ThermostatCommonFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("valid_temp_range_c_max")) {
                this.valid_temp_range_c_max = Float.valueOf(kVar.Z("valid_temp_range_c_max").n());
            }
            if (kVar.d0("valid_temp_range_c_min")) {
                this.valid_temp_range_c_min = Float.valueOf(kVar.Z("valid_temp_range_c_min").n());
            }
            if (kVar.d0("valid_temp_range_f_max")) {
                this.valid_temp_range_f_max = Float.valueOf(kVar.Z("valid_temp_range_f_max").n());
            }
            if (kVar.d0("valid_temp_range_f_min")) {
                this.valid_temp_range_f_min = Float.valueOf(kVar.Z("valid_temp_range_f_min").n());
            }
            if (kVar.d0("amb_temp")) {
                this.amb_temp = Float.valueOf(kVar.Z("amb_temp").n());
            }
            if (kVar.d0("is_energy_saving_state")) {
                this.is_energy_saving_state = Boolean.valueOf(kVar.Z("is_energy_saving_state").f());
            }
        }
    }

    public ThermostatCommonFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("valid_temp_range_c_max")) {
                this.valid_temp_range_c_max = Float.valueOf((float) jSONObject.optDouble("valid_temp_range_c_max"));
            }
            if (jSONObject.has("valid_temp_range_c_min")) {
                this.valid_temp_range_c_min = Float.valueOf((float) jSONObject.optDouble("valid_temp_range_c_min"));
            }
            if (jSONObject.has("valid_temp_range_f_max")) {
                this.valid_temp_range_f_max = Float.valueOf((float) jSONObject.optDouble("valid_temp_range_f_max"));
            }
            if (jSONObject.has("valid_temp_range_f_min")) {
                this.valid_temp_range_f_min = Float.valueOf((float) jSONObject.optDouble("valid_temp_range_f_min"));
            }
            if (jSONObject.has("amb_temp")) {
                this.amb_temp = Float.valueOf((float) jSONObject.optDouble("amb_temp"));
            }
            if (jSONObject.has("is_energy_saving_state")) {
                this.is_energy_saving_state = Boolean.valueOf(jSONObject.optBoolean("is_energy_saving_state"));
            }
        }
    }

    public ThermostatCommonFunction clone() {
        try {
            return (ThermostatCommonFunction) super.clone();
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
        if (!(obj instanceof ThermostatCommonFunction)) {
            return false;
        }
        ThermostatCommonFunction thermostatCommonFunction = (ThermostatCommonFunction) obj;
        return c.a(this.valid_temp_range_c_max, thermostatCommonFunction.getValid_temp_range_c_max()) && c.a(this.valid_temp_range_c_min, thermostatCommonFunction.getValid_temp_range_c_min()) && c.a(this.valid_temp_range_f_max, thermostatCommonFunction.getValid_temp_range_f_max()) && c.a(this.valid_temp_range_f_min, thermostatCommonFunction.getValid_temp_range_f_min()) && c.a(this.amb_temp, thermostatCommonFunction.getAmb_temp()) && c.a(this.is_energy_saving_state, thermostatCommonFunction.is_energy_saving_state());
    }

    public Float getAmb_temp() {
        return this.amb_temp;
    }

    public Float getValid_temp_range_c_max() {
        return this.valid_temp_range_c_max;
    }

    public Float getValid_temp_range_c_min() {
        return this.valid_temp_range_c_min;
    }

    public Float getValid_temp_range_f_max() {
        return this.valid_temp_range_f_max;
    }

    public Float getValid_temp_range_f_min() {
        return this.valid_temp_range_f_min;
    }

    public Boolean is_energy_saving_state() {
        return this.is_energy_saving_state;
    }

    public void setAmb_temp(float f10) {
        this.amb_temp = Float.valueOf(f10);
    }

    public void setIs_energy_saving_state(boolean z10) {
        this.is_energy_saving_state = Boolean.valueOf(z10);
    }

    public void setValid_temp_range_c_max(float f10) {
        this.valid_temp_range_c_max = Float.valueOf(f10);
    }

    public void setValid_temp_range_c_min(float f10) {
        this.valid_temp_range_c_min = Float.valueOf(f10);
    }

    public void setValid_temp_range_f_max(float f10) {
        this.valid_temp_range_f_max = Float.valueOf(f10);
    }

    public void setValid_temp_range_f_min(float f10) {
        this.valid_temp_range_f_min = Float.valueOf(f10);
    }
}
