package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DectRemoveParams {
    @SerializedName("dect_list")
    private List<String> dectList;

    public DectRemoveParams() {
    }

    public DectRemoveParams(List<String> list) {
        this.dectList = list;
    }

    public List<String> getDectList() {
        return this.dectList;
    }

    public void setDectList(List<String> list) {
        this.dectList = list;
    }
}
