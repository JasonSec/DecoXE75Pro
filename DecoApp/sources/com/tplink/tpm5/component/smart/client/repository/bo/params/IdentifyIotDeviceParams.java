package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.i;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;

public class IdentifyIotDeviceParams {
    private EnumIotCategoryType category;
    private i detail;
    private String iot_client_id;
    private EnumIotModuleType module;

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public i getDetail() {
        return this.detail;
    }

    public String getIot_client_id() {
        return this.iot_client_id;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setDetail(i iVar) {
        this.detail = iVar;
    }

    public void setIot_client_id(String str) {
        this.iot_client_id = str;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }
}
