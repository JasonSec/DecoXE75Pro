package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class QsIspBean implements Serializable {
    private static final long serialVersionUID = 6430002046269366703L;
    @SerializedName("atm_encap")
    private String atmEncap;
    private String country;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private String type;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ISPType {
        public static final String CUSTOM = "custom";
        public static final String ISP = "isp";
    }

    public String getAtmEncap() {
        return this.atmEncap;
    }

    public String getCountry() {
        return this.country;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public void setAtmEncap(String str) {
        this.atmEncap = str;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
