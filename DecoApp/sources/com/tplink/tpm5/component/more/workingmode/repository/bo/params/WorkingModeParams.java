package com.tplink.tpm5.component.more.workingmode.repository.bo.params;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;

public class WorkingModeParams {
    private EnumOperationMode mode;

    public WorkingModeParams() {
    }

    public WorkingModeParams(EnumOperationMode enumOperationMode) {
        this.mode = enumOperationMode;
    }

    public EnumOperationMode getMode() {
        return this.mode;
    }

    public void setMode(EnumOperationMode enumOperationMode) {
        this.mode = enumOperationMode;
    }
}
