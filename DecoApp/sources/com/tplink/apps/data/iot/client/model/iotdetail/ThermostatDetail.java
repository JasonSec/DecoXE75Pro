package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.AwayHomeFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.EcoFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.FanTimerFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.HumidityFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.HvacModeFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.TempScaleFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.TemperatureFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.TemperatureLockFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.thermostat.ThermostatCommonFunction;
import d5.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class ThermostatDetail implements a, Serializable, Cloneable {
    private AwayHomeFunction awayHomeFunctionDetail;
    private EcoFunction ecoFunctionDetail;
    private FanTimerFunction fanTimerFunctionDetail;
    private HumidityFunction humidityFunctionDetail;
    private HvacModeFunction hvacModeFunctionDetail;
    private TempScaleFunction tempScaleFunctionDetail;
    private TemperatureLockFunction temperatureLockFunctionDetail;
    private TemperatureFunction tempertureFunctionDetail;
    private ThermostatCommonFunction thermostatCommonFunctionDetail;

    public ThermostatDetail() {
    }

    public ThermostatDetail(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("valid_temp_range_c_max") || t10.d0("valid_temp_range_c_min") || t10.d0("valid_temp_range_f_max") || t10.d0("valid_temp_range_f_min") || t10.d0("amb_temp") || t10.d0("is_energy_saving_state")) {
                this.thermostatCommonFunctionDetail = new ThermostatCommonFunction(t10);
            }
            if (t10.d0("hvac_mode") || t10.d0("hvac_mode_list") || t10.d0("hvac_state")) {
                this.hvacModeFunctionDetail = new HvacModeFunction(t10);
            }
            if (t10.d0("temp_scale")) {
                this.tempScaleFunctionDetail = new TempScaleFunction(t10);
            }
            if (t10.d0("tgt_temp") || t10.d0("tgt_temp_max") || t10.d0("tgt_temp_min")) {
                this.tempertureFunctionDetail = new TemperatureFunction(t10);
            }
            if (t10.d0("humidity")) {
                this.humidityFunctionDetail = new HumidityFunction(t10);
            }
            if (t10.d0("away_home_mode")) {
                this.awayHomeFunctionDetail = new AwayHomeFunction(t10);
            }
            if (t10.d0("is_locked") || t10.d0("locked_temp_min") || t10.d0("locked_temp_min")) {
                this.temperatureLockFunctionDetail = new TemperatureLockFunction(t10);
            }
            if (t10.d0("eco_temp_max") || t10.d0("eco_temp_min")) {
                this.ecoFunctionDetail = new EcoFunction(t10);
            }
            if (t10.d0("fan_timer_active") || t10.d0("fan_timer_duration") || t10.d0("fan_remaining_time")) {
                this.fanTimerFunctionDetail = new FanTimerFunction(t10);
            }
        }
    }

    public ThermostatDetail(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("valid_temp_range_c_max") || jSONObject.has("valid_temp_range_c_min") || jSONObject.has("valid_temp_range_f_max") || jSONObject.has("valid_temp_range_f_min") || jSONObject.has("amb_temp") || jSONObject.has("is_energy_saving_state")) {
                this.thermostatCommonFunctionDetail = new ThermostatCommonFunction(jSONObject);
            }
            if (jSONObject.has("hvac_mode") || jSONObject.has("hvac_mode_list") || jSONObject.has("hvac_state")) {
                this.hvacModeFunctionDetail = new HvacModeFunction(jSONObject);
            }
            if (jSONObject.has("temp_scale")) {
                this.tempScaleFunctionDetail = new TempScaleFunction(jSONObject);
            }
            if (jSONObject.has("tgt_temp") || jSONObject.has("tgt_temp_max") || jSONObject.has("tgt_temp_min")) {
                this.tempertureFunctionDetail = new TemperatureFunction(jSONObject);
            }
            if (jSONObject.has("humidity")) {
                this.humidityFunctionDetail = new HumidityFunction(jSONObject);
            }
            if (jSONObject.has("away_home_mode")) {
                this.awayHomeFunctionDetail = new AwayHomeFunction(jSONObject);
            }
            if (jSONObject.has("is_locked") || jSONObject.has("locked_temp_min") || jSONObject.has("locked_temp_min")) {
                this.temperatureLockFunctionDetail = new TemperatureLockFunction(jSONObject);
            }
            if (jSONObject.has("eco_temp_max") || jSONObject.has("eco_temp_min")) {
                this.ecoFunctionDetail = new EcoFunction(jSONObject);
            }
            if (jSONObject.has("fan_timer_active") || jSONObject.has("fan_timer_duration") || jSONObject.has("fan_remaining_time")) {
                this.fanTimerFunctionDetail = new FanTimerFunction(jSONObject);
            }
        }
    }

    public ThermostatDetail clone() {
        ThermostatDetail thermostatDetail;
        CloneNotSupportedException e10;
        try {
            thermostatDetail = (ThermostatDetail) super.clone();
            try {
                HvacModeFunction hvacModeFunction = this.hvacModeFunctionDetail;
                if (hvacModeFunction != null) {
                    thermostatDetail.setHvacModeFunctionDetail(hvacModeFunction.clone());
                }
                ThermostatCommonFunction thermostatCommonFunction = this.thermostatCommonFunctionDetail;
                if (thermostatCommonFunction != null) {
                    thermostatDetail.setThermostatCommonFunctionDetail(thermostatCommonFunction.clone());
                }
                TempScaleFunction tempScaleFunction = this.tempScaleFunctionDetail;
                if (tempScaleFunction != null) {
                    thermostatDetail.setTempScaleFunctionDetail(tempScaleFunction.clone());
                }
                TemperatureFunction temperatureFunction = this.tempertureFunctionDetail;
                if (temperatureFunction != null) {
                    thermostatDetail.setTempertureFunctionDetail(temperatureFunction.clone());
                }
                HumidityFunction humidityFunction = this.humidityFunctionDetail;
                if (humidityFunction != null) {
                    thermostatDetail.setHumidityFunctionDetail(humidityFunction.clone());
                }
                AwayHomeFunction awayHomeFunction = this.awayHomeFunctionDetail;
                if (awayHomeFunction != null) {
                    thermostatDetail.setAwayHomeFunctionDetail(awayHomeFunction.clone());
                }
                TemperatureLockFunction temperatureLockFunction = this.temperatureLockFunctionDetail;
                if (temperatureLockFunction != null) {
                    thermostatDetail.setTemperatureLockFunctionDetail(temperatureLockFunction.clone());
                }
                EcoFunction ecoFunction = this.ecoFunctionDetail;
                if (ecoFunction != null) {
                    thermostatDetail.setEcoFunctionDetail(ecoFunction.clone());
                }
                FanTimerFunction fanTimerFunction = this.fanTimerFunctionDetail;
                if (fanTimerFunction != null) {
                    thermostatDetail.setFanTimerFunctionDetail(fanTimerFunction.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return thermostatDetail;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            thermostatDetail = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return thermostatDetail;
        }
        return thermostatDetail;
    }

    public AwayHomeFunction getAwayHomeFunctionDetail() {
        return this.awayHomeFunctionDetail;
    }

    public EcoFunction getEcoFunctionDetail() {
        return this.ecoFunctionDetail;
    }

    public FanTimerFunction getFanTimerFunctionDetail() {
        return this.fanTimerFunctionDetail;
    }

    public HumidityFunction getHumidityFunctionDetail() {
        return this.humidityFunctionDetail;
    }

    public HvacModeFunction getHvacModeFunctionDetail() {
        return this.hvacModeFunctionDetail;
    }

    public String getHvac_mode() {
        HvacModeFunction hvacModeFunction = this.hvacModeFunctionDetail;
        if (hvacModeFunction != null) {
            return hvacModeFunction.getHvac_mode();
        }
        return null;
    }

    public List<String> getHvac_mode_list() {
        HvacModeFunction hvacModeFunction = this.hvacModeFunctionDetail;
        if (hvacModeFunction != null) {
            return hvacModeFunction.getHvac_mode_list();
        }
        return null;
    }

    public TempScaleFunction getTempScaleFunctionDetail() {
        return this.tempScaleFunctionDetail;
    }

    public String getTemp_scale() {
        TempScaleFunction tempScaleFunction = this.tempScaleFunctionDetail;
        if (tempScaleFunction != null) {
            return tempScaleFunction.getTemp_scale();
        }
        return null;
    }

    public TemperatureLockFunction getTemperatureLockFunctionDetail() {
        return this.temperatureLockFunctionDetail;
    }

    public TemperatureFunction getTempertureFunctionDetail() {
        return this.tempertureFunctionDetail;
    }

    public ThermostatCommonFunction getThermostatCommonFunctionDetail() {
        return this.thermostatCommonFunctionDetail;
    }

    public void setAwayHomeFunctionDetail(AwayHomeFunction awayHomeFunction) {
        this.awayHomeFunctionDetail = awayHomeFunction;
    }

    public void setEcoFunctionDetail(EcoFunction ecoFunction) {
        this.ecoFunctionDetail = ecoFunction;
    }

    public void setFanTimerFunctionDetail(FanTimerFunction fanTimerFunction) {
        this.fanTimerFunctionDetail = fanTimerFunction;
    }

    public void setHumidityFunctionDetail(HumidityFunction humidityFunction) {
        this.humidityFunctionDetail = humidityFunction;
    }

    public void setHvacModeFunctionDetail(HvacModeFunction hvacModeFunction) {
        this.hvacModeFunctionDetail = hvacModeFunction;
    }

    public void setTempScaleFunctionDetail(TempScaleFunction tempScaleFunction) {
        this.tempScaleFunctionDetail = tempScaleFunction;
    }

    public void setTemperatureLockFunctionDetail(TemperatureLockFunction temperatureLockFunction) {
        this.temperatureLockFunctionDetail = temperatureLockFunction;
    }

    public void setTempertureFunctionDetail(TemperatureFunction temperatureFunction) {
        this.tempertureFunctionDetail = temperatureFunction;
    }

    public void setThermostatCommonFunctionDetail(ThermostatCommonFunction thermostatCommonFunction) {
        this.thermostatCommonFunctionDetail = thermostatCommonFunction;
    }

    public String toString() {
        String hvac_mode;
        Float f10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HvacModeFunction hvacModeFunction = this.hvacModeFunctionDetail;
        if (!(hvacModeFunction == null || (hvac_mode = hvacModeFunction.getHvac_mode()) == null)) {
            arrayList.add("hvac_mode");
            arrayList2.add(hvac_mode);
            if (this.tempertureFunctionDetail != null) {
                if (hvac_mode.equals("heat") || hvac_mode.equals("cool")) {
                    arrayList.add("tgt_temp");
                    f10 = this.tempertureFunctionDetail.getTgt_temp();
                } else if (hvac_mode.equals("heat_cool")) {
                    arrayList.add("tgt_temp_max");
                    arrayList2.add(this.tempertureFunctionDetail.getTgt_temp_max());
                    arrayList.add("tgt_temp_min");
                    f10 = this.tempertureFunctionDetail.getTgt_temp_min();
                }
                arrayList2.add(f10);
            }
        }
        if (this.tempScaleFunctionDetail != null) {
            arrayList.add("temp_scale");
            arrayList2.add(this.tempScaleFunctionDetail.getTemp_scale());
        }
        if (this.humidityFunctionDetail != null) {
            arrayList.add("humidity");
            arrayList2.add(this.humidityFunctionDetail.getHumidity());
        }
        if (this.awayHomeFunctionDetail != null) {
            arrayList.add("away_home_mode");
            arrayList2.add(this.awayHomeFunctionDetail.getAway_home_mode());
        }
        if (this.fanTimerFunctionDetail != null) {
            arrayList.add("fan_timer_active");
            arrayList2.add(this.fanTimerFunctionDetail.isFan_timer_active());
            arrayList.add("fan_timer_duration");
            arrayList2.add(this.fanTimerFunctionDetail.getFan_timer_duration());
        }
        return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
    }
}
