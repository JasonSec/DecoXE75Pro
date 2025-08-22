package com.tplink.libtpnetwork.mesh.repository.bo;

import com.tplink.libtpnetwork.mesh.repository.bo.device.EthPortStatus;

public enum EnumWorkingStatus {
    WELL(0, EthPortStatus.WELL),
    DISCONNECTED_MASTER(1, "disconnected_master"),
    NON_QUALIFIED_MASTER(2, "non_qualified_master");
    
    private final String name;
    private final int value;

    private EnumWorkingStatus(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    public String toString() {
        return getName();
    }
}
