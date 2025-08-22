package com.tplink.tpm5.component.analysis.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessIoTBean;

public class WirelessInfoAnalysisBean {
    @SerializedName("band2_4")
    private WirelessBandAnalysisBean bandAnalysisOn2G4;
    @SerializedName("band_5")
    private WirelessBandAnalysisBean bandAnalysisOn5G;
    @SerializedName("band_6")
    private WirelessBandAnalysisBean bandAnalysisOn6G;

    public static class WirelessAnalysisBean {
        private boolean enable;
        @SerializedName("encryption_mode")
        private String encryptionMode;
        @SerializedName("encryption_type")
        private String encryptionType;

        public WirelessAnalysisBean() {
        }

        public WirelessAnalysisBean(WirelessGuestBean wirelessGuestBean) {
            this.enable = wirelessGuestBean.isEnable();
            this.encryptionMode = wirelessGuestBean.getEncryptionMode();
            this.encryptionType = getEncryptionType(wirelessGuestBean.getEncryptionMode());
        }

        public WirelessAnalysisBean(WirelessHostBean wirelessHostBean) {
            this.enable = wirelessHostBean.isEnable();
            this.encryptionMode = wirelessHostBean.getEncryptionMode();
            this.encryptionType = getEncryptionType(wirelessHostBean.getEncryptionMode());
        }

        public WirelessAnalysisBean(WirelessIoTBean wirelessIoTBean) {
            this.enable = wirelessIoTBean.isEnable();
            this.encryptionMode = wirelessIoTBean.getEncryptionMode();
            this.encryptionType = getEncryptionType(wirelessIoTBean.getEncryptionMode());
        }

        private String getEncryptionType(String str) {
            return (TextUtils.isEmpty(str) || "none".equals(str)) ? "" : "wpa2+wpa".equals(str) ? "aes+tkip" : "aes";
        }

        public String getEncryptionMode() {
            return this.encryptionMode;
        }

        public String getEncryptionType() {
            return this.encryptionType;
        }

        public boolean isEnable() {
            return this.enable;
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

    public static class WirelessBandAnalysisBean {
        @SerializedName("guest")
        private WirelessAnalysisBean guestAnalysisBean;
        @SerializedName("main")
        private WirelessAnalysisBean hostAnalysisBean;
        @SerializedName("iot")
        private WirelessAnalysisBean iotAnalysisBean;

        public WirelessBandAnalysisBean() {
        }

        public WirelessBandAnalysisBean(WirelessBandBean wirelessBandBean, boolean z10) {
            if (wirelessBandBean.getHost() != null) {
                this.hostAnalysisBean = new WirelessAnalysisBean(wirelessBandBean.getHost());
            }
            if (wirelessBandBean.getGuest() != null) {
                this.guestAnalysisBean = new WirelessAnalysisBean(wirelessBandBean.getGuest());
            }
            if (!z10 && wirelessBandBean.getIot() != null) {
                this.iotAnalysisBean = new WirelessAnalysisBean(wirelessBandBean.getIot());
            }
        }

        public WirelessAnalysisBean getGuestAnalysisBean() {
            return this.guestAnalysisBean;
        }

        public WirelessAnalysisBean getHostAnalysisBean() {
            return this.hostAnalysisBean;
        }

        public WirelessAnalysisBean getIotAnalysisBean() {
            return this.iotAnalysisBean;
        }

        public void setGuestAnalysisBean(WirelessAnalysisBean wirelessAnalysisBean) {
            this.guestAnalysisBean = wirelessAnalysisBean;
        }

        public void setHostAnalysisBean(WirelessAnalysisBean wirelessAnalysisBean) {
            this.hostAnalysisBean = wirelessAnalysisBean;
        }

        public void setIotAnalysisBean(WirelessAnalysisBean wirelessAnalysisBean) {
            this.iotAnalysisBean = wirelessAnalysisBean;
        }
    }

    public WirelessInfoAnalysisBean() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public WirelessInfoAnalysisBean(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r4) {
        /*
            r3 = this;
            r3.<init>()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn2G4()
            r1 = 0
            if (r0 == 0) goto L_0x0015
            com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean r0 = new com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r2 = r4.getBandOn2G4()
            r0.<init>(r2, r1)
            r3.bandAnalysisOn2G4 = r0
        L_0x0015:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn5G1()
            if (r0 == 0) goto L_0x0027
            com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean r0 = new com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r2 = r4.getBandOn5G1()
            r0.<init>(r2, r1)
        L_0x0024:
            r3.bandAnalysisOn5G = r0
            goto L_0x0047
        L_0x0027:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn5G2()
            if (r0 == 0) goto L_0x0037
            com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean r0 = new com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r2 = r4.getBandOn5G2()
            r0.<init>(r2, r1)
            goto L_0x0024
        L_0x0037:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn60G()
            if (r0 == 0) goto L_0x0047
            com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean r0 = new com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r2 = r4.getBandOn60G()
            r0.<init>(r2, r1)
            goto L_0x0024
        L_0x0047:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r4.getBandOn6G()
            if (r0 == 0) goto L_0x0059
            com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean r0 = new com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean$WirelessBandAnalysisBean
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r4 = r4.getBandOn6G()
            r1 = 1
            r0.<init>(r4, r1)
            r3.bandAnalysisOn6G = r0
        L_0x0059:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.analysis.bean.WirelessInfoAnalysisBean.<init>(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean):void");
    }

    public WirelessBandAnalysisBean getBandAnalysisOn2G4() {
        return this.bandAnalysisOn2G4;
    }

    public WirelessBandAnalysisBean getBandAnalysisOn5G() {
        return this.bandAnalysisOn5G;
    }

    public WirelessBandAnalysisBean getBandAnalysisOn6G() {
        return this.bandAnalysisOn6G;
    }

    public void setBandAnalysisOn2G4(WirelessBandAnalysisBean wirelessBandAnalysisBean) {
        this.bandAnalysisOn2G4 = wirelessBandAnalysisBean;
    }

    public void setBandAnalysisOn5G(WirelessBandAnalysisBean wirelessBandAnalysisBean) {
        this.bandAnalysisOn5G = wirelessBandAnalysisBean;
    }

    public void setBandAnalysisOn6G(WirelessBandAnalysisBean wirelessBandAnalysisBean) {
        this.bandAnalysisOn6G = wirelessBandAnalysisBean;
    }
}
