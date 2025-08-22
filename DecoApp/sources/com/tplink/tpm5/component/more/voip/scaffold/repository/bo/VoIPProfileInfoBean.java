package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class VoIPProfileInfoBean implements Serializable {
    private static final long serialVersionUID = -5590813147768298847L;
    @SerializedName("isp_type")
    private String ispType;
    @SerializedName("profile_id")
    private String profileId;
    @SerializedName("profile_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String profileName;
    @SerializedName("profile_type")
    private String profileType;

    public VoIPProfileInfoBean() {
    }

    public VoIPProfileInfoBean(String str, String str2, String str3, String str4) {
        this.profileId = str;
        this.profileName = str2;
        this.profileType = str3;
        this.ispType = str4;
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

    public String getProfileType() {
        return this.profileType;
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

    public void setProfileType(String str) {
        this.profileType = str;
    }
}
