package com.tplink.tpm5.component.more.pair.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class PairParams {
    @SerializedName("is_pairing")
    private boolean isPairing;

    public PairParams() {
    }

    public PairParams(boolean z10) {
        this.isPairing = z10;
    }

    public boolean isPairing() {
        return this.isPairing;
    }

    public void setPairing(boolean z10) {
        this.isPairing = z10;
    }
}
