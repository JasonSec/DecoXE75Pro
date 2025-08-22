package com.tplink.tpm5.component.smart.client.repository.bo;

import com.google.gson.annotations.SerializedName;

public class ZigBeeCoordinatorBean {
    @SerializedName("coordinator_id")
    private String coordinatorId;

    public String getCoordinatorId() {
        return this.coordinatorId;
    }

    public void setCoordinatorId(String str) {
        this.coordinatorId = str;
    }
}
