package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;

public class QsModeParams {
    @SerializedName("operation_mode")
    private EnumOperationMode operationMode;

    public QsModeParams() {
    }

    public QsModeParams(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }

    public EnumOperationMode getOperationMode() {
        return this.operationMode;
    }

    public void setOperationMode(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }
}
