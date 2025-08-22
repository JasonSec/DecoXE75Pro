package com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.category;

import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;

public class CategoryBean {
    private String avatar;
    private int badge_number;
    private EnumIotCategoryType category;
    private DetailBean detail;

    public String getAvatar() {
        return this.avatar;
    }

    public int getBadge_number() {
        return this.badge_number;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public DetailBean getDetail() {
        return this.detail;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBadge_number(int i10) {
        this.badge_number = i10;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setDetail(DetailBean detailBean) {
        this.detail = detailBean;
    }
}
