package com.tplink.tpm5.component.network.client.bean;

import com.google.gson.annotations.SerializedName;

public class ClientFingTypeBean {
    @SerializedName("type_category")
    private String typeCategory;
    @SerializedName("type_id")
    private int typeId;
    @SerializedName("type_name")
    private String typeName;

    public String getTypeCategory() {
        return this.typeCategory;
    }

    public int getTypeId() {
        return this.typeId;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeCategory(String str) {
        this.typeCategory = str;
    }

    public void setTypeId(int i10) {
        this.typeId = i10;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }
}
