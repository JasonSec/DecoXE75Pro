package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;

public class NumberIdBean {
    private String number;
    @SerializedName("number_id")
    private String numberID;

    public String getNumber() {
        return this.number;
    }

    public String getNumberID() {
        return this.numberID;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public void setNumberID(String str) {
        this.numberID = str;
    }
}
