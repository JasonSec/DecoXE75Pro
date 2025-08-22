package com.tplink.apps.data.iot.client.model.base;

import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.EnumIotLightColorMode;
import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail;
import java.io.Serializable;

public class IotLightStripBean extends IotClientBean implements a, Serializable, Cloneable {
    private LightStripDetail lightStripDetail;

    public IotLightStripBean() {
    }

    public IotLightStripBean(i iVar) {
        if (iVar != null) {
            this.lightStripDetail = new LightStripDetail(iVar);
        }
    }

    public IotLightStripBean clone() {
        IotLightStripBean iotLightStripBean = (IotLightStripBean) super.clone();
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 != null) {
            iotLightStripBean.setDetail(lightStripDetail2.clone());
        }
        return iotLightStripBean;
    }

    public int getColor() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getColorFunction() == null || this.lightStripDetail.getColorFunction().getColor() == null) {
            return -1;
        }
        return this.lightStripDetail.getColorFunction().getColor().intValue();
    }

    public EnumIotLightColorMode getColorMode() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        return (lightStripDetail2 == null || lightStripDetail2.getColorModeFunction() == null) ? EnumIotLightColorMode.UNKONWN : EnumIotLightColorMode.fromString(this.lightStripDetail.getColorModeFunction().getColor_mode());
    }

    public int getColor_temp_max() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getColorTemperatureFunction() == null || this.lightStripDetail.getColorTemperatureFunction().getColor_temp_max() == null) {
            return -1;
        }
        return this.lightStripDetail.getColorTemperatureFunction().getColor_temp_max().intValue();
    }

    public int getColor_temp_min() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getColorTemperatureFunction() == null || this.lightStripDetail.getColorTemperatureFunction().getColor_temp_min() == null) {
            return -1;
        }
        return this.lightStripDetail.getColorTemperatureFunction().getColor_temp_min().intValue();
    }

    public int getColor_temperature() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getColorTemperatureFunction() == null || this.lightStripDetail.getColorTemperatureFunction().getColor_temperature() == null) {
            return -1;
        }
        return this.lightStripDetail.getColorTemperatureFunction().getColor_temperature().intValue();
    }

    public boolean getDegreeLinearChange() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getDegreeLinearChangeFunction() == null || this.lightStripDetail.getDegreeLinearChangeFunction().getDimingLinearChange() == null) {
            return false;
        }
        return this.lightStripDetail.getDegreeLinearChangeFunction().getDimingLinearChange().booleanValue();
    }

    public Object getDetail() {
        return this.lightStripDetail;
    }

    public int getDiming_degree() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getDimingDegreeFunction() == null || this.lightStripDetail.getDimingDegreeFunction().getDiming_degree() == null) {
            return -1;
        }
        return this.lightStripDetail.getDimingDegreeFunction().getDiming_degree().intValue();
    }

    public double getEnergy_usage_past30() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getEnergyUsageFunction() == null || this.lightStripDetail.getEnergyUsageFunction().getEnergy_usage_past30() == null) {
            return -1.0d;
        }
        return this.lightStripDetail.getEnergyUsageFunction().getEnergy_usage_past30().doubleValue();
    }

    public double getEnergy_usage_past7() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getEnergyUsageFunction() == null || this.lightStripDetail.getEnergyUsageFunction().getEnergy_usage_past7() == null) {
            return -1.0d;
        }
        return this.lightStripDetail.getEnergyUsageFunction().getEnergy_usage_past7().doubleValue();
    }

    public double getEnergy_usage_today() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getEnergyUsageFunction() == null || this.lightStripDetail.getEnergyUsageFunction().getEnergy_usage_today() == null) {
            return -1.0d;
        }
        return this.lightStripDetail.getEnergyUsageFunction().getEnergy_usage_today().doubleValue();
    }

    public LightDetail getLightStripDetail() {
        return this.lightStripDetail;
    }

    public int getLightStripLength() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getLightStripLengthFunction() == null) {
            return 0;
        }
        return this.lightStripDetail.getLightStripLengthFunction().getLightStripLength();
    }

    public LightingEffectBean getLightingEffect() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getLightingEffectFunction() == null || this.lightStripDetail.getLightingEffectFunction().getLightStripEffect() == null) {
            return null;
        }
        return this.lightStripDetail.getLightingEffectFunction().getLightStripEffect();
    }

    public double getTime_usage_past30() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getTimeUsageFunction() == null || this.lightStripDetail.getTimeUsageFunction().getTime_usage_past30() == null) {
            return -1.0d;
        }
        return this.lightStripDetail.getTimeUsageFunction().getTime_usage_past30().doubleValue();
    }

    public double getTime_usage_past7() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getTimeUsageFunction() == null || this.lightStripDetail.getTimeUsageFunction().getTime_usage_past7() == null) {
            return -1.0d;
        }
        return this.lightStripDetail.getTimeUsageFunction().getTime_usage_past7().doubleValue();
    }

    public double getTime_usage_today() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getTimeUsageFunction() == null || this.lightStripDetail.getTimeUsageFunction().getTime_usage_today() == null) {
            return -1.0d;
        }
        return this.lightStripDetail.getTimeUsageFunction().getTime_usage_today().doubleValue();
    }

    public boolean isBrightnessControlSupport() {
        return (getSubcategory().intValue() & 2) > 0;
    }

    public boolean isChangeColorSupport() {
        return (getSubcategory().intValue() & 4) > 0;
    }

    public boolean isColorTemperatureControlSupport() {
        return (getSubcategory().intValue() & 8) > 0;
    }

    public boolean isDegreeLinearChangeSupport() {
        return (getSubcategory().intValue() & 256) > 0;
    }

    public boolean isEnergyUsageSupport() {
        return (getSubcategory().intValue() & 32) > 0;
    }

    public boolean isIdentifySupport() {
        return (getSubcategory().intValue() & 64) > 0;
    }

    public boolean isLightStripLengthSupport() {
        return (getSubcategory().intValue() & 128) > 0;
    }

    public boolean isOnAndOffSupport() {
        return (getSubcategory().intValue() & 1) > 0;
    }

    public boolean isTempRangeValid() {
        int color_temp_max = getColor_temp_max();
        int color_temp_min = getColor_temp_min();
        return color_temp_min > 0 && color_temp_max > color_temp_min;
    }

    public boolean isTimeUsageSupport() {
        return (getSubcategory().intValue() & 16) > 0;
    }

    public boolean is_on() {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 == null || lightStripDetail2.getOnOffFunction() == null || this.lightStripDetail.getOnOffFunction().is_on() == null) {
            return false;
        }
        return this.lightStripDetail.getOnOffFunction().is_on().booleanValue();
    }

    public void setColor(int i10) {
        if (isChangeColorSupport()) {
            LightStripDetail lightStripDetail2 = this.lightStripDetail;
            if (lightStripDetail2 != null && lightStripDetail2.getColorFunction() != null) {
                this.lightStripDetail.getColorFunction().setColor(Integer.valueOf(i10));
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("This light device is not support changing light color operation!");
    }

    public void setColorMode(EnumIotLightColorMode enumIotLightColorMode) {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 != null && lightStripDetail2.getColorModeFunction() != null) {
            this.lightStripDetail.getColorModeFunction().setColor_mode(enumIotLightColorMode.toString());
        }
    }

    public void setColor_temperature(int i10) {
        if (isColorTemperatureControlSupport()) {
            LightStripDetail lightStripDetail2 = this.lightStripDetail;
            if (lightStripDetail2 != null && lightStripDetail2.getColorTemperatureFunction() != null) {
                this.lightStripDetail.getColorTemperatureFunction().setColor_temperature(Integer.valueOf(i10));
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("This light device is not support changing color temerature operation!");
    }

    public void setDegreeLinearChange(boolean z10) {
        if (isDegreeLinearChangeSupport()) {
            LightStripDetail lightStripDetail2 = this.lightStripDetail;
            if (lightStripDetail2 != null && lightStripDetail2.getDegreeLinearChangeFunction() != null) {
                this.lightStripDetail.getDegreeLinearChangeFunction().setDimingLinearChange(Boolean.valueOf(z10));
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("This light strip device is not support changing degree linear change operation!");
    }

    public void setDetail(Object obj) {
        this.lightStripDetail = (LightStripDetail) obj;
    }

    public void setDiming_degree(int i10) {
        if (isBrightnessControlSupport()) {
            LightStripDetail lightStripDetail2 = this.lightStripDetail;
            if (lightStripDetail2 != null && lightStripDetail2.getDimingDegreeFunction() != null) {
                this.lightStripDetail.getDimingDegreeFunction().setDiming_degree(Integer.valueOf(i10));
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("This light device is not support setting brightness operation!");
    }

    public void setIs_on(boolean z10) {
        if (isOnAndOffSupport()) {
            LightStripDetail lightStripDetail2 = this.lightStripDetail;
            if (lightStripDetail2 != null && lightStripDetail2.getOnOffFunction() != null) {
                this.lightStripDetail.getOnOffFunction().setIs_on(Boolean.valueOf(z10));
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("This light device is not support on/off operation!");
    }

    public void setLightStripDetail(LightStripDetail lightStripDetail2) {
        this.lightStripDetail = lightStripDetail2;
    }

    public void setLightStripLength(int i10) {
        if (isLightStripLengthSupport()) {
            LightStripDetail lightStripDetail2 = this.lightStripDetail;
            if (lightStripDetail2 != null && lightStripDetail2.getLightStripLengthFunction() != null) {
                this.lightStripDetail.getLightStripLengthFunction().setLightStripLength(i10);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("This light strip device is not support changing light strip length operation!");
    }

    public void setLightingEffect(LightingEffectBean lightingEffectBean) {
        LightStripDetail lightStripDetail2 = this.lightStripDetail;
        if (lightStripDetail2 != null && lightStripDetail2.getLightingEffectFunction() != null) {
            this.lightStripDetail.getLightingEffectFunction().setLightStripEffect(lightingEffectBean);
        }
    }
}
