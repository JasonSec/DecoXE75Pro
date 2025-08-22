package com.tplink.apps.feature.smart.onboarding.bean;

import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import java.io.Serializable;

public class IotBrandProfileBean implements Serializable {
    private int badgeNumber;
    private EnumIotModuleType moduleType;

    public IotBrandProfileBean() {
        this.badgeNumber = 0;
    }

    public IotBrandProfileBean(EnumIotModuleType enumIotModuleType, int i10) {
        this.moduleType = enumIotModuleType;
        this.badgeNumber = i10;
    }

    public int getBadgeNumber() {
        return this.badgeNumber;
    }

    public EnumIotModuleType getModuleType() {
        return this.moduleType;
    }

    public void setBadgeNumber(int i10) {
        this.badgeNumber = i10;
    }

    public void setModuleType(EnumIotModuleType enumIotModuleType) {
        this.moduleType = enumIotModuleType;
    }
}
