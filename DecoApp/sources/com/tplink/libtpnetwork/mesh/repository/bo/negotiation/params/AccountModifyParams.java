package com.tplink.libtpnetwork.mesh.repository.bo.negotiation.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountModifyBean;

public class AccountModifyParams {
    @SerializedName("cloud_account")
    private AccountModifyBean cloudAccount;

    public AccountModifyParams() {
    }

    public AccountModifyParams(String str, String str2) {
        this.cloudAccount = new AccountModifyBean(str, str2);
    }

    public AccountModifyBean getCloudAccount() {
        return this.cloudAccount;
    }

    public void setCloudAccount(AccountModifyBean accountModifyBean) {
        this.cloudAccount = accountModifyBean;
    }
}
