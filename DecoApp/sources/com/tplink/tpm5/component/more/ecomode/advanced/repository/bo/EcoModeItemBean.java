package com.tplink.tpm5.component.more.ecomode.advanced.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class EcoModeItemBean implements Serializable {
    @SerializedName("can_skip_schedule")
    private Boolean canSkipSchedule;
    @SerializedName("device_id")
    private String deviceId;
    private boolean enable;
    @SerializedName("is_active")
    private Boolean isActive;
    @SerializedName("power_mode")
    private PowerModeAdvancedBean powerMode;

    public EcoModeItemBean() {
    }

    public EcoModeItemBean(String str, Boolean bool, PowerModeAdvancedBean powerModeAdvancedBean) {
        this.deviceId = str;
        this.enable = bool.booleanValue();
        this.powerMode = powerModeAdvancedBean;
    }

    public Boolean getActive() {
        return this.isActive;
    }

    public Boolean getCanSkipSchedule() {
        return this.canSkipSchedule;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public PowerModeAdvancedBean getPowerMode() {
        return this.powerMode;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r2.powerMode;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isDeviceInL2() {
        /*
            r2 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r1 = r2.isActive
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x001c
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean r0 = r2.powerMode
            if (r0 == 0) goto L_0x001c
            java.lang.String r1 = "low_power"
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x001c
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean.isDeviceInL2():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r2.powerMode;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isDeviceInL3() {
        /*
            r2 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r1 = r2.isActive
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x001c
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean r0 = r2.powerMode
            if (r0 == 0) goto L_0x001c
            java.lang.String r1 = "super_low_power"
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x001c
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean.isDeviceInL3():boolean");
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void merge(EcoModeItemBean ecoModeItemBean) {
        if (ecoModeItemBean != null) {
            this.enable = ecoModeItemBean.enable;
            this.powerMode.merge(ecoModeItemBean.powerMode);
        }
    }

    public void setActive(Boolean bool) {
        this.isActive = bool;
    }

    public void setCanSkipSchedule(Boolean bool) {
        this.canSkipSchedule = bool;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setPowerMode(PowerModeAdvancedBean powerModeAdvancedBean) {
        this.powerMode = powerModeAdvancedBean;
    }
}
