package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class SpecifyNumberBean implements Serializable {
    private boolean enable;
    @SerializedName("number_list")
    private List<NumberBean> numberList;

    public SpecifyNumberBean() {
    }

    public SpecifyNumberBean(boolean z10) {
        this.enable = z10;
    }

    public List<NumberBean> getNumberList() {
        return this.numberList;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setNumberList(List<NumberBean> list) {
        this.numberList = list;
    }
}
