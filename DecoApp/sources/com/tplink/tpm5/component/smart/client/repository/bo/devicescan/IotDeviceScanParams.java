package com.tplink.tpm5.component.smart.client.repository.bo.devicescan;

import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;

public class IotDeviceScanParams {
    private EnumIotCategoryType category;
    private IotDeviceExtraParams detail;
    private EnumIotModuleType module;
    private Integer subcategory;

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public IotDeviceExtraParams getDetail() {
        return this.detail;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public Integer getSubcategory() {
        return this.subcategory;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setDetail(IotDeviceExtraParams iotDeviceExtraParams) {
        this.detail = iotDeviceExtraParams;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }

    public void setSubcategory(Integer num) {
        this.subcategory = num;
    }
}
