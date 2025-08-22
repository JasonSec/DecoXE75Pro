package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class OwnerDefaultWebsiteParams {
    @SerializedName("start_index")
    private int startIndex;
    private int version;
    @SerializedName("version_list")
    private List<Integer> versionList;

    public OwnerDefaultWebsiteParams() {
    }

    public OwnerDefaultWebsiteParams(int i10, int i11, List<Integer> list) {
        this.version = i10;
        this.startIndex = i11;
        this.versionList = list;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getVersion() {
        return this.version;
    }

    public List<Integer> getVersionList() {
        return this.versionList;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }

    public void setVersionList(List<Integer> list) {
        this.versionList = list;
    }
}
