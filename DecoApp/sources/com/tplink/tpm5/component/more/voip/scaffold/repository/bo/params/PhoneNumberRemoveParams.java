package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PhoneNumberRemoveParams {
    @SerializedName("number_list")
    private List<String> numberList;

    public PhoneNumberRemoveParams() {
    }

    public PhoneNumberRemoveParams(List<String> list) {
        this.numberList = list;
    }

    public List<String> getNumberList() {
        return this.numberList;
    }

    public void setNumberList(List<String> list) {
        this.numberList = list;
    }
}
