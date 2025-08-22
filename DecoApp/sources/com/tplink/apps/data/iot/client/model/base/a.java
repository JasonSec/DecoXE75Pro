package com.tplink.apps.data.iot.client.model.base;

import com.tplink.apps.data.iot.client.model.EnumIotLightColorMode;

public interface a {
    int getColor();

    EnumIotLightColorMode getColorMode();

    int getColor_temp_max();

    int getColor_temp_min();

    int getColor_temperature();

    int getDiming_degree();

    double getEnergy_usage_past30();

    double getEnergy_usage_past7();

    double getEnergy_usage_today();

    double getTime_usage_past30();

    double getTime_usage_past7();

    double getTime_usage_today();

    boolean isBrightnessControlSupport();

    boolean isChangeColorSupport();

    boolean isColorTemperatureControlSupport();

    boolean isEnergyUsageSupport();

    boolean isIdentifySupport();

    boolean isOnAndOffSupport();

    boolean isTimeUsageSupport();

    boolean is_on();

    void setColor(int i10);

    void setColorMode(EnumIotLightColorMode enumIotLightColorMode);

    void setColor_temperature(int i10);

    void setDiming_degree(int i10);

    void setIs_on(boolean z10);
}
