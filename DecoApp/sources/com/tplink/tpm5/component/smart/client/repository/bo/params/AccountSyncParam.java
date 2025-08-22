package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.client.repository.bo.CloudAccountBean;

public class AccountSyncParam {
    @SerializedName("cloud_account")
    private CloudAccountBean cloudAccountBean;

    public AccountSyncParam(CloudAccountBean cloudAccountBean2) {
        this.cloudAccountBean = cloudAccountBean2;
    }

    public CloudAccountBean getCloudAccountBean() {
        return this.cloudAccountBean;
    }

    public void setCloudAccountBean(CloudAccountBean cloudAccountBean2) {
        this.cloudAccountBean = cloudAccountBean2;
    }
}
