package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;
import java.io.Serializable;

public class IotClientAlertContentV2 implements Serializable {
    @SerializedName("alert_type")
    private EnumIotAlertType alertType;
    private EnumIotCategoryType category;
    @SerializedName("iot_client_id")
    private String iotClientId;
    private EnumIotModuleType module;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;

    public EnumIotAlertType getAlertType() {
        return this.alertType;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public String getIotClientId() {
        return this.iotClientId;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public String getName() {
        return this.name;
    }

    public void setAlertType(EnumIotAlertType enumIotAlertType) {
        this.alertType = enumIotAlertType;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setIotClientId(String str) {
        this.iotClientId = str;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }

    public void setName(String str) {
        this.name = str;
    }
}
