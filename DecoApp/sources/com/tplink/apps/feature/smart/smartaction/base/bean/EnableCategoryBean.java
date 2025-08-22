package com.tplink.apps.feature.smart.smartaction.base.bean;

import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import java.io.Serializable;

public class EnableCategoryBean implements Serializable {
    private EnumIotCategoryType category;
    private boolean isEnable;

    public EnableCategoryBean(EnumIotCategoryType enumIotCategoryType) {
        this.isEnable = true;
        this.category = enumIotCategoryType;
    }

    public EnableCategoryBean(EnumIotCategoryType enumIotCategoryType, boolean z10) {
        this.category = enumIotCategoryType;
        this.isEnable = z10;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setEnable(boolean z10) {
        this.isEnable = z10;
    }
}
