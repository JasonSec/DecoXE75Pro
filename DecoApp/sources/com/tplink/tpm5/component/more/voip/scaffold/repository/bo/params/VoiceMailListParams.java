package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class VoiceMailListParams {
    @SerializedName("start_index")
    private int startIndex;

    public VoiceMailListParams() {
    }

    public VoiceMailListParams(int i10) {
        this.startIndex = i10;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }
}
