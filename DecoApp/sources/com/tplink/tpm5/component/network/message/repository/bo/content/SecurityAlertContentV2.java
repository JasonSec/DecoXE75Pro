package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class SecurityAlertContentV2 implements Serializable {
    @SerializedName("type")
    private EnumIotAlertType alertType;
    @JsonAdapter(Base64TypeAdapter.class)
    private String client;
    @SerializedName("event_id")
    private String eventId;

    public EnumIotAlertType getAlertType() {
        return this.alertType;
    }

    public String getClient() {
        return this.client;
    }

    public String getEventId() {
        return this.eventId;
    }

    public void setAlertType(EnumIotAlertType enumIotAlertType) {
        this.alertType = enumIotAlertType;
    }

    public void setClient(String str) {
        this.client = str;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }
}
