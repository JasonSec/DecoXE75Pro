package com.tplink.tpm5.component.more.wan.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class InternetProfileInfoBean implements Serializable {
    private static final long serialVersionUID = -6541387059133980063L;
    @SerializedName("isp_type")
    private String ispType;
    @SerializedName("profile_id")
    private String profileId;
    @SerializedName("profile_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String profileName;

    public InternetProfileInfoBean() {
    }

    public InternetProfileInfoBean(String str) {
        this.profileId = str;
    }

    public InternetProfileInfoBean(String str, String str2, String str3) {
        this.profileId = str;
        this.profileName = str2;
        this.ispType = str3;
    }

    public String getIspType() {
        return this.ispType;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public String getProfileName() {
        return this.profileName;
    }

    public void setIspType(String str) {
        this.ispType = str;
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }

    public void setProfileName(String str) {
        this.profileName = str;
    }
}
