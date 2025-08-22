package com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module;

import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;

public class ModuleBean {
    private String avatar;
    private int badge_number;
    private DetailBean detail;
    private EnumIotModuleType module;

    public String getAvatar() {
        return this.avatar;
    }

    public int getBadge_number() {
        return this.badge_number;
    }

    public DetailBean getDetail() {
        return this.detail;
    }

    public EnumIotModuleType getModule() {
        return this.module;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBadge_number(int i10) {
        this.badge_number = i10;
    }

    public void setDetail(DetailBean detailBean) {
        this.detail = detailBean;
    }

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }
}
