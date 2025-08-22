package com.tplink.tpm5.component.analysis.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import java.util.List;

public class WirelessEncryptionModeAnalysisBean {
    @SerializedName("wireless")
    private List<EncryptionModeBean> encryptionModeList;

    public static class EncryptionModeBean {
        @SerializedName("band_type")
        private String bandType;
        private boolean enable;
        @SerializedName("encryption_mode")
        private String encryptionMode;
        @SerializedName("encryption_type")
        private String encryptionType;

        public EncryptionModeBean() {
        }

        public EncryptionModeBean(String str, boolean z10, String str2, String str3) {
            this.bandType = str;
            this.enable = z10;
            this.encryptionMode = str2;
            this.encryptionType = str3;
        }

        public String getBandType() {
            return this.bandType;
        }

        public boolean getEnable() {
            return this.enable;
        }

        public String getEncryptionMode() {
            return this.encryptionMode;
        }

        public String getEncryptionType() {
            return this.encryptionType;
        }

        public void setBandType(String str) {
            this.bandType = str;
        }

        public void setEnable(boolean z10) {
            this.enable = z10;
        }

        public void setEncryptionMode(String str) {
            this.encryptionMode = str;
        }

        public void setEncryptionType(String str) {
            this.encryptionType = str;
        }
    }

    public WirelessEncryptionModeAnalysisBean() {
    }

    public WirelessEncryptionModeAnalysisBean(WirelessInfoBean wirelessInfoBean) {
        this.encryptionModeList = generateEncryptionModeBeanList(wirelessInfoBean);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean} */
    /* JADX WARNING: type inference failed for: r2v5, types: [com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0163  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.tplink.tpm5.component.analysis.bean.WirelessEncryptionModeAnalysisBean.EncryptionModeBean> generateEncryptionModeBeanList(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r8) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn2G4()
            r2 = 0
            if (r1 == 0) goto L_0x004b
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r1 = r1.getHost()
            if (r1 == 0) goto L_0x001f
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r1 = r1.getHost()
            goto L_0x0020
        L_0x001f:
            r1 = r2
        L_0x0020:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r3 = r3.getGuest()
            if (r3 == 0) goto L_0x0033
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r3 = r3.getGuest()
            goto L_0x0034
        L_0x0033:
            r3 = r2
        L_0x0034:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r4 = r4.getIot()
            if (r4 == 0) goto L_0x0048
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r8.getBandOn2G4()
        L_0x0042:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r4 = r4.getIot()
            goto L_0x0107
        L_0x0048:
            r4 = r2
            goto L_0x0107
        L_0x004b:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn5G1()
            if (r1 == 0) goto L_0x0088
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r1 = r1.getHost()
            if (r1 == 0) goto L_0x0064
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r1 = r1.getHost()
            goto L_0x0065
        L_0x0064:
            r1 = r2
        L_0x0065:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r3 = r3.getGuest()
            if (r3 == 0) goto L_0x0078
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r3 = r3.getGuest()
            goto L_0x0079
        L_0x0078:
            r3 = r2
        L_0x0079:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r8.getBandOn5G1()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r4 = r4.getIot()
            if (r4 == 0) goto L_0x0048
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r8.getBandOn5G1()
            goto L_0x0042
        L_0x0088:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn5G2()
            if (r1 == 0) goto L_0x00c6
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r1 = r1.getHost()
            if (r1 == 0) goto L_0x00a1
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r1 = r1.getHost()
            goto L_0x00a2
        L_0x00a1:
            r1 = r2
        L_0x00a2:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r3 = r3.getGuest()
            if (r3 == 0) goto L_0x00b5
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r3 = r3.getGuest()
            goto L_0x00b6
        L_0x00b5:
            r3 = r2
        L_0x00b6:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r8.getBandOn5G2()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r4 = r4.getIot()
            if (r4 == 0) goto L_0x0048
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r8.getBandOn5G2()
            goto L_0x0042
        L_0x00c6:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn60G()
            if (r1 == 0) goto L_0x0104
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r1 = r1.getHost()
            if (r1 == 0) goto L_0x00df
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r1 = r8.getBandOn60G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r1 = r1.getHost()
            goto L_0x00e0
        L_0x00df:
            r1 = r2
        L_0x00e0:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r3 = r3.getGuest()
            if (r3 == 0) goto L_0x00f3
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r3 = r8.getBandOn60G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r3 = r3.getGuest()
            goto L_0x00f4
        L_0x00f3:
            r3 = r2
        L_0x00f4:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r8.getBandOn2G4()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean r4 = r4.getIot()
            if (r4 == 0) goto L_0x0048
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r8.getBandOn60G()
            goto L_0x0042
        L_0x0104:
            r1 = r2
            r3 = r1
            r4 = r3
        L_0x0107:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r5 = r8.getBandOn6G()
            if (r5 == 0) goto L_0x0136
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r5 = r8.getBandOn6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r5 = r5.getHost()
            if (r5 == 0) goto L_0x0120
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r5 = r8.getBandOn6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r5 = r5.getHost()
            goto L_0x0121
        L_0x0120:
            r5 = r2
        L_0x0121:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r6 = r8.getBandOn6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r6 = r6.getGuest()
            if (r6 == 0) goto L_0x0133
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r8 = r8.getBandOn6G()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r2 = r8.getGuest()
        L_0x0133:
            r8 = r2
            r2 = r5
            goto L_0x0137
        L_0x0136:
            r8 = r2
        L_0x0137:
            r5 = 0
            com.tplink.tpm5.component.analysis.bean.WirelessEncryptionModeAnalysisBean$EncryptionModeBean r1 = r7.getHostEncryptionModeBean(r1, r5)
            com.tplink.tpm5.component.analysis.bean.WirelessEncryptionModeAnalysisBean$EncryptionModeBean r3 = r7.getGuestEncryptionModeBean(r3, r5)
            r5 = 1
            com.tplink.tpm5.component.analysis.bean.WirelessEncryptionModeAnalysisBean$EncryptionModeBean r2 = r7.getHostEncryptionModeBean(r2, r5)
            com.tplink.tpm5.component.analysis.bean.WirelessEncryptionModeAnalysisBean$EncryptionModeBean r8 = r7.getGuestEncryptionModeBean(r8, r5)
            com.tplink.tpm5.component.analysis.bean.WirelessEncryptionModeAnalysisBean$EncryptionModeBean r4 = r7.getIoTEncryptionModeBean(r4)
            if (r1 == 0) goto L_0x0152
            r0.add(r1)
        L_0x0152:
            if (r3 == 0) goto L_0x0157
            r0.add(r3)
        L_0x0157:
            if (r2 == 0) goto L_0x015c
            r0.add(r2)
        L_0x015c:
            if (r8 == 0) goto L_0x0161
            r0.add(r8)
        L_0x0161:
            if (r4 == 0) goto L_0x0166
            r0.add(r4)
        L_0x0166:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.analysis.bean.WirelessEncryptionModeAnalysisBean.generateEncryptionModeBeanList(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean):java.util.List");
    }

    private String getEncryptionType(String str) {
        return (TextUtils.isEmpty(str) || "none".equals(str)) ? "" : "wpa2+wpa".equals(str) ? "aes+tkip" : "aes";
    }

    private EncryptionModeBean getGuestEncryptionModeBean(WirelessGuestBean wirelessGuestBean, boolean z10) {
        if (wirelessGuestBean == null) {
            return null;
        }
        EncryptionModeBean encryptionModeBean = new EncryptionModeBean();
        encryptionModeBean.setBandType(z10 ? "guest_6g" : "guest");
        encryptionModeBean.setEnable(wirelessGuestBean.getEnable().booleanValue());
        encryptionModeBean.setEncryptionMode(wirelessGuestBean.getEncryptionMode());
        encryptionModeBean.setEncryptionType(getEncryptionType(wirelessGuestBean.getEncryptionMode()));
        return encryptionModeBean;
    }

    private EncryptionModeBean getHostEncryptionModeBean(WirelessHostBean wirelessHostBean, boolean z10) {
        if (wirelessHostBean == null) {
            return null;
        }
        EncryptionModeBean encryptionModeBean = new EncryptionModeBean();
        encryptionModeBean.setBandType(z10 ? "main_6g" : h0.f73000b);
        encryptionModeBean.setEnable(wirelessHostBean.isEnable());
        encryptionModeBean.setEncryptionMode(wirelessHostBean.getEncryptionMode());
        encryptionModeBean.setEncryptionType(getEncryptionType(wirelessHostBean.getEncryptionMode()));
        return encryptionModeBean;
    }

    private EncryptionModeBean getIoTEncryptionModeBean(WirelessIoTBean wirelessIoTBean) {
        if (wirelessIoTBean == null) {
            return null;
        }
        EncryptionModeBean encryptionModeBean = new EncryptionModeBean();
        encryptionModeBean.setBandType("iot");
        encryptionModeBean.setEnable(wirelessIoTBean.isEnable());
        encryptionModeBean.setEncryptionMode(wirelessIoTBean.getEncryptionMode());
        encryptionModeBean.setEncryptionType(getEncryptionType(wirelessIoTBean.getEncryptionMode()));
        return encryptionModeBean;
    }

    public List<EncryptionModeBean> getEncryptionModeList() {
        return this.encryptionModeList;
    }

    public void setEncryptionModeList(List<EncryptionModeBean> list) {
        this.encryptionModeList = list;
    }
}
