package com.tplink.cloud.bean.account.result;

public class AccountStatusResult {
    private int deletePending;
    private int status;

    public int getDeletePending() {
        return this.deletePending;
    }

    public int getStatus() {
        return this.status;
    }

    public void setDeletePending(int i10) {
        this.deletePending = i10;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }
}
