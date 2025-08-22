package com.tplink.tpm5.component.more.ecomode.advanced.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.ecomode.general.repository.bo.DurationBean;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

public class EcoModeAdvancedBean implements Serializable {
    @SerializedName("can_skip_schedule")
    private Boolean canSkipSchedule;
    private DurationBean duration;
    @SerializedName("eco_mode_list")
    private List<EcoModeItemBean> ecoModeList;
    private Boolean enable;
    @SerializedName("has_set_eco_mode")
    private Boolean hasSetEcoMode;
    @SerializedName("has_set_eco_mode_auto")
    private Boolean hasSetEcoModeAuto;
    @SerializedName("is_active")
    private Boolean isActive;
    @SerializedName("is_all_set")
    private Boolean isAllSet;
    @SerializedName("power_mode")
    private PowerModeAdvancedBean powerModeBean;
    @SerializedName("system_time")
    private Long systemTime;
    private Long timeStamp;
    private Integer timezone;
    @SerializedName("tz_region")
    private String tzRegion;

    public EcoModeAdvancedBean() {
    }

    public EcoModeAdvancedBean(PowerModeAdvancedBean powerModeAdvancedBean, Boolean bool, Boolean bool2, List<EcoModeItemBean> list, Boolean bool3) {
        this.powerModeBean = powerModeAdvancedBean;
        this.enable = bool;
        this.isAllSet = bool2;
        this.ecoModeList = list;
        this.hasSetEcoModeAuto = bool3;
    }

    public EcoModeAdvancedBean(PowerModeAdvancedBean powerModeAdvancedBean, boolean z10) {
        this.powerModeBean = powerModeAdvancedBean;
        this.enable = Boolean.valueOf(z10);
    }

    public Boolean getActive() {
        return this.isActive;
    }

    public Boolean getAllSet() {
        return this.isAllSet;
    }

    public Boolean getCanSkipSchedule() {
        return this.canSkipSchedule;
    }

    public Calendar getDeviceCalendar() {
        TimeZone timeZone;
        Calendar instance = Calendar.getInstance();
        if (!(this.timezone == null || this.systemTime == null)) {
            String str = this.tzRegion;
            if (str != null) {
                timeZone = TimeZone.getTimeZone(str);
            } else {
                timeZone = TimeZone.getDefault();
                timeZone.setRawOffset(this.timezone.intValue() * 60 * 1000);
            }
            instance.setTimeZone(timeZone);
            instance.setTime(new Date(this.systemTime.longValue() * 1000));
        }
        return instance;
    }

    public DurationBean getDurationBean() {
        return this.duration;
    }

    public List<EcoModeItemBean> getEcoModeList() {
        return this.ecoModeList;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Boolean getHasSetEcoModeAuto() {
        return this.hasSetEcoModeAuto;
    }

    public PowerModeAdvancedBean getPowerModeBean() {
        return this.powerModeBean;
    }

    public Long getSystemTime() {
        return this.systemTime;
    }

    public Long getTimeStamp() {
        return this.timeStamp;
    }

    public Integer getTimezone() {
        return this.timezone;
    }

    public String getTzRegion() {
        return this.tzRegion;
    }

    public boolean isDevicePhoneTimeDifferent() {
        return this.systemTime != null && Math.abs((Calendar.getInstance().getTime().getTime() / 1000) - this.systemTime.longValue()) > 600;
    }

    public boolean isEcoAutoEnable() {
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.isAllSet)) {
            return bool.equals(this.enable);
        }
        List<EcoModeItemBean> list = this.ecoModeList;
        if (list != null && !list.isEmpty()) {
            for (EcoModeItemBean isEnable : this.ecoModeList) {
                if (Boolean.TRUE.equals(Boolean.valueOf(isEnable.isEnable()))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isEcoAutoL2OrL3() {
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(this.isActive)) {
            return false;
        }
        if (bool.equals(this.isAllSet)) {
            PowerModeAdvancedBean powerModeAdvancedBean = this.powerModeBean;
            if (powerModeAdvancedBean != null) {
                return "super_low_power".equals(powerModeAdvancedBean.getType()) || "low_power".equals(this.powerModeBean.getType());
            }
            return false;
        }
        List<EcoModeItemBean> list = this.ecoModeList;
        if (list != null && !list.isEmpty()) {
            for (EcoModeItemBean next : this.ecoModeList) {
                if (next != null && (next.isDeviceInL2() || next.isDeviceInL3())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = r4.powerModeBean;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isEcoAutoLevel2() {
        /*
            r4 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r1 = r4.isAllSet
            boolean r0 = r0.equals(r1)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0027
            java.lang.Boolean r0 = r4.isActive
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0025
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean r0 = r4.powerModeBean
            if (r0 == 0) goto L_0x0025
            java.lang.String r3 = "low_power"
            java.lang.String r0 = r0.getType()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r1 = r2
        L_0x0026:
            return r1
        L_0x0027:
            java.util.List<com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean> r0 = r4.ecoModeList
            if (r0 == 0) goto L_0x004d
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0032
            goto L_0x004d
        L_0x0032:
            java.util.List<com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean> r0 = r4.ecoModeList
            java.util.Iterator r0 = r0.iterator()
        L_0x0038:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x004d
            java.lang.Object r3 = r0.next()
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean r3 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean) r3
            if (r3 == 0) goto L_0x0038
            boolean r3 = r3.isDeviceInL2()
            if (r3 == 0) goto L_0x0038
            return r1
        L_0x004d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean.isEcoAutoLevel2():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = r4.powerModeBean;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isEcoAutoLevel3() {
        /*
            r4 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r1 = r4.isAllSet
            boolean r0 = r0.equals(r1)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0027
            java.lang.Boolean r0 = r4.isActive
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0025
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean r0 = r4.powerModeBean
            if (r0 == 0) goto L_0x0025
            java.lang.String r3 = "super_low_power"
            java.lang.String r0 = r0.getType()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r1 = r2
        L_0x0026:
            return r1
        L_0x0027:
            java.util.List<com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean> r0 = r4.ecoModeList
            if (r0 == 0) goto L_0x004d
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0032
            goto L_0x004d
        L_0x0032:
            java.util.List<com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean> r0 = r4.ecoModeList
            java.util.Iterator r0 = r0.iterator()
        L_0x0038:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x004d
            java.lang.Object r3 = r0.next()
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean r3 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean) r3
            if (r3 == 0) goto L_0x0038
            boolean r3 = r3.isDeviceInL3()
            if (r3 == 0) goto L_0x0038
            return r1
        L_0x004d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean.isEcoAutoLevel3():boolean");
    }

    public boolean isEcoLevel1() {
        PowerModeAdvancedBean powerModeAdvancedBean = this.powerModeBean;
        return powerModeAdvancedBean != null && "normal_power".equals(powerModeAdvancedBean.getType());
    }

    public boolean isEcoLevel3() {
        PowerModeAdvancedBean powerModeAdvancedBean = this.powerModeBean;
        return powerModeAdvancedBean != null && "super_low_power".equals(powerModeAdvancedBean.getType());
    }

    public boolean isHideSkip() {
        return this.timeStamp != null && (System.currentTimeMillis() - this.timeStamp.longValue()) / 1000 < 60;
    }

    public Boolean isSetEcoMode() {
        return this.hasSetEcoMode;
    }

    public void setActive(Boolean bool) {
        this.isActive = bool;
    }

    public void setAllSet(Boolean bool) {
        this.isAllSet = bool;
    }

    public void setCanSkipSchedule(Boolean bool) {
        this.canSkipSchedule = bool;
    }

    public void setDurationBean(DurationBean durationBean) {
        this.duration = durationBean;
    }

    public void setEcoMode(Boolean bool) {
        this.hasSetEcoMode = bool;
    }

    public void setEcoModeList(List<EcoModeItemBean> list) {
        this.ecoModeList = list;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setHasSetEcoModeAuto(Boolean bool) {
        this.hasSetEcoModeAuto = bool;
    }

    public void setPowerModeBean(PowerModeAdvancedBean powerModeAdvancedBean) {
        this.powerModeBean = powerModeAdvancedBean;
    }

    public void setSystemTime(Long l10) {
        this.systemTime = l10;
    }

    public void setTimeStamp(Long l10) {
        this.timeStamp = l10;
    }

    public void setTimeZone(Integer num) {
        this.timezone = num;
    }

    public void setTzRegion(String str) {
        this.tzRegion = str;
    }
}
