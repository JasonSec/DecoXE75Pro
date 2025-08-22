package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class HomeCareAppBlockParams {
    @SerializedName("start_index")
    private int startIndex;
    private int version;

    public HomeCareAppBlockParams() {
    }

    public HomeCareAppBlockParams(int i10, int i11) {
        this.version = i10;
        this.startIndex = i11;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getVersion() {
        return this.version;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
