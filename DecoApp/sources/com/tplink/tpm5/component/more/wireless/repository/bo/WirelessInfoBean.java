package com.tplink.tpm5.component.more.wireless.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class WirelessInfoBean implements Serializable {
    private static final long serialVersionUID = 8635386488732447976L;
    @SerializedName("band2_4")
    private WirelessBandBean bandOn2G4;
    @SerializedName("band5_1")
    private WirelessBandBean bandOn5G1;
    @SerializedName("band5_2")
    private WirelessBandBean bandOn5G2;
    @SerializedName("band60")
    private WirelessBandBean bandOn60G;
    @SerializedName("band6")
    private WirelessBandBean bandOn6G;
    @SerializedName("band6_2")
    private WirelessBandBean bandOn6G2;
    @SerializedName("config_spec")
    private WirelessSpecBean spec;
    private transient long timestamp = System.currentTimeMillis();

    private boolean isWirelessGuestBandEnable(WirelessBandBean wirelessBandBean) {
        return (wirelessBandBean == null || wirelessBandBean.getGuest() == null || !wirelessBandBean.getGuest().isEnable()) ? false : true;
    }

    private boolean isWirelessGuestIsolation(WirelessBandBean wirelessBandBean) {
        return wirelessBandBean == null || wirelessBandBean.getGuest() == null || wirelessBandBean.getGuest().isHostIsolation();
    }

    private boolean isWirelessHostBandEnable(WirelessBandBean wirelessBandBean) {
        return (wirelessBandBean == null || wirelessBandBean.getHost() == null || !wirelessBandBean.getHost().isEnable()) ? false : true;
    }

    private boolean isWirelessIoTBandEnable(WirelessBandBean wirelessBandBean) {
        return (wirelessBandBean == null || wirelessBandBean.getIot() == null || !wirelessBandBean.getIot().isEnable()) ? false : true;
    }

    public Boolean getAnyHasSetGuestNetwork() {
        WirelessBandBean wirelessBandBean;
        WirelessBandBean wirelessBandBean2 = this.bandOn2G4;
        if (wirelessBandBean2 == null || wirelessBandBean2.getGuest() == null || this.bandOn2G4.getGuest().getHasSetGuestNetwork() == null) {
            WirelessBandBean wirelessBandBean3 = this.bandOn5G1;
            if (wirelessBandBean3 == null || wirelessBandBean3.getGuest() == null || this.bandOn5G1.getGuest().getHasSetGuestNetwork() == null) {
                WirelessBandBean wirelessBandBean4 = this.bandOn5G2;
                if (wirelessBandBean4 == null || wirelessBandBean4.getGuest() == null || this.bandOn5G2.getGuest().getHasSetGuestNetwork() == null) {
                    WirelessBandBean wirelessBandBean5 = this.bandOn60G;
                    if (wirelessBandBean5 == null || wirelessBandBean5.getGuest() == null || this.bandOn60G.getGuest().getHasSetGuestNetwork() == null) {
                        return null;
                    }
                    wirelessBandBean = this.bandOn60G;
                } else {
                    wirelessBandBean = this.bandOn5G2;
                }
            } else {
                wirelessBandBean = this.bandOn5G1;
            }
        } else {
            wirelessBandBean = this.bandOn2G4;
        }
        return wirelessBandBean.getGuest().getHasSetGuestNetwork();
    }

    public WirelessGuestBean getAnyWirelessGuest() {
        WirelessBandBean wirelessBandBean;
        WirelessBandBean wirelessBandBean2 = this.bandOn2G4;
        if (wirelessBandBean2 == null || wirelessBandBean2.getGuest() == null) {
            WirelessBandBean wirelessBandBean3 = this.bandOn5G1;
            if (wirelessBandBean3 == null || wirelessBandBean3.getGuest() == null) {
                WirelessBandBean wirelessBandBean4 = this.bandOn5G2;
                if (wirelessBandBean4 == null || wirelessBandBean4.getGuest() == null) {
                    WirelessBandBean wirelessBandBean5 = this.bandOn60G;
                    if (wirelessBandBean5 == null || wirelessBandBean5.getGuest() == null) {
                        return null;
                    }
                    wirelessBandBean = this.bandOn60G;
                } else {
                    wirelessBandBean = this.bandOn5G2;
                }
            } else {
                wirelessBandBean = this.bandOn5G1;
            }
        } else {
            wirelessBandBean = this.bandOn2G4;
        }
        return wirelessBandBean.getGuest();
    }

    public WirelessHostBean getAnyWirelessHost() {
        WirelessBandBean wirelessBandBean;
        WirelessBandBean wirelessBandBean2 = this.bandOn2G4;
        if (wirelessBandBean2 == null || wirelessBandBean2.getHost() == null) {
            WirelessBandBean wirelessBandBean3 = this.bandOn5G1;
            if (wirelessBandBean3 == null || wirelessBandBean3.getHost() == null) {
                WirelessBandBean wirelessBandBean4 = this.bandOn5G2;
                if (wirelessBandBean4 == null || wirelessBandBean4.getHost() == null) {
                    WirelessBandBean wirelessBandBean5 = this.bandOn60G;
                    if (wirelessBandBean5 == null || wirelessBandBean5.getHost() == null) {
                        return null;
                    }
                    wirelessBandBean = this.bandOn60G;
                } else {
                    wirelessBandBean = this.bandOn5G2;
                }
            } else {
                wirelessBandBean = this.bandOn5G1;
            }
        } else {
            wirelessBandBean = this.bandOn2G4;
        }
        return wirelessBandBean.getHost();
    }

    public WirelessIoTBean getAnyWirelessIoT() {
        WirelessBandBean wirelessBandBean;
        WirelessBandBean wirelessBandBean2 = this.bandOn2G4;
        if (wirelessBandBean2 == null || wirelessBandBean2.getIot() == null) {
            WirelessBandBean wirelessBandBean3 = this.bandOn5G1;
            if (wirelessBandBean3 == null || wirelessBandBean3.getIot() == null) {
                WirelessBandBean wirelessBandBean4 = this.bandOn5G2;
                if (wirelessBandBean4 == null || wirelessBandBean4.getIot() == null) {
                    WirelessBandBean wirelessBandBean5 = this.bandOn60G;
                    if (wirelessBandBean5 == null || wirelessBandBean5.getIot() == null) {
                        return null;
                    }
                    wirelessBandBean = this.bandOn60G;
                } else {
                    wirelessBandBean = this.bandOn5G2;
                }
            } else {
                wirelessBandBean = this.bandOn5G1;
            }
        } else {
            wirelessBandBean = this.bandOn2G4;
        }
        return wirelessBandBean.getIot();
    }

    public WirelessBandBean getBandOn2G4() {
        return this.bandOn2G4;
    }

    public WirelessBandBean getBandOn5G1() {
        return this.bandOn5G1;
    }

    public WirelessBandBean getBandOn5G2() {
        return this.bandOn5G2;
    }

    public WirelessBandBean getBandOn60G() {
        return this.bandOn60G;
    }

    public WirelessBandBean getBandOn6G() {
        return this.bandOn6G;
    }

    public WirelessBandBean getBandOn6G2() {
        return this.bandOn6G2;
    }

    public WirelessSpecBean getSpec() {
        return this.spec;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public WirelessGuestBean getWirelessGuest6G() {
        WirelessBandBean wirelessBandBean;
        WirelessBandBean wirelessBandBean2 = this.bandOn6G;
        if (wirelessBandBean2 == null || wirelessBandBean2.getHost() == null) {
            WirelessBandBean wirelessBandBean3 = this.bandOn6G2;
            if (wirelessBandBean3 == null || wirelessBandBean3.getHost() == null) {
                return null;
            }
            wirelessBandBean = this.bandOn6G2;
        } else {
            wirelessBandBean = this.bandOn6G;
        }
        return wirelessBandBean.getGuest();
    }

    public Boolean getWirelessGuestBand2G4Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn2G4;
        if (wirelessBandBean == null || wirelessBandBean.getGuest() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn2G4.getGuest().isEnable());
    }

    public Boolean getWirelessGuestBand5G1Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn5G1;
        if (wirelessBandBean == null || wirelessBandBean.getGuest() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn5G1.getGuest().isEnable());
    }

    public Boolean getWirelessGuestBand5G2Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn5G2;
        if (wirelessBandBean == null || wirelessBandBean.getGuest() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn5G2.getGuest().isEnable());
    }

    public Boolean getWirelessGuestBand6G1Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn6G;
        if (wirelessBandBean == null || wirelessBandBean.getGuest() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn6G.getGuest().isEnable());
    }

    public Boolean getWirelessGuestBand6G2Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn6G2;
        if (wirelessBandBean == null || wirelessBandBean.getGuest() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn6G2.getGuest().isEnable());
    }

    public WirelessHostBean getWirelessHost2G4() {
        WirelessBandBean wirelessBandBean = this.bandOn2G4;
        if (wirelessBandBean == null) {
            return null;
        }
        return wirelessBandBean.getHost();
    }

    public WirelessHostBean getWirelessHost5G1() {
        WirelessBandBean wirelessBandBean = this.bandOn5G1;
        if (wirelessBandBean == null) {
            return null;
        }
        return wirelessBandBean.getHost();
    }

    public WirelessHostBean getWirelessHost5G2() {
        WirelessBandBean wirelessBandBean = this.bandOn5G2;
        if (wirelessBandBean == null) {
            return null;
        }
        return wirelessBandBean.getHost();
    }

    public WirelessHostBean getWirelessHost6G() {
        WirelessBandBean wirelessBandBean;
        WirelessBandBean wirelessBandBean2 = this.bandOn6G;
        if (wirelessBandBean2 == null || wirelessBandBean2.getHost() == null) {
            WirelessBandBean wirelessBandBean3 = this.bandOn6G2;
            if (wirelessBandBean3 == null || wirelessBandBean3.getHost() == null) {
                return null;
            }
            wirelessBandBean = this.bandOn6G2;
        } else {
            wirelessBandBean = this.bandOn6G;
        }
        return wirelessBandBean.getHost();
    }

    public WirelessHostBean getWirelessHost6G1() {
        WirelessBandBean wirelessBandBean = this.bandOn6G;
        if (wirelessBandBean == null) {
            return null;
        }
        return wirelessBandBean.getHost();
    }

    public WirelessHostBean getWirelessHost6G2() {
        WirelessBandBean wirelessBandBean = this.bandOn6G2;
        if (wirelessBandBean == null) {
            return null;
        }
        return wirelessBandBean.getHost();
    }

    public Boolean getWirelessHostBand2G4Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn2G4;
        if (wirelessBandBean == null || wirelessBandBean.getHost() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn2G4.getHost().isEnable());
    }

    public Boolean getWirelessHostBand5G1Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn5G1;
        if (wirelessBandBean == null || wirelessBandBean.getHost() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn5G1.getHost().isEnable());
    }

    public Boolean getWirelessHostBand5G2Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn5G2;
        if (wirelessBandBean == null || wirelessBandBean.getHost() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn5G2.getHost().isEnable());
    }

    public Boolean getWirelessHostBand6G1Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn6G;
        if (wirelessBandBean == null || wirelessBandBean.getHost() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn6G.getHost().isEnable());
    }

    public Boolean getWirelessHostBand6G2Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn6G2;
        if (wirelessBandBean == null || wirelessBandBean.getHost() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn6G2.getHost().isEnable());
    }

    public Boolean getWirelessIoTBand2G4Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn2G4;
        if (wirelessBandBean == null || wirelessBandBean.getIot() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn2G4.getIot().isEnable());
    }

    public Boolean getWirelessIoTBand5G1Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn5G1;
        if (wirelessBandBean == null || wirelessBandBean.getIot() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn5G1.getIot().isEnable());
    }

    public Boolean getWirelessIoTBand5G2Enable() {
        WirelessBandBean wirelessBandBean = this.bandOn5G2;
        if (wirelessBandBean == null || wirelessBandBean.getIot() == null) {
            return null;
        }
        return Boolean.valueOf(this.bandOn5G2.getIot().isEnable());
    }

    public boolean guestOnBoardingConditionJudge(boolean z10, boolean z11, boolean z12, boolean z13) {
        WirelessBandBean wirelessBandBean;
        if (!isGuestEnable() || (wirelessBandBean = this.bandOn2G4) == null || wirelessBandBean.getGuest() == null) {
            return false;
        }
        return this.bandOn2G4.getGuest().onBoardingConditionJudge(z10, z11, z12, z13);
    }

    public boolean hostOnBoardingConditionJudge(boolean z10, boolean z11, boolean z12, boolean z13) {
        WirelessBandBean wirelessBandBean;
        if (!isHostEnable() || (wirelessBandBean = this.bandOn2G4) == null || wirelessBandBean.getHost() == null) {
            return false;
        }
        return this.bandOn2G4.getHost().onBoardingConditionJudge(z10, z11, z12, z13);
    }

    public boolean iotOnBoardingConditionJudge(boolean z10, boolean z11, boolean z12, boolean z13) {
        WirelessBandBean wirelessBandBean;
        if (!isIoTEnable() || (wirelessBandBean = this.bandOn2G4) == null || wirelessBandBean.getIot() == null) {
            return false;
        }
        return this.bandOn2G4.getIot().onBoardingConditionJudge(z10, z11, z12, z13);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        r0 = r1.bandOn60G;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        r0 = r1.bandOn6G;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0032, code lost:
        r0 = r1.bandOn6G2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.bandOn5G1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = r1.bandOn5G2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isGuestEnable() {
        /*
            r1 = this;
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn2G4
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isGuestEnable()
            if (r0 != 0) goto L_0x003c
        L_0x000a:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn5G1
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isGuestEnable()
            if (r0 != 0) goto L_0x003c
        L_0x0014:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn5G2
            if (r0 == 0) goto L_0x001e
            boolean r0 = r0.isGuestEnable()
            if (r0 != 0) goto L_0x003c
        L_0x001e:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn60G
            if (r0 == 0) goto L_0x0028
            boolean r0 = r0.isGuestEnable()
            if (r0 != 0) goto L_0x003c
        L_0x0028:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn6G
            if (r0 == 0) goto L_0x0032
            boolean r0 = r0.isGuestEnable()
            if (r0 != 0) goto L_0x003c
        L_0x0032:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn6G2
            if (r0 == 0) goto L_0x003e
            boolean r0 = r0.isGuestEnable()
            if (r0 == 0) goto L_0x003e
        L_0x003c:
            r0 = 1
            goto L_0x003f
        L_0x003e:
            r0 = 0
        L_0x003f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean.isGuestEnable():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        r0 = r1.bandOn60G;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        r0 = r1.bandOn6G;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0032, code lost:
        r0 = r1.bandOn6G2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.bandOn5G1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = r1.bandOn5G2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isHostEnable() {
        /*
            r1 = this;
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn2G4
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isHostEnable()
            if (r0 != 0) goto L_0x003c
        L_0x000a:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn5G1
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isHostEnable()
            if (r0 != 0) goto L_0x003c
        L_0x0014:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn5G2
            if (r0 == 0) goto L_0x001e
            boolean r0 = r0.isHostEnable()
            if (r0 != 0) goto L_0x003c
        L_0x001e:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn60G
            if (r0 == 0) goto L_0x0028
            boolean r0 = r0.isHostEnable()
            if (r0 != 0) goto L_0x003c
        L_0x0028:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn6G
            if (r0 == 0) goto L_0x0032
            boolean r0 = r0.isHostEnable()
            if (r0 != 0) goto L_0x003c
        L_0x0032:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn6G2
            if (r0 == 0) goto L_0x003e
            boolean r0 = r0.isHostEnable()
            if (r0 == 0) goto L_0x003e
        L_0x003c:
            r0 = 1
            goto L_0x003f
        L_0x003e:
            r0 = 0
        L_0x003f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean.isHostEnable():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        r0 = r1.bandOn60G;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.bandOn5G1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = r1.bandOn5G2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isIoTEnable() {
        /*
            r1 = this;
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn2G4
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isIoTEnable()
            if (r0 != 0) goto L_0x0028
        L_0x000a:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn5G1
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isIoTEnable()
            if (r0 != 0) goto L_0x0028
        L_0x0014:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn5G2
            if (r0 == 0) goto L_0x001e
            boolean r0 = r0.isIoTEnable()
            if (r0 != 0) goto L_0x0028
        L_0x001e:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean r0 = r1.bandOn60G
            if (r0 == 0) goto L_0x002a
            boolean r0 = r0.isIoTEnable()
            if (r0 == 0) goto L_0x002a
        L_0x0028:
            r0 = 1
            goto L_0x002b
        L_0x002a:
            r0 = 0
        L_0x002b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean.isIoTEnable():boolean");
    }

    public boolean isIspStrongPsw() {
        WirelessSpecBean wirelessSpecBean = this.spec;
        return (wirelessSpecBean == null || wirelessSpecBean.getPswValidRegx() == null) ? false : true;
    }

    public boolean isRequireStrongPassword() {
        WirelessSpecBean wirelessSpecBean = this.spec;
        return wirelessSpecBean != null && wirelessSpecBean.isRequireStrongPassword();
    }

    public boolean isWirelessGuestBand2G4Enable() {
        return Boolean.TRUE.equals(getWirelessGuestBand2G4Enable());
    }

    public boolean isWirelessGuestBand5G1Enable() {
        return Boolean.TRUE.equals(getWirelessGuestBand5G1Enable());
    }

    public boolean isWirelessGuestBand5G2Enable() {
        return Boolean.TRUE.equals(getWirelessGuestBand5G2Enable());
    }

    public boolean isWirelessGuestBand5GEnable() {
        return isWirelessGuestBandEnable(this.bandOn5G1) || isWirelessGuestBandEnable(this.bandOn5G2);
    }

    public boolean isWirelessGuestBand6G1Enable() {
        return Boolean.TRUE.equals(getWirelessGuestBand6G1Enable());
    }

    public boolean isWirelessGuestBand6G2Enable() {
        return Boolean.TRUE.equals(getWirelessGuestBand6G2Enable());
    }

    public boolean isWirelessGuestBand6GEnable() {
        return isWirelessGuestBandEnable(this.bandOn6G) || isWirelessGuestBandEnable(this.bandOn6G2);
    }

    public boolean isWirelessGuestBandEnable() {
        return isWirelessGuestBandEnable(this.bandOn2G4) || isWirelessGuestBandEnable(this.bandOn5G1) || isWirelessGuestBandEnable(this.bandOn5G2) || isWirelessGuestBandEnable(this.bandOn60G);
    }

    public boolean isWirelessGuestIsolation() {
        return isWirelessGuestIsolation(this.bandOn2G4) && isWirelessGuestIsolation(this.bandOn5G1) && isWirelessGuestIsolation(this.bandOn5G2) && isWirelessGuestIsolation(this.bandOn60G);
    }

    public boolean isWirelessHostBand2G4Enable() {
        return isWirelessHostBandEnable(this.bandOn2G4);
    }

    public boolean isWirelessHostBand5G1Enable() {
        return Boolean.TRUE.equals(getWirelessHostBand5G1Enable());
    }

    public boolean isWirelessHostBand5G2Enable() {
        return Boolean.TRUE.equals(getWirelessHostBand5G2Enable());
    }

    public boolean isWirelessHostBand5GEnable() {
        return isWirelessHostBandEnable(this.bandOn5G1) || isWirelessHostBandEnable(this.bandOn5G2);
    }

    public boolean isWirelessHostBand6G1Enable() {
        return Boolean.TRUE.equals(getWirelessHostBand6G1Enable());
    }

    public boolean isWirelessHostBand6G2Enable() {
        return Boolean.TRUE.equals(getWirelessHostBand6G2Enable());
    }

    public boolean isWirelessHostBand6GEnable() {
        return isWirelessHostBandEnable(this.bandOn6G) || isWirelessHostBandEnable(this.bandOn6G2);
    }

    public boolean isWirelessIoTBand2G4Enable() {
        return isWirelessIoTBandEnable(this.bandOn2G4);
    }

    public boolean isWirelessIoTBand5G1Enable() {
        return isWirelessIoTBandEnable(this.bandOn5G1);
    }

    public boolean isWirelessIoTBand5G2Enable() {
        return isWirelessIoTBandEnable(this.bandOn5G2);
    }

    public boolean isWirelessIoTBand5GEnable() {
        return isWirelessIoTBandEnable(this.bandOn5G1) || isWirelessIoTBandEnable(this.bandOn5G2);
    }

    public boolean isWirelessIoTBandEnable() {
        return isWirelessIoTBandEnable(this.bandOn2G4) || isWirelessIoTBandEnable(this.bandOn5G1) || isWirelessIoTBandEnable(this.bandOn5G2) || isWirelessIoTBandEnable(this.bandOn60G);
    }

    public void setBandOn2G4(WirelessBandBean wirelessBandBean) {
        this.bandOn2G4 = wirelessBandBean;
    }

    public void setBandOn5G1(WirelessBandBean wirelessBandBean) {
        this.bandOn5G1 = wirelessBandBean;
    }

    public void setBandOn5G2(WirelessBandBean wirelessBandBean) {
        this.bandOn5G2 = wirelessBandBean;
    }

    public void setBandOn60G(WirelessBandBean wirelessBandBean) {
        this.bandOn60G = wirelessBandBean;
    }

    public void setBandOn6G(WirelessBandBean wirelessBandBean) {
        this.bandOn6G = wirelessBandBean;
    }

    public void setBandOn6G2(WirelessBandBean wirelessBandBean) {
        this.bandOn6G2 = wirelessBandBean;
    }

    public void setSpec(WirelessSpecBean wirelessSpecBean) {
        this.spec = wirelessSpecBean;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
