package com.tplink.tpm5.component.network.scan.repository.bo;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class ClientSecurityBean {
    @SerializedName("client_list")
    private List<AviraScanClientBean> clientList;
    @SerializedName("state")
    private String scanState;

    public ClientSecurityBean() {
    }

    public ClientSecurityBean(String str) {
        this.scanState = str;
    }

    public List<AviraScanClientBean> getClientList() {
        return this.clientList;
    }

    public int getClientSecurityRisks() {
        List<AviraScanClientBean> list = this.clientList;
        int i10 = 0;
        if (list != null) {
            for (AviraScanClientBean next : list) {
                if (next.getRiskInfo() != null && !next.getRiskInfo().getRiskLevel().equals("normal")) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public String getScanState() {
        return this.scanState;
    }

    public boolean isAbort() {
        return "abort".equals(this.scanState);
    }

    public boolean isClientScanning() {
        return "scanning".equals(this.scanState) || "waiting".equals(this.scanState);
    }

    public boolean isScanned() {
        return !"scanning".equals(this.scanState) && !"waiting".equals(this.scanState);
    }

    public boolean isScanning() {
        return "scanning".equals(this.scanState);
    }

    public void merge(@NonNull ClientSecurityBean clientSecurityBean) {
        this.scanState = clientSecurityBean.getScanState();
        if (clientSecurityBean.getClientList() != null) {
            if (this.clientList == null) {
                this.clientList = new ArrayList();
            }
            this.clientList.clear();
            this.clientList.addAll(clientSecurityBean.getClientList());
        }
    }

    public void setClientList(List<AviraScanClientBean> list) {
        this.clientList = list;
    }

    public void setScanState(String str) {
        this.scanState = str;
    }
}
