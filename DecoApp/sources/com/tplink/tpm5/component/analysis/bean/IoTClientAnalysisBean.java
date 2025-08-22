package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;
import com.tplink.tpm5.component.smart.repository.x;

public class IoTClientAnalysisBean {
    private EnumIotCategoryType category;
    private EnumIotModuleType module;
    private boolean online;
    @SerializedName("speed_limit_enable")
    private Boolean speedLimitEnable;

    public IoTClientAnalysisBean(IotClientBean iotClientBean) {
        this.category = x.g(iotClientBean.getCategory());
        this.module = x.h(iotClientBean.getModule());
        this.online = iotClientBean.isOnline();
        if (iotClientBean.getSpeedLimit() != null) {
            this.speedLimitEnable = Boolean.valueOf(iotClientBean.getSpeedLimit().isEnable());
        }
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public Boolean getSpeedLimitEnable() {
        return this.speedLimitEnable;
    }

    public boolean isOnline() {
        return this.online;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }

    public void setOnline(boolean z10) {
        this.online = z10;
    }

    public void setSpeedLimitEnable(Boolean bool) {
        this.speedLimitEnable = bool;
    }
}
