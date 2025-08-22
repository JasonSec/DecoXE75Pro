package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class OwnerInsightContentV2 implements Serializable {
    @SerializedName("access_timestamp")
    private long accessTimestamp;
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("owner_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String ownerName;
    private String website;

    public long getAccessTimestamp() {
        return this.accessTimestamp;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setAccessTimestamp(long j10) {
        this.accessTimestamp = j10;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setOwnerName(String str) {
        this.ownerName = str;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
