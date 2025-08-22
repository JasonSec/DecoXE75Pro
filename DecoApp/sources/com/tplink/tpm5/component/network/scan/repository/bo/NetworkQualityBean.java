package com.tplink.tpm5.component.network.scan.repository.bo;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class NetworkQualityBean {
    @SerializedName("detail")
    private List<NetworkQualityDetailBean> networkQualityDetails;
    @SerializedName("state")
    private String scanState;

    public NetworkQualityBean() {
    }

    public NetworkQualityBean(String str) {
        this.scanState = str;
    }

    public NetworkQualityDetailBean getChannelQuality() {
        List<NetworkQualityDetailBean> list = this.networkQualityDetails;
        if (list == null) {
            return null;
        }
        for (NetworkQualityDetailBean next : list) {
            if ("channel_quality".equals(next.getQualityType())) {
                return next;
            }
        }
        return null;
    }

    public List<NetworkQualityDetailBean> getNetworkQualityDetails() {
        return this.networkQualityDetails;
    }

    public int getNetworkQualityRisks() {
        NetworkQualityDetailBean channelQuality = getChannelQuality();
        return (channelQuality == null || !NetworkQualityState.OPTIMIZABLE.equals(channelQuality.getQualityState())) ? 0 : 1;
    }

    public String getScanState() {
        return this.scanState;
    }

    public boolean isAbort() {
        return "abort".equals(this.scanState);
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isScanned() {
        /*
            r6 = this;
            java.lang.String r0 = "scanning"
            java.lang.String r1 = r6.scanState
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 != 0) goto L_0x0043
            java.lang.String r0 = r6.scanState
            java.lang.String r2 = "waiting"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0016
            goto L_0x0043
        L_0x0016:
            java.util.List<com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityDetailBean> r0 = r6.networkQualityDetails
            if (r0 == 0) goto L_0x0041
            java.util.Iterator r0 = r0.iterator()
        L_0x001e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0041
            java.lang.Object r3 = r0.next()
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityDetailBean r3 = (com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityDetailBean) r3
            java.lang.String r4 = r3.getQualityState()
            java.lang.String r5 = "checking"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L_0x0040
            java.lang.String r3 = r3.getQualityState()
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x001e
        L_0x0040:
            return r1
        L_0x0041:
            r0 = 1
            return r0
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityBean.isScanned():boolean");
    }

    public boolean isScanning() {
        return "scanning".equals(this.scanState);
    }

    public void merge(@NonNull NetworkQualityBean networkQualityBean) {
        this.scanState = networkQualityBean.getScanState();
        if (networkQualityBean.getNetworkQualityDetails() != null) {
            if (this.networkQualityDetails == null) {
                this.networkQualityDetails = new ArrayList();
            }
            this.networkQualityDetails.clear();
            this.networkQualityDetails.addAll(networkQualityBean.getNetworkQualityDetails());
        }
    }

    public void setNetworkQualityDetails(List<NetworkQualityDetailBean> list) {
        this.networkQualityDetails = list;
    }

    public void setScanState(String str) {
        this.scanState = str;
    }
}
