package com.tplink.apps.data.iot.client.model.space;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import java.io.Serializable;

public class IotInfoBean implements Serializable, Cloneable {
    @SerializedName("category")
    private EnumIotCategoryType category;
    @SerializedName("iot_client_id")
    private String iotDeviceId;
    @SerializedName("module")
    private EnumIotModuleType module;
    @SerializedName("space_id")
    @Expose(deserialize = false)
    private String spaceId;

    public IotInfoBean clone() {
        try {
            return (IotInfoBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public String getIotDeviceId() {
        return this.iotDeviceId;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setIotDeviceId(String str) {
        this.iotDeviceId = str;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }
}
