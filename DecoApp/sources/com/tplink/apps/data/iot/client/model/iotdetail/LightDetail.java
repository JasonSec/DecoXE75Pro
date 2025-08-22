package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotfunction.common.EnergyUsageFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.common.TimeUsageFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorModeFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction;
import d5.a;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONObject;

public class LightDetail implements a, Serializable, Cloneable {
    private ColorFunction colorFunction;
    private ColorModeFunction colorModeFunction;
    private ColorTemperatureFunction colorTemperatureFunction;
    private DimingDegreeFunction dimingDegreeFunction;
    private EnergyUsageFunction energyUsageFunction;
    private OnOffFunction onOffFunction;
    private TimeUsageFunction timeUsageFunction;

    public LightDetail() {
    }

    public LightDetail(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("color_mode")) {
                this.colorModeFunction = new ColorModeFunction(t10);
            }
            if (t10.d0("is_on")) {
                this.onOffFunction = new OnOffFunction(t10);
            }
            if (t10.d0("diming_degree")) {
                this.dimingDegreeFunction = new DimingDegreeFunction(t10);
            }
            if (t10.d0("color")) {
                this.colorFunction = new ColorFunction(t10);
            }
            if (t10.d0("color_temperature") || t10.d0("color_temp_min") || t10.d0("color_temp_max")) {
                this.colorTemperatureFunction = new ColorTemperatureFunction(t10);
            }
            if (t10.d0("time_usage_today") || t10.d0("time_usage_past7") || t10.d0("time_usage_past30")) {
                this.timeUsageFunction = new TimeUsageFunction(t10);
            }
            if (t10.d0("energy_usage_today") || t10.d0("energy_usage_past7") || t10.d0("energy_usage_past30")) {
                this.energyUsageFunction = new EnergyUsageFunction(t10);
            }
        }
    }

    public LightDetail(LightDetail lightDetail) {
        this.colorModeFunction = lightDetail.colorModeFunction;
        this.onOffFunction = lightDetail.onOffFunction;
        this.dimingDegreeFunction = lightDetail.dimingDegreeFunction;
        this.colorFunction = lightDetail.colorFunction;
        this.colorTemperatureFunction = lightDetail.colorTemperatureFunction;
        this.timeUsageFunction = lightDetail.timeUsageFunction;
        this.energyUsageFunction = lightDetail.energyUsageFunction;
    }

    public LightDetail(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("color_mode")) {
                this.colorModeFunction = new ColorModeFunction(jSONObject);
            }
            if (jSONObject.has("is_on")) {
                this.onOffFunction = new OnOffFunction(jSONObject);
            }
            if (jSONObject.has("diming_degree")) {
                this.dimingDegreeFunction = new DimingDegreeFunction(jSONObject);
            }
            if (jSONObject.has("color")) {
                this.colorFunction = new ColorFunction(jSONObject);
            }
            if (jSONObject.has("color_temperature") || jSONObject.has("color_temp_min") || jSONObject.has("color_temp_max")) {
                this.colorTemperatureFunction = new ColorTemperatureFunction(jSONObject);
            }
            if (jSONObject.has("time_usage_today") || jSONObject.has("time_usage_past7") || jSONObject.has("time_usage_past30")) {
                this.timeUsageFunction = new TimeUsageFunction(jSONObject);
            }
            if (jSONObject.has("energy_usage_today") || jSONObject.has("energy_usage_past7") || jSONObject.has("energy_usage_past30")) {
                this.energyUsageFunction = new EnergyUsageFunction(jSONObject);
            }
        }
    }

    public LightDetail clone() {
        LightDetail lightDetail;
        CloneNotSupportedException e10;
        try {
            lightDetail = (LightDetail) super.clone();
            try {
                ColorModeFunction colorModeFunction2 = this.colorModeFunction;
                if (colorModeFunction2 != null) {
                    lightDetail.setColorModeFunction(colorModeFunction2.clone());
                }
                OnOffFunction onOffFunction2 = this.onOffFunction;
                if (onOffFunction2 != null) {
                    lightDetail.setOnOffFunction(onOffFunction2.clone());
                }
                DimingDegreeFunction dimingDegreeFunction2 = this.dimingDegreeFunction;
                if (dimingDegreeFunction2 != null) {
                    lightDetail.setDimingDegreeFunction(dimingDegreeFunction2.clone());
                }
                ColorFunction colorFunction2 = this.colorFunction;
                if (colorFunction2 != null) {
                    lightDetail.setColorFunction(colorFunction2.clone());
                }
                ColorTemperatureFunction colorTemperatureFunction2 = this.colorTemperatureFunction;
                if (colorTemperatureFunction2 != null) {
                    lightDetail.setColorTemperatureFunction(colorTemperatureFunction2.clone());
                }
                TimeUsageFunction timeUsageFunction2 = this.timeUsageFunction;
                if (timeUsageFunction2 != null) {
                    lightDetail.setTimeUsageFunction(timeUsageFunction2.clone());
                }
                EnergyUsageFunction energyUsageFunction2 = this.energyUsageFunction;
                if (energyUsageFunction2 != null) {
                    lightDetail.setEnergyUsageFunction(energyUsageFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return lightDetail;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            lightDetail = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return lightDetail;
        }
        return lightDetail;
    }

    public int getColor() {
        ColorFunction colorFunction2 = this.colorFunction;
        if (colorFunction2 != null) {
            return colorFunction2.getColor().intValue();
        }
        return -1;
    }

    public ColorFunction getColorFunction() {
        return this.colorFunction;
    }

    public ColorModeFunction getColorModeFunction() {
        return this.colorModeFunction;
    }

    public ColorTemperatureFunction getColorTemperatureFunction() {
        return this.colorTemperatureFunction;
    }

    public int getColor_temperature() {
        ColorTemperatureFunction colorTemperatureFunction2 = this.colorTemperatureFunction;
        if (colorTemperatureFunction2 != null) {
            return colorTemperatureFunction2.getColor_temperature().intValue();
        }
        return -1;
    }

    public DimingDegreeFunction getDimingDegreeFunction() {
        return this.dimingDegreeFunction;
    }

    public int getDiming_degree() {
        DimingDegreeFunction dimingDegreeFunction2 = this.dimingDegreeFunction;
        if (dimingDegreeFunction2 != null) {
            return dimingDegreeFunction2.getDiming_degree().intValue();
        }
        return 0;
    }

    public EnergyUsageFunction getEnergyUsageFunction() {
        return this.energyUsageFunction;
    }

    public OnOffFunction getOnOffFunction() {
        return this.onOffFunction;
    }

    public TimeUsageFunction getTimeUsageFunction() {
        return this.timeUsageFunction;
    }

    public boolean is_on() {
        OnOffFunction onOffFunction2 = this.onOffFunction;
        return onOffFunction2 != null && onOffFunction2.is_on().booleanValue();
    }

    public void setColorFunction(ColorFunction colorFunction2) {
        this.colorFunction = colorFunction2;
    }

    public void setColorModeFunction(ColorModeFunction colorModeFunction2) {
        this.colorModeFunction = colorModeFunction2;
    }

    public void setColorTemperatureFunction(ColorTemperatureFunction colorTemperatureFunction2) {
        this.colorTemperatureFunction = colorTemperatureFunction2;
    }

    public void setDimingDegreeFunction(DimingDegreeFunction dimingDegreeFunction2) {
        this.dimingDegreeFunction = dimingDegreeFunction2;
    }

    public void setEnergyUsageFunction(EnergyUsageFunction energyUsageFunction2) {
        this.energyUsageFunction = energyUsageFunction2;
    }

    public void setOnOffFunction(OnOffFunction onOffFunction2) {
        this.onOffFunction = onOffFunction2;
    }

    public void setTimeUsageFunction(TimeUsageFunction timeUsageFunction2) {
        this.timeUsageFunction = timeUsageFunction2;
    }

    public String toString() {
        Integer color_temperature;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.onOffFunction != null) {
            arrayList.add("is_on");
            arrayList2.add(this.onOffFunction.is_on());
        }
        if (this.dimingDegreeFunction != null) {
            arrayList.add("diming_degree");
            arrayList2.add(this.dimingDegreeFunction.getDiming_degree());
        }
        if (this.colorFunction != null) {
            arrayList.add("color");
            color_temperature = this.colorFunction.getColor();
        } else {
            if (this.colorTemperatureFunction != null) {
                arrayList.add("color_temperature");
                color_temperature = this.colorTemperatureFunction.getColor_temperature();
            }
            return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
        }
        arrayList2.add(color_temperature);
        return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
    }
}
