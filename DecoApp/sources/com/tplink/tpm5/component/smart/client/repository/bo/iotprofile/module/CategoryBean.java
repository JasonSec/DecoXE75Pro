package com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module;

import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;

public class CategoryBean {
    private int badge_number;
    private EnumIotCategoryType category;
    private int subcategory;

    public int getBadge_number() {
        return this.badge_number;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public int getSubcategory() {
        return this.subcategory;
    }

    public void setBadge_number(int i10) {
        this.badge_number = i10;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setSubcategory(int i10) {
        this.subcategory = i10;
    }
}
