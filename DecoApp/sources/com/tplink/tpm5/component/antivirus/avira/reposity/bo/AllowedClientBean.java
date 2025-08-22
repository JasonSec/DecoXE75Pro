package com.tplink.tpm5.component.antivirus.avira.reposity.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import java.io.Serializable;

public class AllowedClientBean implements Serializable {
    private EnumIotCategoryType category;
    @SerializedName("client_type")
    private String clientType;
    private String mac;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private Integer subcategory;

    public AllowedClientBean() {
    }

    public AllowedClientBean(String str) {
        this.mac = str;
    }

    public AllowedClientBean(String str, String str2, EnumIotCategoryType enumIotCategoryType, Integer num) {
        this.mac = str;
        this.name = str2;
        this.category = enumIotCategoryType;
        this.subcategory = num;
    }

    public AllowedClientBean(String str, String str2, String str3) {
        this.mac = str;
        this.name = str2;
        this.clientType = str3;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getMac() {
        return this.mac;
    }

    public String getName() {
        return this.name;
    }

    public Integer getSubcategory() {
        return this.subcategory;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSubcategory(Integer num) {
        this.subcategory = num;
    }
}
