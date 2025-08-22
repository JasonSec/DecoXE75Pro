package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;

public class IncomingBean {
    private SpecifyNumberBean anonymous;
    @SerializedName("specify_number")
    private SpecifyNumberBean specifyNumber;

    public IncomingBean() {
    }

    public IncomingBean(boolean z10, boolean z11) {
        this.specifyNumber = new SpecifyNumberBean(z10);
        this.anonymous = new SpecifyNumberBean(z11);
    }

    public SpecifyNumberBean getAnonymous() {
        return this.anonymous;
    }

    public SpecifyNumberBean getSpecifyNumber() {
        return this.specifyNumber;
    }

    public void setAnonymous(SpecifyNumberBean specifyNumberBean) {
        this.anonymous = specifyNumberBean;
    }

    public void setSpecifyNumber(SpecifyNumberBean specifyNumberBean) {
        this.specifyNumber = specifyNumberBean;
    }
}
