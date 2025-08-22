package com.tplink.tpm5.component.network.message.repository.bo.content;

import java.io.Serializable;

public class ClientAccessContent implements Serializable {
    private String clientType;
    private boolean isApproveLoading;
    private boolean isApproved;
    private boolean isProcessed;
    private boolean isRejectLoading;
    private String mac;

    public ClientAccessContent() {
    }

    public ClientAccessContent(String str, String str2, boolean z10, boolean z11) {
        this.mac = str;
        this.clientType = str2;
        this.isProcessed = z10;
        this.isApproved = z11;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getMac() {
        return this.mac;
    }

    public boolean isApproveLoading() {
        return this.isApproveLoading;
    }

    public boolean isApproved() {
        return this.isApproved;
    }

    public boolean isProcessed() {
        return this.isProcessed;
    }

    public boolean isRejectLoading() {
        return this.isRejectLoading;
    }

    public void setApproveLoading(boolean z10) {
        this.isApproveLoading = z10;
    }

    public void setApproved(boolean z10) {
        this.isApproved = z10;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setProcessed(boolean z10) {
        this.isProcessed = z10;
    }

    public void setRejectLoading(boolean z10) {
        this.isRejectLoading = z10;
    }
}
