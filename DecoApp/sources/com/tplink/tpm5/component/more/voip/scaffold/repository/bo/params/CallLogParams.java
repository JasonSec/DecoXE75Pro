package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class CallLogParams {
    @SerializedName("start_index")
    private int startIndex;

    public CallLogParams() {
    }

    public CallLogParams(int i10) {
        this.startIndex = i10;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }
}
