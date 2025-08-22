package com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module;

import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus;
import java.util.ArrayList;
import java.util.List;

public class DetailBean {
    private HueBridgeInfoBean bridge_info;
    private List<CategoryBean> category_list = new ArrayList();
    private EnumIotNestAccountStatus nest_account_state;
    private int structure_badge_number;
    private boolean support_unencrypt_pwd_protocol = false;

    public HueBridgeInfoBean getBridge_info() {
        return this.bridge_info;
    }

    public List<CategoryBean> getCategory_list() {
        return this.category_list;
    }

    public EnumIotNestAccountStatus getNest_account_state() {
        return this.nest_account_state;
    }

    public int getStructure_badge_number() {
        return this.structure_badge_number;
    }

    public boolean isSupportUnEncryptPwdProtocol() {
        return this.support_unencrypt_pwd_protocol;
    }

    public void setBridge_info(HueBridgeInfoBean hueBridgeInfoBean) {
        this.bridge_info = hueBridgeInfoBean;
    }

    public void setCategory_list(List<CategoryBean> list) {
        this.category_list = list;
    }

    public void setNest_account_state(EnumIotNestAccountStatus enumIotNestAccountStatus) {
        this.nest_account_state = enumIotNestAccountStatus;
    }

    public void setStructure_badge_number(int i10) {
        this.structure_badge_number = i10;
    }
}
