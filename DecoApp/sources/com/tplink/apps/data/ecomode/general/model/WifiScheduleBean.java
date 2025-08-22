package com.tplink.apps.data.ecomode.general.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0006HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006'"}, d2 = {"Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;", "Ljava/io/Serializable;", "hasSetWifiSchedule", "", "enable", "timeBegin", "", "timeEnd", "enableBand24", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEnableBand24", "setEnableBand24", "getHasSetWifiSchedule", "setHasSetWifiSchedule", "getTimeBegin", "()Ljava/lang/Integer;", "setTimeBegin", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTimeEnd", "setTimeEnd", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;", "equals", "other", "", "hashCode", "toString", "", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WifiScheduleBean implements Serializable {
    @Nullable
    private Boolean enable;
    @Nullable
    private Boolean enableBand24;
    @Nullable
    private Boolean hasSetWifiSchedule;
    @Nullable
    private Integer timeBegin;
    @Nullable
    private Integer timeEnd;

    public WifiScheduleBean() {
        this((Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Boolean) null, 31, (u) null);
    }

    public WifiScheduleBean(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool3) {
        this.hasSetWifiSchedule = bool;
        this.enable = bool2;
        this.timeBegin = num;
        this.timeEnd = num2;
        this.enableBand24 = bool3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ WifiScheduleBean(java.lang.Boolean r5, java.lang.Boolean r6, java.lang.Integer r7, java.lang.Integer r8, java.lang.Boolean r9, int r10, kotlin.jvm.internal.u r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.ecomode.general.model.WifiScheduleBean.<init>(java.lang.Boolean, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ WifiScheduleBean copy$default(WifiScheduleBean wifiScheduleBean, Boolean bool, Boolean bool2, Integer num, Integer num2, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = wifiScheduleBean.hasSetWifiSchedule;
        }
        if ((i10 & 2) != 0) {
            bool2 = wifiScheduleBean.enable;
        }
        Boolean bool4 = bool2;
        if ((i10 & 4) != 0) {
            num = wifiScheduleBean.timeBegin;
        }
        Integer num3 = num;
        if ((i10 & 8) != 0) {
            num2 = wifiScheduleBean.timeEnd;
        }
        Integer num4 = num2;
        if ((i10 & 16) != 0) {
            bool3 = wifiScheduleBean.enableBand24;
        }
        return wifiScheduleBean.copy(bool, bool4, num3, num4, bool3);
    }

    @Nullable
    public final Boolean component1() {
        return this.hasSetWifiSchedule;
    }

    @Nullable
    public final Boolean component2() {
        return this.enable;
    }

    @Nullable
    public final Integer component3() {
        return this.timeBegin;
    }

    @Nullable
    public final Integer component4() {
        return this.timeEnd;
    }

    @Nullable
    public final Boolean component5() {
        return this.enableBand24;
    }

    @NotNull
    public final WifiScheduleBean copy(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool3) {
        return new WifiScheduleBean(bool, bool2, num, num2, bool3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WifiScheduleBean)) {
            return false;
        }
        WifiScheduleBean wifiScheduleBean = (WifiScheduleBean) obj;
        return f0.g(this.hasSetWifiSchedule, wifiScheduleBean.hasSetWifiSchedule) && f0.g(this.enable, wifiScheduleBean.enable) && f0.g(this.timeBegin, wifiScheduleBean.timeBegin) && f0.g(this.timeEnd, wifiScheduleBean.timeEnd) && f0.g(this.enableBand24, wifiScheduleBean.enableBand24);
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Boolean getEnableBand24() {
        return this.enableBand24;
    }

    @Nullable
    public final Boolean getHasSetWifiSchedule() {
        return this.hasSetWifiSchedule;
    }

    @Nullable
    public final Integer getTimeBegin() {
        return this.timeBegin;
    }

    @Nullable
    public final Integer getTimeEnd() {
        return this.timeEnd;
    }

    public int hashCode() {
        Boolean bool = this.hasSetWifiSchedule;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.enable;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.timeBegin;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.timeEnd;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.enableBand24;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return hashCode4 + i10;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setEnableBand24(@Nullable Boolean bool) {
        this.enableBand24 = bool;
    }

    public final void setHasSetWifiSchedule(@Nullable Boolean bool) {
        this.hasSetWifiSchedule = bool;
    }

    public final void setTimeBegin(@Nullable Integer num) {
        this.timeBegin = num;
    }

    public final void setTimeEnd(@Nullable Integer num) {
        this.timeEnd = num;
    }

    @NotNull
    public String toString() {
        return "WifiScheduleBean(hasSetWifiSchedule=" + this.hasSetWifiSchedule + ", enable=" + this.enable + ", timeBegin=" + this.timeBegin + ", timeEnd=" + this.timeEnd + ", enableBand24=" + this.enableBand24 + ')';
    }
}
