package com.tplink.tpm5.component.more.cpe.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class RadioFrequencyResult {
    @SerializedName("qcainfo_msg")
    private List<String> qcainfoList;
    @SerializedName("qeng_msg")
    private List<String> qengList;

    public List<String> getQcainfoList() {
        return this.qcainfoList;
    }

    public List<String> getQengList() {
        return this.qengList;
    }

    public void setQcainfoList(List<String> list) {
        this.qcainfoList = list;
    }

    public void setQengList(List<String> list) {
        this.qengList = list;
    }
}
