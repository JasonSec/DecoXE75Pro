package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class IgnoreRequestParams {
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("type")
    private String requestType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestType {
        public static final String ONLINE_TIME = "online_time";
        public static final String WEBSITE = "website";
    }

    public IgnoreRequestParams() {
    }

    public IgnoreRequestParams(String str, String str2) {
        this.ownerId = str;
        this.requestType = str2;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getRequestType() {
        return this.requestType;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setRequestType(String str) {
        this.requestType = str;
    }
}
