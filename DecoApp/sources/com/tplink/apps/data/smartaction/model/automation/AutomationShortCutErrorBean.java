package com.tplink.apps.data.smartaction.model.automation;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;

public class AutomationShortCutErrorBean implements Serializable, Cloneable {
    private EnumIotCategoryType category;
    private int error_code;
    private String iot_client_id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String iot_client_name;
    private String module;

    public AutomationShortCutErrorBean clone() {
        try {
            return (AutomationShortCutErrorBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public int getError_code() {
        return this.error_code;
    }

    public String getIot_client_id() {
        return this.iot_client_id;
    }

    public String getIot_client_name() {
        return this.iot_client_name;
    }

    public String getModule() {
        return this.module;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setError_code(int i10) {
        this.error_code = i10;
    }

    public void setIot_client_id(String str) {
        this.iot_client_id = str;
    }

    public void setIot_client_name(String str) {
        this.iot_client_name = str;
    }

    public void setModule(String str) {
        this.module = str;
    }
}
