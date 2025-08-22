package com.tplink.tpm5.component.network.client.repository.bo;

import java.io.Serializable;
import java.util.Objects;

public class SpeedLimitInfoBean implements Serializable, Cloneable {
    private SpeedLimitBean download;
    private boolean enable;
    private SpeedLimitBean upload;

    public SpeedLimitInfoBean() {
    }

    public SpeedLimitInfoBean(boolean z10) {
        this.enable = z10;
    }

    public SpeedLimitInfoBean(boolean z10, SpeedLimitBean speedLimitBean, SpeedLimitBean speedLimitBean2) {
        this.enable = z10;
        this.upload = speedLimitBean;
        this.download = speedLimitBean2;
    }

    public SpeedLimitInfoBean clone() {
        try {
            return (SpeedLimitInfoBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ab, code lost:
        r5 = r5.download;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(@androidx.annotation.Nullable java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r5 == 0) goto L_0x00bc
            java.lang.Class r2 = r5.getClass()
            java.lang.Class r3 = r4.getClass()
            if (r2 == r3) goto L_0x0013
            goto L_0x00bc
        L_0x0013:
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean r5 = (com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean) r5
            boolean r2 = r4.enable
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r3 = r5.enable
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 != 0) goto L_0x0028
            return r1
        L_0x0028:
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r2 = r4.upload
            if (r2 == 0) goto L_0x0062
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r3 = r5.upload
            if (r3 == 0) goto L_0x0062
            int r2 = r2.getSpeed()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r3 = r5.upload
            int r3 = r3.getSpeed()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L_0x0070
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r2 = r4.upload
            boolean r2 = r2.isCustom()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r3 = r5.upload
            boolean r3 = r3.isCustom()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L_0x0070
        L_0x0062:
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r2 = r5.upload
            if (r2 == 0) goto L_0x006a
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r3 = r4.upload
            if (r3 == 0) goto L_0x0070
        L_0x006a:
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r3 = r4.upload
            if (r3 == 0) goto L_0x0071
            if (r2 != 0) goto L_0x0071
        L_0x0070:
            return r1
        L_0x0071:
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r2 = r4.download
            if (r2 == 0) goto L_0x00ab
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r3 = r5.download
            if (r3 == 0) goto L_0x00ab
            int r2 = r2.getSpeed()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r3 = r5.download
            int r3 = r3.getSpeed()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L_0x00ba
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r2 = r4.download
            boolean r2 = r2.isCustom()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r3 = r5.download
            boolean r3 = r3.isCustom()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L_0x00ba
        L_0x00ab:
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r5 = r5.download
            if (r5 == 0) goto L_0x00b3
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r2 = r4.download
            if (r2 == 0) goto L_0x00ba
        L_0x00b3:
            com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean r2 = r4.download
            if (r2 == 0) goto L_0x00bb
            if (r5 == 0) goto L_0x00ba
            goto L_0x00bb
        L_0x00ba:
            r0 = r1
        L_0x00bb:
            return r0
        L_0x00bc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean.equals(java.lang.Object):boolean");
    }

    public SpeedLimitBean getDownload() {
        return this.download;
    }

    public SpeedLimitBean getUpload() {
        return this.upload;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.enable), this.upload, this.download});
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setDownload(SpeedLimitBean speedLimitBean) {
        this.download = speedLimitBean;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setUpload(SpeedLimitBean speedLimitBean) {
        this.upload = speedLimitBean;
    }
}
