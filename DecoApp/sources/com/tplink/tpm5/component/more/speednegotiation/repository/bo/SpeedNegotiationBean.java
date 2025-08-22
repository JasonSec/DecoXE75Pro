package com.tplink.tpm5.component.more.speednegotiation.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class SpeedNegotiationBean implements Serializable {
    @SerializedName("negotiation_speed")
    private int negotiationSpeed;
    @SerializedName("negotiation_speed_list")
    private List<Integer> negotiationSpeedList;

    public int getNegotiationSpeed() {
        return this.negotiationSpeed;
    }

    public List<Integer> getNegotiationSpeedList() {
        return this.negotiationSpeedList;
    }

    public void setNegotiationSpeed(int i10) {
        this.negotiationSpeed = i10;
    }

    public void setNegotiationSpeedList(List<Integer> list) {
        this.negotiationSpeedList = list;
    }
}
