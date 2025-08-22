package com.tplink.tpm5.component.network.scan.repository.bo;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AviraScanResult {
    @SerializedName("client_security")
    private ClientSecurityBean clientSecurityInfo;
    @SerializedName("network_quality")
    private NetworkQualityBean networkQualityInfo;
    @SerializedName("network_security")
    private NetworkSecurityBean networkSecurityInfo;

    public ClientSecurityBean getClientSecurityInfo() {
        return this.clientSecurityInfo;
    }

    public NetworkQualityBean getNetworkQualityInfo() {
        return this.networkQualityInfo;
    }

    public NetworkSecurityBean getNetworkSecurityInfo() {
        return this.networkSecurityInfo;
    }

    public int getRisks(List<String> list) {
        NetworkSecurityBean networkSecurityBean = this.networkSecurityInfo;
        int i10 = 0;
        if (networkSecurityBean != null) {
            i10 = 0 + networkSecurityBean.getNetworkSecurityRisks(list);
        }
        ClientSecurityBean clientSecurityBean = this.clientSecurityInfo;
        if (clientSecurityBean != null) {
            i10 += clientSecurityBean.getClientSecurityRisks();
        }
        NetworkQualityBean networkQualityBean = this.networkQualityInfo;
        return networkQualityBean != null ? i10 + networkQualityBean.getNetworkQualityRisks() : i10;
    }

    public String getScanningType() {
        NetworkSecurityBean networkSecurityBean = this.networkSecurityInfo;
        if (networkSecurityBean != null && networkSecurityBean.isScanning()) {
            return "network_security";
        }
        ClientSecurityBean clientSecurityBean = this.clientSecurityInfo;
        if (clientSecurityBean != null && clientSecurityBean.isScanning()) {
            return "client_security";
        }
        NetworkQualityBean networkQualityBean = this.networkQualityInfo;
        if (networkQualityBean == null || !networkQualityBean.isScanning()) {
            return null;
        }
        return AviraScanType.NETWORK_QUALITY;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.clientSecurityInfo;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = r1.networkQualityInfo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isAbort() {
        /*
            r1 = this;
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean r0 = r1.networkSecurityInfo
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isAbort()
            if (r0 != 0) goto L_0x001e
        L_0x000a:
            com.tplink.tpm5.component.network.scan.repository.bo.ClientSecurityBean r0 = r1.clientSecurityInfo
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isAbort()
            if (r0 != 0) goto L_0x001e
        L_0x0014:
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityBean r0 = r1.networkQualityInfo
            if (r0 == 0) goto L_0x0020
            boolean r0 = r0.isAbort()
            if (r0 == 0) goto L_0x0020
        L_0x001e:
            r0 = 1
            goto L_0x0021
        L_0x0020:
            r0 = 0
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult.isAbort():boolean");
    }

    public boolean isEmpty() {
        return this.networkSecurityInfo == null && this.clientSecurityInfo == null && this.networkQualityInfo == null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.clientSecurityInfo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isNetworkClientScanning() {
        /*
            r1 = this;
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean r0 = r1.networkSecurityInfo
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isScanning()
            if (r0 != 0) goto L_0x0014
        L_0x000a:
            com.tplink.tpm5.component.network.scan.repository.bo.ClientSecurityBean r0 = r1.clientSecurityInfo
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isScanning()
            if (r0 == 0) goto L_0x0016
        L_0x0014:
            r0 = 1
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult.isNetworkClientScanning():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.clientSecurityInfo;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = r1.networkQualityInfo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isScanning() {
        /*
            r1 = this;
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean r0 = r1.networkSecurityInfo
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isScanning()
            if (r0 != 0) goto L_0x001e
        L_0x000a:
            com.tplink.tpm5.component.network.scan.repository.bo.ClientSecurityBean r0 = r1.clientSecurityInfo
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isScanning()
            if (r0 != 0) goto L_0x001e
        L_0x0014:
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityBean r0 = r1.networkQualityInfo
            if (r0 == 0) goto L_0x0020
            boolean r0 = r0.isScanning()
            if (r0 == 0) goto L_0x0020
        L_0x001e:
            r0 = 1
            goto L_0x0021
        L_0x0020:
            r0 = 0
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult.isScanning():boolean");
    }

    public void merge(@NonNull AviraScanResult aviraScanResult) {
        if (aviraScanResult.getNetworkSecurityInfo() != null) {
            mergeNetworkSecurity(aviraScanResult.getNetworkSecurityInfo());
        }
        if (aviraScanResult.getClientSecurityInfo() != null) {
            mergeClientSecurity(aviraScanResult.getClientSecurityInfo());
        }
        if (aviraScanResult.getNetworkQualityInfo() != null) {
            mergeNetworkQuality(aviraScanResult.getNetworkQualityInfo());
        }
    }

    public void mergeClientSecurity(@NonNull ClientSecurityBean clientSecurityBean) {
        ClientSecurityBean clientSecurityBean2 = this.clientSecurityInfo;
        if (clientSecurityBean2 == null) {
            this.clientSecurityInfo = clientSecurityBean;
        } else {
            clientSecurityBean2.merge(clientSecurityBean);
        }
    }

    public void mergeNetworkQuality(@NonNull NetworkQualityBean networkQualityBean) {
        NetworkQualityBean networkQualityBean2 = this.networkQualityInfo;
        if (networkQualityBean2 == null) {
            this.networkQualityInfo = networkQualityBean;
        } else {
            networkQualityBean2.merge(networkQualityBean);
        }
    }

    public void mergeNetworkSecurity(@NonNull NetworkSecurityBean networkSecurityBean) {
        NetworkSecurityBean networkSecurityBean2 = this.networkSecurityInfo;
        if (networkSecurityBean2 == null) {
            this.networkSecurityInfo = networkSecurityBean;
        } else {
            networkSecurityBean2.merge(networkSecurityBean);
        }
    }

    public void setClientSecurityInfo(ClientSecurityBean clientSecurityBean) {
        this.clientSecurityInfo = clientSecurityBean;
    }

    public void setNetworkQualityInfo(NetworkQualityBean networkQualityBean) {
        this.networkQualityInfo = networkQualityBean;
    }

    public void setNetworkSecurityInfo(NetworkSecurityBean networkSecurityBean) {
        this.networkSecurityInfo = networkSecurityBean;
    }
}
