package com.tplink.libtpnetwork.mesh.repository.bo.negotiation;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class ProviderExtraBean implements Serializable {
    @SerializedName("display_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String displayName;
    private String provider;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Provider {
        public static final String ISP_DELTA = "delta";
        public static final String ISP_LIBERTY = "liberty";
        public static final String ISP_NZVDF = "nzvdf";
        public static final String ISP_ONE_NZ = "One NZ";
        public static final String ISP_OTHER = "other";
        public static final String ISP_RISE = "rise";
        public static final String ISP_ZAIN = "zain";
        public static final String ISP_ZIGGO = "ziggo";
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getProvider() {
        return this.provider;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setProvider(String str) {
        this.provider = str;
    }
}
