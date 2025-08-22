package com.tplink.cloud.bean.account.result;

public class AccountClientResult {
    private String clientIdInternal;
    private long createdAt;
    private String scope;

    public String getClientIdInternal() {
        return this.clientIdInternal;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public String getScope() {
        return this.scope;
    }

    public void setClientIdInternal(String str) {
        this.clientIdInternal = str;
    }

    public void setCreatedAt(long j10) {
        this.createdAt = j10;
    }

    public void setScope(String str) {
        this.scope = str;
    }
}
