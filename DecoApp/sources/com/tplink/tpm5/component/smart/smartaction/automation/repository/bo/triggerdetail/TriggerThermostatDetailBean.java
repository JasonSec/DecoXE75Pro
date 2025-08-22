package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotThermostatAwayHomeMode;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.common.TriggerTemperatureFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.thermostat.TriggerAwayHomeFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.thermostat.TriggerHumidityFunction;
import java.io.Serializable;
import java.util.ArrayList;

public class TriggerThermostatDetailBean implements Serializable, Cloneable {
    private TriggerAwayHomeFunction triggerAwayHomeFunction;
    private TriggerHumidityFunction triggerHumidityFunction;
    private TriggerTemperatureFunction triggerTemperatureFunction;

    public TriggerThermostatDetailBean() {
    }

    public TriggerThermostatDetailBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("temp_scale") || t10.d0("amb_temp_min") || t10.d0("amb_temp_max")) {
                this.triggerTemperatureFunction = new TriggerTemperatureFunction(t10);
            }
            if (t10.d0("humidity_min") || t10.d0("humidity_max")) {
                this.triggerHumidityFunction = new TriggerHumidityFunction(t10);
            }
            if (t10.d0("away_home_mode")) {
                this.triggerAwayHomeFunction = new TriggerAwayHomeFunction(t10);
            }
        }
    }

    public TriggerThermostatDetailBean clone() {
        TriggerThermostatDetailBean triggerThermostatDetailBean;
        CloneNotSupportedException e10;
        try {
            triggerThermostatDetailBean = (TriggerThermostatDetailBean) super.clone();
            try {
                TriggerAwayHomeFunction triggerAwayHomeFunction2 = this.triggerAwayHomeFunction;
                if (triggerAwayHomeFunction2 != null) {
                    triggerThermostatDetailBean.setTriggerAwayHomeFunction(triggerAwayHomeFunction2.clone());
                }
                TriggerHumidityFunction triggerHumidityFunction2 = this.triggerHumidityFunction;
                if (triggerHumidityFunction2 != null) {
                    triggerThermostatDetailBean.setTriggerHumidityFunction(triggerHumidityFunction2.clone());
                }
                TriggerTemperatureFunction triggerTemperatureFunction2 = this.triggerTemperatureFunction;
                if (triggerTemperatureFunction2 != null) {
                    triggerThermostatDetailBean.setTriggerTemperatureFunction(triggerTemperatureFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return triggerThermostatDetailBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            triggerThermostatDetailBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return triggerThermostatDetailBean;
        }
        return triggerThermostatDetailBean;
    }

    public double getAmb_temp_max() {
        TriggerTemperatureFunction triggerTemperatureFunction2 = this.triggerTemperatureFunction;
        if (triggerTemperatureFunction2 != null) {
            return triggerTemperatureFunction2.getAmb_temp_max();
        }
        return 0.0d;
    }

    public double getAmb_temp_min() {
        TriggerTemperatureFunction triggerTemperatureFunction2 = this.triggerTemperatureFunction;
        if (triggerTemperatureFunction2 != null) {
            return triggerTemperatureFunction2.getAmb_temp_min();
        }
        return 0.0d;
    }

    public EnumIotThermostatAwayHomeMode getAway_home_mode() {
        TriggerAwayHomeFunction triggerAwayHomeFunction2 = this.triggerAwayHomeFunction;
        if (triggerAwayHomeFunction2 != null) {
            return triggerAwayHomeFunction2.getAway_home_mode();
        }
        return null;
    }

    public double getHumidity_max() {
        TriggerHumidityFunction triggerHumidityFunction2 = this.triggerHumidityFunction;
        if (triggerHumidityFunction2 != null) {
            return triggerHumidityFunction2.getHumidity_max();
        }
        return 0.0d;
    }

    public double getHumidity_min() {
        TriggerHumidityFunction triggerHumidityFunction2 = this.triggerHumidityFunction;
        if (triggerHumidityFunction2 != null) {
            return triggerHumidityFunction2.getHumidity_min();
        }
        return 0.0d;
    }

    public String getTemp_scale() {
        TriggerTemperatureFunction triggerTemperatureFunction2 = this.triggerTemperatureFunction;
        if (triggerTemperatureFunction2 != null) {
            return triggerTemperatureFunction2.getTemp_scale();
        }
        return null;
    }

    public TriggerAwayHomeFunction getTriggerAwayHomeFunction() {
        return this.triggerAwayHomeFunction;
    }

    public TriggerHumidityFunction getTriggerHumidityFunction() {
        return this.triggerHumidityFunction;
    }

    public TriggerTemperatureFunction getTriggerTemperatureFunction() {
        return this.triggerTemperatureFunction;
    }

    public void setTriggerAwayHomeFunction(TriggerAwayHomeFunction triggerAwayHomeFunction2) {
        this.triggerAwayHomeFunction = triggerAwayHomeFunction2;
    }

    public void setTriggerHumidityFunction(TriggerHumidityFunction triggerHumidityFunction2) {
        this.triggerHumidityFunction = triggerHumidityFunction2;
    }

    public void setTriggerTemperatureFunction(TriggerTemperatureFunction triggerTemperatureFunction2) {
        this.triggerTemperatureFunction = triggerTemperatureFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.triggerTemperatureFunction != null) {
            arrayList.add("temp_scale");
            arrayList2.add(this.triggerTemperatureFunction.getTemp_scale());
            arrayList.add("amb_temp_min");
            arrayList2.add(Double.valueOf(this.triggerTemperatureFunction.getAmb_temp_min()));
            arrayList.add("amb_temp_max");
            arrayList2.add(Double.valueOf(this.triggerTemperatureFunction.getAmb_temp_max()));
        }
        if (this.triggerHumidityFunction != null) {
            arrayList.add("humidity_min");
            arrayList2.add(Double.valueOf(this.triggerHumidityFunction.getHumidity_min()));
            arrayList.add("humidity_max");
            arrayList2.add(Double.valueOf(this.triggerHumidityFunction.getHumidity_max()));
        }
        TriggerAwayHomeFunction triggerAwayHomeFunction2 = this.triggerAwayHomeFunction;
        if (!(triggerAwayHomeFunction2 == null || triggerAwayHomeFunction2.getAway_home_mode() == null)) {
            arrayList.add("away_home_mode");
            arrayList2.add(this.triggerAwayHomeFunction.getAway_home_mode().toString());
        }
        return b.c(arrayList, arrayList2);
    }
}
