package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.typeadapter.OwnerAddTypeAdapter;
import java.util.ArrayList;
import java.util.List;

public class OwnerAddNewResult {
    @SerializedName("owner_id_list")
    @JsonAdapter(OwnerAddTypeAdapter.class)
    private List<String> ownerIdList = new ArrayList();

    public List<String> getOwnerIdList() {
        return this.ownerIdList;
    }

    public void setOwnerIdList(List<String> list) {
        this.ownerIdList = list;
    }
}
