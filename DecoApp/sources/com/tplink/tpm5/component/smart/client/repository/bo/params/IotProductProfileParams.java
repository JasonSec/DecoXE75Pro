package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceAccountBean;

public class IotProductProfileParams {
    @SerializedName("cloud_account")
    private DeviceAccountBean cloudAccount;

    public IotProductProfileParams() {
    }

    public IotProductProfileParams(String str, String str2) {
        if (str != null && str2 != null) {
            this.cloudAccount = new DeviceAccountBean(str, str2);
        }
    }

    public DeviceAccountBean getCloudAccount() {
        return this.cloudAccount;
    }

    public void setCloudAccount(DeviceAccountBean deviceAccountBean) {
        this.cloudAccount = deviceAccountBean;
    }
}
