package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class OwnerModifyNameParams {
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("owner_id")
    private String ownerId;

    public OwnerModifyNameParams() {
    }

    public OwnerModifyNameParams(String str, String str2) {
        this.ownerId = str;
        this.name = str2;
    }

    public String getName() {
        return this.name;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
