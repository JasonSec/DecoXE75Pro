package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class ContactBean implements Serializable {
    @SerializedName("contact_id")
    private String contactId;
    @SerializedName("first_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String firstName;
    @SerializedName("last_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String lastName;
    @SerializedName("mobile_number")
    private String mobileNumber;
    @SerializedName("private_number")
    private String privateNumber;
    @SerializedName("public_number")
    private String publicNumber;
    @SerializedName("speed_dial_number")
    private String speedDialNumber;
    @SerializedName("speed_dial_type")
    private String speedDialType;

    public String getContactId() {
        return this.contactId;
    }

    public String getContactName() {
        if (this.firstName == null) {
            return this.lastName;
        }
        return this.firstName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.lastName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getMobileNumber() {
        return this.mobileNumber;
    }

    public String getPrivateNumber() {
        return this.privateNumber;
    }

    public String getPublicNumber() {
        return this.publicNumber;
    }

    public String getSpeedDialNumber() {
        return this.speedDialNumber;
    }

    public String getSpeedDialType() {
        return this.speedDialType;
    }

    public void setContactId(String str) {
        this.contactId = str;
    }

    public void setFirstName(String str) {
        this.firstName = str;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setMobileNumber(String str) {
        this.mobileNumber = str;
    }

    public void setPrivateNumber(String str) {
        this.privateNumber = str;
    }

    public void setPublicNumber(String str) {
        this.publicNumber = str;
    }

    public void setSpeedDialNumber(String str) {
        this.speedDialNumber = str;
    }

    public void setSpeedDialType(String str) {
        this.speedDialType = str;
    }
}
