package com.tplink.libtpnetwork.mesh.repository.bo.device;

import java.io.Serializable;

public class DeviceComboBean implements Serializable {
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
