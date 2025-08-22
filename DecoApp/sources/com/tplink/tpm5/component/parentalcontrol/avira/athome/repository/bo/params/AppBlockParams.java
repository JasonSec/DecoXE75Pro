package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class AppBlockParams {
    @SerializedName("start_index")
    private int startIndex;
    private String version;

    public AppBlockParams() {
    }

    public AppBlockParams(int i10, String str) {
        this.startIndex = i10;
        this.version = str;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public String getVersion() {
        return this.version;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
