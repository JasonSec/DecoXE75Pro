package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;

public class OutgoingBean {
    @SerializedName("international")
    private SpecifyNumberBean international;
    @SerializedName("long_distance")
    private SpecifyNumberBean longDistance;
    @SerializedName("mobile_phone")
    private SpecifyNumberBean mobilePhone;
    @SerializedName("specify_number")
    private SpecifyNumberBean specifyNumber;
    @SerializedName("specify_prefix")
    private SpecifyNumberBean specifyPrefix;
    private SpecifyNumberBean telephone;

    public OutgoingBean() {
    }

    public OutgoingBean(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.international = new SpecifyNumberBean(z10);
        this.longDistance = new SpecifyNumberBean(z11);
        this.telephone = new SpecifyNumberBean(z12);
        this.mobilePhone = new SpecifyNumberBean(z13);
        this.specifyNumber = new SpecifyNumberBean(z14);
        this.specifyPrefix = new SpecifyNumberBean(z15);
    }

    public SpecifyNumberBean getInternational() {
        return this.international;
    }

    public SpecifyNumberBean getLongDistance() {
        return this.longDistance;
    }

    public SpecifyNumberBean getMobilePhone() {
        return this.mobilePhone;
    }

    public SpecifyNumberBean getSpecifyNumber() {
        return this.specifyNumber;
    }

    public SpecifyNumberBean getSpecifyPrefix() {
        return this.specifyPrefix;
    }

    public SpecifyNumberBean getTelephone() {
        return this.telephone;
    }

    public void setInternational(SpecifyNumberBean specifyNumberBean) {
        this.international = specifyNumberBean;
    }

    public void setLongDistance(SpecifyNumberBean specifyNumberBean) {
        this.longDistance = specifyNumberBean;
    }

    public void setMobilePhone(SpecifyNumberBean specifyNumberBean) {
        this.mobilePhone = specifyNumberBean;
    }

    public void setSpecifyNumber(SpecifyNumberBean specifyNumberBean) {
        this.specifyNumber = specifyNumberBean;
    }

    public void setSpecifyPrefix(SpecifyNumberBean specifyNumberBean) {
        this.specifyPrefix = specifyNumberBean;
    }

    public void setTelephone(SpecifyNumberBean specifyNumberBean) {
        this.telephone = specifyNumberBean;
    }
}
