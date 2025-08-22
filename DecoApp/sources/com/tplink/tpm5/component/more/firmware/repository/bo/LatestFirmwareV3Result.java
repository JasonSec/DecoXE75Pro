package com.tplink.tpm5.component.more.firmware.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class LatestFirmwareV3Result implements Serializable {
    @SerializedName("fw_list")
    private List<LatestFirmwareBean> fwList = new ArrayList();
    @SerializedName("upgrade_fail_operation_mode")
    private EnumOperationMode upgradeFailOperationMode;

    public List<LatestFirmwareBean> getFwList() {
        return this.fwList;
    }

    public EnumOperationMode getUpgradeFailOperationMode() {
        return this.upgradeFailOperationMode;
    }

    public void setFwList(List<LatestFirmwareBean> list) {
        this.fwList = list;
    }

    public void setUpgradeFailOperationMode(EnumOperationMode enumOperationMode) {
        this.upgradeFailOperationMode = enumOperationMode;
    }
}
