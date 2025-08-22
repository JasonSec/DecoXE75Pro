package com.tplink.apps.data.iot.client.model.base;

import android.text.TextUtils;
import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.iotdetail.ThermostatDetail;
import java.io.Serializable;
import java.util.List;

public class IotThermostatBean extends IotClientBean implements Serializable, Cloneable {
    private ThermostatDetail thermostatDetail;

    public IotThermostatBean() {
    }

    public IotThermostatBean(i iVar) {
        if (iVar != null) {
            this.thermostatDetail = new ThermostatDetail(iVar);
        }
    }

    public IotThermostatBean clone() {
        IotThermostatBean iotThermostatBean = (IotThermostatBean) super.clone();
        ThermostatDetail thermostatDetail2 = this.thermostatDetail;
        if (thermostatDetail2 != null) {
            iotThermostatBean.setDetail(thermostatDetail2.clone());
        }
        return iotThermostatBean;
    }

    public float getAmb_temp() {
        if (this.thermostatDetail.getThermostatCommonFunctionDetail() == null || this.thermostatDetail.getThermostatCommonFunctionDetail().getAmb_temp() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getThermostatCommonFunctionDetail().getAmb_temp().floatValue();
    }

    public String getAway_home_mode() {
        return this.thermostatDetail.getAwayHomeFunctionDetail() != null ? this.thermostatDetail.getAwayHomeFunctionDetail().getAway_home_mode() : "home";
    }

    public Object getDetail() {
        return this.thermostatDetail;
    }

    public float getEco_temp_max() {
        if (this.thermostatDetail.getEcoFunctionDetail() == null || this.thermostatDetail.getEcoFunctionDetail().getEco_temp_max() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getEcoFunctionDetail().getEco_temp_max().floatValue();
    }

    public float getEco_temp_min() {
        if (this.thermostatDetail.getEcoFunctionDetail() == null || this.thermostatDetail.getEcoFunctionDetail().getEco_temp_min() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getEcoFunctionDetail().getEco_temp_min().floatValue();
    }

    public int getFan_remaining_time() {
        if (this.thermostatDetail.getFanTimerFunctionDetail() == null || this.thermostatDetail.getFanTimerFunctionDetail().getFan_remaining_time() == null) {
            return -1;
        }
        return this.thermostatDetail.getFanTimerFunctionDetail().getFan_remaining_time().intValue();
    }

    public int getFan_timer_duration() {
        if (this.thermostatDetail.getFanTimerFunctionDetail() == null || this.thermostatDetail.getFanTimerFunctionDetail().getFan_timer_duration() == null) {
            return -1;
        }
        return this.thermostatDetail.getFanTimerFunctionDetail().getFan_timer_duration().intValue();
    }

    public float getHumidity() {
        if (this.thermostatDetail.getHumidityFunctionDetail() == null || this.thermostatDetail.getHumidityFunctionDetail().getHumidity() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getHumidityFunctionDetail().getHumidity().floatValue();
    }

    public String getHvac_mode() {
        return !TextUtils.isEmpty(this.thermostatDetail.getHvac_mode()) ? this.thermostatDetail.getHvac_mode() : "off";
    }

    public List<String> getHvac_mode_list() {
        if (this.thermostatDetail.getHvacModeFunctionDetail() != null) {
            return this.thermostatDetail.getHvacModeFunctionDetail().getHvac_mode_list();
        }
        return null;
    }

    public String getHvac_state() {
        return this.thermostatDetail.getHvacModeFunctionDetail() != null ? this.thermostatDetail.getHvacModeFunctionDetail().getHvac_state() : "off";
    }

    public float getLocked_temp_max() {
        if (this.thermostatDetail.getTemperatureLockFunctionDetail() == null || this.thermostatDetail.getTemperatureLockFunctionDetail().getLocked_temp_max() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getTemperatureLockFunctionDetail().getLocked_temp_max().floatValue();
    }

    public float getLocked_temp_min() {
        if (this.thermostatDetail.getTemperatureLockFunctionDetail() == null || this.thermostatDetail.getTemperatureLockFunctionDetail().getLocked_temp_min() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getTemperatureLockFunctionDetail().getLocked_temp_min().floatValue();
    }

    public String getTemp_scale() {
        return this.thermostatDetail.getTempScaleFunctionDetail() != null ? this.thermostatDetail.getTempScaleFunctionDetail().getTemp_scale() : "F";
    }

    public float getTgt_temp() {
        if (this.thermostatDetail.getTempertureFunctionDetail() == null || this.thermostatDetail.getTempertureFunctionDetail().getTgt_temp() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getTempertureFunctionDetail().getTgt_temp().floatValue();
    }

    public float getTgt_temp_max() {
        if (this.thermostatDetail.getTempertureFunctionDetail() == null || this.thermostatDetail.getTempertureFunctionDetail().getTgt_temp_max() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getTempertureFunctionDetail().getTgt_temp_max().floatValue();
    }

    public float getTgt_temp_min() {
        if (this.thermostatDetail.getTempertureFunctionDetail() == null || this.thermostatDetail.getTempertureFunctionDetail().getTgt_temp_min() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getTempertureFunctionDetail().getTgt_temp_min().floatValue();
    }

    public ThermostatDetail getThermostatDetail() {
        return this.thermostatDetail;
    }

    public float getValid_temp_range_c_max() {
        if (this.thermostatDetail.getThermostatCommonFunctionDetail() == null || this.thermostatDetail.getThermostatCommonFunctionDetail().getValid_temp_range_c_max() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getThermostatCommonFunctionDetail().getValid_temp_range_c_max().floatValue();
    }

    public float getValid_temp_range_c_min() {
        if (this.thermostatDetail.getThermostatCommonFunctionDetail() == null || this.thermostatDetail.getThermostatCommonFunctionDetail().getValid_temp_range_c_min() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getThermostatCommonFunctionDetail().getValid_temp_range_c_min().floatValue();
    }

    public float getValid_temp_range_f_max() {
        if (this.thermostatDetail.getThermostatCommonFunctionDetail() == null || this.thermostatDetail.getThermostatCommonFunctionDetail().getValid_temp_range_f_max() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getThermostatCommonFunctionDetail().getValid_temp_range_f_max().floatValue();
    }

    public float getValid_temp_range_f_min() {
        if (this.thermostatDetail.getThermostatCommonFunctionDetail() == null || this.thermostatDetail.getThermostatCommonFunctionDetail().getValid_temp_range_f_min() == null) {
            return -1.0f;
        }
        return this.thermostatDetail.getThermostatCommonFunctionDetail().getValid_temp_range_f_min().floatValue();
    }

    public boolean isAwayHomeSupport() {
        return (getSubcategory().intValue() & 2) > 0;
    }

    public boolean isCoolSupport() {
        return (getSubcategory().intValue() & 64) > 0;
    }

    public boolean isEcoModeSupport() {
        return (getSubcategory().intValue() & 8) > 0;
    }

    public boolean isFanSupport() {
        return (getSubcategory().intValue() & 16) > 0;
    }

    public boolean isFan_timer_active() {
        if (this.thermostatDetail.getFanTimerFunctionDetail() == null || this.thermostatDetail.getFanTimerFunctionDetail().isFan_timer_active() == null) {
            return false;
        }
        return this.thermostatDetail.getFanTimerFunctionDetail().isFan_timer_active().booleanValue();
    }

    public boolean isHeatSupport() {
        return (getSubcategory().intValue() & 32) > 0;
    }

    public boolean isHumiditySupport() {
        return (getSubcategory().intValue() & 1) > 0;
    }

    public boolean isThermostatLockSupport() {
        return (getSubcategory().intValue() & 4) > 0;
    }

    public boolean is_energy_saving_state() {
        if (this.thermostatDetail.getThermostatCommonFunctionDetail() == null || this.thermostatDetail.getThermostatCommonFunctionDetail().is_energy_saving_state() == null) {
            return false;
        }
        return this.thermostatDetail.getThermostatCommonFunctionDetail().is_energy_saving_state().booleanValue();
    }

    public boolean is_locked() {
        if (this.thermostatDetail.getTemperatureLockFunctionDetail() == null || this.thermostatDetail.getTemperatureLockFunctionDetail().is_locked() == null) {
            return false;
        }
        return this.thermostatDetail.getTemperatureLockFunctionDetail().is_locked().booleanValue();
    }

    public void setAmb_temp(float f10) {
        if (this.thermostatDetail.getThermostatCommonFunctionDetail() != null) {
            this.thermostatDetail.getThermostatCommonFunctionDetail().setAmb_temp(f10);
        }
    }

    public void setAway_home_mode(String str) {
        if (!isAwayHomeSupport()) {
            throw new UnsupportedOperationException("This thermostat is not support away_home_mode setting operation!");
        } else if (this.thermostatDetail.getAwayHomeFunctionDetail() != null) {
            this.thermostatDetail.getAwayHomeFunctionDetail().setAway_home_mode(str);
        }
    }

    public void setDetail(Object obj) {
        this.thermostatDetail = (ThermostatDetail) obj;
    }

    public void setFan_timer_active(boolean z10) {
        if (!isFanSupport()) {
            throw new UnsupportedOperationException("This thermostat is not support fan setting operation!");
        } else if (this.thermostatDetail.getFanTimerFunctionDetail() != null) {
            this.thermostatDetail.getFanTimerFunctionDetail().setFan_timer_active(z10);
        }
    }

    public void setFan_timer_duration(int i10) {
        if (!isFanSupport()) {
            throw new UnsupportedOperationException("This thermostat is not support fan_timer_duration setting operation!");
        } else if (this.thermostatDetail.getFanTimerFunctionDetail() != null) {
            this.thermostatDetail.getFanTimerFunctionDetail().setFan_timer_duration(i10);
        }
    }

    public void setHvac_mode(String str) {
        if (this.thermostatDetail.getHvacModeFunctionDetail() != null) {
            this.thermostatDetail.getHvacModeFunctionDetail().setHvac_mode(str);
        }
    }

    public void setTemp_scale(String str) {
        if (this.thermostatDetail.getTempScaleFunctionDetail() != null) {
            this.thermostatDetail.getTempScaleFunctionDetail().setTemp_scale(str);
        }
    }

    public void setTgt_temp(float f10) {
        if (this.thermostatDetail.getTempertureFunctionDetail() != null) {
            this.thermostatDetail.getTempertureFunctionDetail().setTgt_temp(f10);
        }
    }

    public void setTgt_temp_max(float f10) {
        if (this.thermostatDetail.getTempertureFunctionDetail() != null) {
            this.thermostatDetail.getTempertureFunctionDetail().setTgt_temp_max(f10);
        }
    }

    public void setTgt_temp_min(float f10) {
        if (this.thermostatDetail.getTempertureFunctionDetail() != null) {
            this.thermostatDetail.getTempertureFunctionDetail().setTgt_temp_min(f10);
        }
    }

    public void setThermostatDetail(ThermostatDetail thermostatDetail2) {
        this.thermostatDetail = thermostatDetail2;
    }
}
