package com.tplink.tpm5.component.network.scan.repository.bo;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NetworkSecurityBean {
    @SerializedName("guest_network_strength")
    private List<WifiPwdStrengthBean> guestNetworkStrengthList;
    @SerializedName("iot_wifi_password_strength")
    private List<WifiPwdStrengthBean> iotWifiPwdStrengthList;
    @SerializedName("mlo_wifi_password_strength")
    private List<WifiPwdStrengthBean> mloWifiPwdStrengthList;
    @SerializedName("detail")
    private List<NetworkSecurityDetailBean> networkSecurityDetails;
    @SerializedName("state")
    private String scanState;
    @SerializedName("wifi_password_strength")
    private List<WifiPwdStrengthBean> wifiPwdStrengthList;

    public NetworkSecurityBean() {
    }

    public NetworkSecurityBean(String str) {
        this.scanState = str;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean isUnsafeEncryption(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = r6.hashCode()
            r2 = 0
            r3 = 3
            r4 = 2
            switch(r1) {
                case -1020489334: goto L_0x0041;
                case 110461: goto L_0x0037;
                case 3387192: goto L_0x002d;
                case 3655818: goto L_0x0023;
                case 3655819: goto L_0x0019;
                case 381799463: goto L_0x000f;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x004b
        L_0x000f:
            java.lang.String r1 = "wpa2+wpa"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x004b
            r6 = r3
            goto L_0x004c
        L_0x0019:
            java.lang.String r1 = "wpa3"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x004b
            r6 = r0
            goto L_0x004c
        L_0x0023:
            java.lang.String r1 = "wpa2"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x004b
            r6 = r2
            goto L_0x004c
        L_0x002d:
            java.lang.String r1 = "none"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x004b
            r6 = 5
            goto L_0x004c
        L_0x0037:
            java.lang.String r1 = "owe"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x004b
            r6 = 4
            goto L_0x004c
        L_0x0041:
            java.lang.String r1 = "wpa3+wpa2"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x004b
            r6 = r4
            goto L_0x004c
        L_0x004b:
            r6 = -1
        L_0x004c:
            if (r6 == 0) goto L_0x0058
            if (r6 == r0) goto L_0x0058
            if (r6 == r4) goto L_0x0058
            if (r6 == r3) goto L_0x0055
            return r0
        L_0x0055:
            r6 = r7 ^ 1
            return r6
        L_0x0058:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean.isUnsafeEncryption(java.lang.String, boolean):boolean");
    }

    public NetworkSecurityBean copy() {
        NetworkSecurityBean networkSecurityBean = new NetworkSecurityBean();
        networkSecurityBean.scanState = getScanState();
        if (getNetworkSecurityDetails() != null) {
            if (networkSecurityBean.networkSecurityDetails == null) {
                networkSecurityBean.networkSecurityDetails = new ArrayList();
            }
            networkSecurityBean.networkSecurityDetails.clear();
            networkSecurityBean.networkSecurityDetails.addAll(getNetworkSecurityDetails());
        }
        if (getWifiPwdStrengthList() != null) {
            if (networkSecurityBean.wifiPwdStrengthList == null) {
                networkSecurityBean.wifiPwdStrengthList = new ArrayList();
            }
            networkSecurityBean.wifiPwdStrengthList.clear();
            networkSecurityBean.wifiPwdStrengthList.addAll(getWifiPwdStrengthList());
        } else {
            networkSecurityBean.wifiPwdStrengthList = null;
        }
        if (getIotWifiPwdStrengthList() != null) {
            if (networkSecurityBean.iotWifiPwdStrengthList == null) {
                networkSecurityBean.iotWifiPwdStrengthList = new ArrayList();
            }
            networkSecurityBean.iotWifiPwdStrengthList.clear();
            networkSecurityBean.iotWifiPwdStrengthList.addAll(getIotWifiPwdStrengthList());
        } else {
            networkSecurityBean.iotWifiPwdStrengthList = null;
        }
        if (getMloWifiPwdStrengthList() != null) {
            if (networkSecurityBean.mloWifiPwdStrengthList == null) {
                networkSecurityBean.mloWifiPwdStrengthList = new ArrayList();
            }
            networkSecurityBean.mloWifiPwdStrengthList.clear();
            networkSecurityBean.mloWifiPwdStrengthList.addAll(getMloWifiPwdStrengthList());
        } else {
            networkSecurityBean.mloWifiPwdStrengthList = null;
        }
        if (getGuestNetworkStrengthList() != null) {
            if (networkSecurityBean.guestNetworkStrengthList == null) {
                networkSecurityBean.guestNetworkStrengthList = new ArrayList();
            }
            networkSecurityBean.guestNetworkStrengthList.clear();
            networkSecurityBean.guestNetworkStrengthList.addAll(getGuestNetworkStrengthList());
        } else {
            networkSecurityBean.guestNetworkStrengthList = null;
        }
        return networkSecurityBean;
    }

    public List<WifiPwdStrengthBean> getGuestNetworkStrengthList() {
        return this.guestNetworkStrengthList;
    }

    public List<WifiPwdStrengthBean> getIotWifiPwdStrengthList() {
        return this.iotWifiPwdStrengthList;
    }

    public List<WifiPwdStrengthBean> getMloWifiPwdStrengthList() {
        return this.mloWifiPwdStrengthList;
    }

    public List<NetworkSecurityDetailBean> getNetworkSecurityDetails() {
        return this.networkSecurityDetails;
    }

    public int getNetworkSecurityRisks(List<String> list) {
        int i10 = 0;
        if (this.networkSecurityDetails != null) {
            for (NetworkSecurityDetailBean networkSecurityDetailBean : new ArrayList(this.networkSecurityDetails)) {
                if ((list == null || list.contains(networkSecurityDetailBean.getSecurityType())) && "unsafe".equals(networkSecurityDetailBean.getSecurityState())) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public String getScanState() {
        return this.scanState;
    }

    public int getWiFiEncryptionRisk(List<String> list) {
        int i10;
        List<WifiPwdStrengthBean> list2;
        List<WifiPwdStrengthBean> list3;
        List<WifiPwdStrengthBean> list4 = this.wifiPwdStrengthList;
        if (list4 == null || list4.isEmpty()) {
            i10 = 0;
        } else {
            boolean z10 = false;
            i10 = 0;
            for (WifiPwdStrengthBean wifiPwdStrengthBean : new ArrayList(this.wifiPwdStrengthList)) {
                if (!wifiPwdStrengthBean.getBand().contains("6G") && isUnsafeEncryption(wifiPwdStrengthBean.getEncryption(), false) && wifiPwdStrengthBean.isEnable() && !z10) {
                    i10++;
                    z10 = true;
                }
                if (list.contains("wireless_encryption_6g") && "6G".equals(wifiPwdStrengthBean.getBand()) && isUnsafeEncryption(wifiPwdStrengthBean.getEncryption(), false) && wifiPwdStrengthBean.isEnable()) {
                    i10++;
                }
            }
        }
        if (list.contains("wireless_encryption_mlo") && (list3 = this.mloWifiPwdStrengthList) != null && !list3.isEmpty()) {
            Iterator it2 = new ArrayList(this.mloWifiPwdStrengthList).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                WifiPwdStrengthBean wifiPwdStrengthBean2 = (WifiPwdStrengthBean) it2.next();
                if (isUnsafeEncryption(wifiPwdStrengthBean2.getEncryption(), false) && wifiPwdStrengthBean2.isEnable()) {
                    i10++;
                    break;
                }
            }
        }
        if (!list.contains("wireless_encryption_iot") || (list2 = this.iotWifiPwdStrengthList) == null || list2.isEmpty()) {
            return i10;
        }
        for (WifiPwdStrengthBean wifiPwdStrengthBean3 : new ArrayList(this.iotWifiPwdStrengthList)) {
            if (isUnsafeEncryption(wifiPwdStrengthBean3.getEncryption(), true) && wifiPwdStrengthBean3.isEnable()) {
                return i10 + 1;
            }
        }
        return i10;
    }

    public int getWiFiPswRisk(List<String> list) {
        List<WifiPwdStrengthBean> list2;
        List<WifiPwdStrengthBean> list3;
        List<WifiPwdStrengthBean> list4 = this.wifiPwdStrengthList;
        int i10 = 0;
        if (list4 != null && !list4.isEmpty()) {
            int i11 = 0;
            for (WifiPwdStrengthBean wifiPwdStrengthBean : new ArrayList(this.wifiPwdStrengthList)) {
                if (!wifiPwdStrengthBean.getBand().contains("6G") && wifiPwdStrengthBean.getStrength() < 40 && wifiPwdStrengthBean.isEnable() && i10 == 0) {
                    i11++;
                    i10 = 1;
                }
                if (list.contains("wireless_encryption_6g") && "6G".equals(wifiPwdStrengthBean.getBand()) && wifiPwdStrengthBean.getStrength() < 40 && wifiPwdStrengthBean.isEnable()) {
                    i11++;
                }
            }
            i10 = i11;
        }
        if (list.contains("wireless_encryption_mlo") && (list3 = this.mloWifiPwdStrengthList) != null && !list3.isEmpty()) {
            Iterator it2 = new ArrayList(this.mloWifiPwdStrengthList).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                WifiPwdStrengthBean wifiPwdStrengthBean2 = (WifiPwdStrengthBean) it2.next();
                if (wifiPwdStrengthBean2.getStrength() < 40 && wifiPwdStrengthBean2.isEnable()) {
                    i10++;
                    break;
                }
            }
        }
        if (!list.contains("wireless_encryption_iot") || (list2 = this.iotWifiPwdStrengthList) == null || list2.isEmpty()) {
            return i10;
        }
        for (WifiPwdStrengthBean wifiPwdStrengthBean3 : new ArrayList(this.iotWifiPwdStrengthList)) {
            if (wifiPwdStrengthBean3.getStrength() < 40 && wifiPwdStrengthBean3.isEnable()) {
                return i10 + 1;
            }
        }
        return i10;
    }

    public List<WifiPwdStrengthBean> getWifiPwdStrengthList() {
        return this.wifiPwdStrengthList;
    }

    public int getWirelessSecurityRisk(List<String> list) {
        int i10;
        boolean z10 = false;
        if (this.networkSecurityDetails == null || isGuestSplitAviraScanSupport()) {
            i10 = 0;
        } else {
            i10 = 0;
            for (NetworkSecurityDetailBean networkSecurityDetailBean : new ArrayList(this.networkSecurityDetails)) {
                if ("guest_network".equals(networkSecurityDetailBean.getSecurityType()) && list.contains(networkSecurityDetailBean.getSecurityType()) && "unsafe".equals(networkSecurityDetailBean.getSecurityState())) {
                    i10++;
                }
                if ("guest_network_6g".equals(networkSecurityDetailBean.getSecurityType()) && list.contains(networkSecurityDetailBean.getSecurityType()) && "unsafe".equals(networkSecurityDetailBean.getSecurityState())) {
                    i10++;
                }
            }
        }
        if (isGuestSplitAviraScanSupport()) {
            for (WifiPwdStrengthBean wifiPwdStrengthBean : new ArrayList(this.guestNetworkStrengthList)) {
                if (!wifiPwdStrengthBean.getBand().contains("6G") && isUnsafeEncryption(wifiPwdStrengthBean.getEncryption(), true) && wifiPwdStrengthBean.isEnable() && !z10) {
                    i10++;
                    z10 = true;
                }
                if (list.contains("wireless_encryption_6g") && "6G".equals(wifiPwdStrengthBean.getBand()) && isUnsafeEncryption(wifiPwdStrengthBean.getEncryption(), true) && wifiPwdStrengthBean.isEnable()) {
                    i10++;
                }
            }
        }
        int wiFiPswRisk = i10 + getWiFiPswRisk(list);
        return list.contains("wireless_encryption") ? wiFiPswRisk + getWiFiEncryptionRisk(list) : wiFiPswRisk;
    }

    public boolean isAbort() {
        return "abort".equals(this.scanState);
    }

    public boolean isGuestSplitAviraScanSupport() {
        List<WifiPwdStrengthBean> list = this.guestNetworkStrengthList;
        return list != null && !list.isEmpty();
    }

    public boolean isNetworkScanning() {
        return "scanning".equals(this.scanState) || "waiting".equals(this.scanState);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isScanned() {
        /*
            r6 = this;
            java.lang.String r0 = "scanning"
            java.lang.String r1 = r6.scanState
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 != 0) goto L_0x004f
            java.lang.String r0 = r6.scanState
            java.lang.String r2 = "waiting"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0016
            goto L_0x004f
        L_0x0016:
            java.util.List<com.tplink.tpm5.component.network.scan.repository.bo.WifiPwdStrengthBean> r0 = r6.wifiPwdStrengthList
            if (r0 == 0) goto L_0x004f
            java.util.List<com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityDetailBean> r0 = r6.networkSecurityDetails
            if (r0 != 0) goto L_0x001f
            goto L_0x004f
        L_0x001f:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityDetailBean> r3 = r6.networkSecurityDetails
            r0.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L_0x002a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x004d
            java.lang.Object r3 = r0.next()
            com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityDetailBean r3 = (com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityDetailBean) r3
            java.lang.String r4 = r3.getSecurityState()
            java.lang.String r5 = "checking"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L_0x004c
            java.lang.String r3 = r3.getSecurityState()
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x002a
        L_0x004c:
            return r1
        L_0x004d:
            r0 = 1
            return r0
        L_0x004f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean.isScanned():boolean");
    }

    public boolean isScanning() {
        return "scanning".equals(this.scanState);
    }

    public void merge(@NonNull NetworkSecurityBean networkSecurityBean) {
        this.scanState = networkSecurityBean.getScanState();
        if (networkSecurityBean.getNetworkSecurityDetails() != null) {
            if (this.networkSecurityDetails == null) {
                this.networkSecurityDetails = new ArrayList();
            }
            this.networkSecurityDetails.clear();
            this.networkSecurityDetails.addAll(networkSecurityBean.getNetworkSecurityDetails());
        }
        if (networkSecurityBean.getWifiPwdStrengthList() != null) {
            if (this.wifiPwdStrengthList == null) {
                this.wifiPwdStrengthList = new ArrayList();
            }
            this.wifiPwdStrengthList.clear();
            this.wifiPwdStrengthList.addAll(networkSecurityBean.getWifiPwdStrengthList());
        } else {
            this.wifiPwdStrengthList = null;
        }
        if (networkSecurityBean.getIotWifiPwdStrengthList() != null) {
            if (this.iotWifiPwdStrengthList == null) {
                this.iotWifiPwdStrengthList = new ArrayList();
            }
            this.iotWifiPwdStrengthList.clear();
            this.iotWifiPwdStrengthList.addAll(networkSecurityBean.getIotWifiPwdStrengthList());
        } else {
            this.iotWifiPwdStrengthList = null;
        }
        if (networkSecurityBean.getMloWifiPwdStrengthList() != null) {
            if (this.mloWifiPwdStrengthList == null) {
                this.mloWifiPwdStrengthList = new ArrayList();
            }
            this.mloWifiPwdStrengthList.clear();
            this.mloWifiPwdStrengthList.addAll(networkSecurityBean.getMloWifiPwdStrengthList());
        } else {
            this.mloWifiPwdStrengthList = null;
        }
        if (networkSecurityBean.getGuestNetworkStrengthList() != null) {
            if (this.guestNetworkStrengthList == null) {
                this.guestNetworkStrengthList = new ArrayList();
            }
            this.guestNetworkStrengthList.clear();
            this.guestNetworkStrengthList.addAll(networkSecurityBean.getGuestNetworkStrengthList());
            return;
        }
        this.guestNetworkStrengthList = null;
    }

    public void setGuestNetworkStrengthList(List<WifiPwdStrengthBean> list) {
        this.guestNetworkStrengthList = list;
    }

    public void setIotWifiPwdStrengthList(List<WifiPwdStrengthBean> list) {
        this.iotWifiPwdStrengthList = list;
    }

    public void setMloWifiPwdStrengthList(List<WifiPwdStrengthBean> list) {
        this.mloWifiPwdStrengthList = list;
    }

    public void setNetworkSecurityDetails(List<NetworkSecurityDetailBean> list) {
        this.networkSecurityDetails = list;
    }

    public void setScanState(String str) {
        this.scanState = str;
    }

    public void setWifiPwdStrengthList(List<WifiPwdStrengthBean> list) {
        this.wifiPwdStrengthList = list;
    }
}
