package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.io.Serializable;

public class InternetComboBean implements Serializable {
    private int index;
    private boolean occupied;

    public int getIndex() {
        return this.index;
    }

    public boolean isOccupied() {
        return this.occupied;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setOccupied(boolean z10) {
        this.occupied = z10;
    }
}
