package com.tplink.apps.feature.ecomode.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0018\u00010\u0012¢\u0006\u0004\b8\u00109J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0018\u00010\u0012HÆ\u0003J\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u001e\u001a\u00020\u001dHÖ\u0001J\u0013\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010.\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u00101R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010)\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010)\u001a\u0004\b4\u0010+\"\u0004\b5\u0010-R0\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010)\u001a\u0004\b6\u0010+\"\u0004\b7\u0010-¨\u0006:"}, d2 = {"Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAdvancedAnalysisBean;", "", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "that", "Lkotlin/d1;", "merge", "", "toString", "component1", "component2", "", "", "component3", "", "component4", "()Ljava/lang/Byte;", "component5", "component6", "", "component7", "type", "scheduleMode", "dailyTime", "workdayConfig", "workdayTime", "weekendTime", "customTime", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Byte;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAdvancedAnalysisBean;", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getScheduleMode", "setScheduleMode", "Ljava/util/List;", "getDailyTime", "()Ljava/util/List;", "setDailyTime", "(Ljava/util/List;)V", "Ljava/lang/Byte;", "getWorkdayConfig", "setWorkdayConfig", "(Ljava/lang/Byte;)V", "getWorkdayTime", "setWorkdayTime", "getWeekendTime", "setWeekendTime", "getCustomTime", "setCustomTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Byte;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class PowerModeAdvancedAnalysisBean {
    @SerializedName("custom_time")
    @Nullable
    private List<List<Short>> customTime;
    @SerializedName("daily_time")
    @Nullable
    private List<Short> dailyTime;
    @SerializedName("schedule_mode")
    @Nullable
    private String scheduleMode;
    @Nullable
    private String type;
    @SerializedName("weekend_time")
    @Nullable
    private List<Short> weekendTime;
    @SerializedName("workday_config")
    @Nullable
    private Byte workdayConfig;
    @SerializedName("workday_time")
    @Nullable
    private List<Short> workdayTime;

    public PowerModeAdvancedAnalysisBean() {
        this((String) null, (String) null, (List) null, (Byte) null, (List) null, (List) null, (List) null, 127, (u) null);
    }

    public PowerModeAdvancedAnalysisBean(@Nullable String str, @Nullable String str2, @Nullable List<Short> list, @Nullable Byte b10, @Nullable List<Short> list2, @Nullable List<Short> list3, @Nullable List<List<Short>> list4) {
        this.type = str;
        this.scheduleMode = str2;
        this.dailyTime = list;
        this.workdayConfig = b10;
        this.workdayTime = list2;
        this.weekendTime = list3;
        this.customTime = list4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PowerModeAdvancedAnalysisBean(java.lang.String r7, java.lang.String r8, java.util.List r9, java.lang.Byte r10, java.util.List r11, java.util.List r12, java.util.List r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.analysis.PowerModeAdvancedAnalysisBean.<init>(java.lang.String, java.lang.String, java.util.List, java.lang.Byte, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ PowerModeAdvancedAnalysisBean copy$default(PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean, String str, String str2, List<Short> list, Byte b10, List<Short> list2, List<Short> list3, List<List<Short>> list4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = powerModeAdvancedAnalysisBean.type;
        }
        if ((i10 & 2) != 0) {
            str2 = powerModeAdvancedAnalysisBean.scheduleMode;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            list = powerModeAdvancedAnalysisBean.dailyTime;
        }
        List<Short> list5 = list;
        if ((i10 & 8) != 0) {
            b10 = powerModeAdvancedAnalysisBean.workdayConfig;
        }
        Byte b11 = b10;
        if ((i10 & 16) != 0) {
            list2 = powerModeAdvancedAnalysisBean.workdayTime;
        }
        List<Short> list6 = list2;
        if ((i10 & 32) != 0) {
            list3 = powerModeAdvancedAnalysisBean.weekendTime;
        }
        List<Short> list7 = list3;
        if ((i10 & 64) != 0) {
            list4 = powerModeAdvancedAnalysisBean.customTime;
        }
        return powerModeAdvancedAnalysisBean.copy(str, str3, list5, b11, list6, list7, list4);
    }

    @Nullable
    public final String component1() {
        return this.type;
    }

    @Nullable
    public final String component2() {
        return this.scheduleMode;
    }

    @Nullable
    public final List<Short> component3() {
        return this.dailyTime;
    }

    @Nullable
    public final Byte component4() {
        return this.workdayConfig;
    }

    @Nullable
    public final List<Short> component5() {
        return this.workdayTime;
    }

    @Nullable
    public final List<Short> component6() {
        return this.weekendTime;
    }

    @Nullable
    public final List<List<Short>> component7() {
        return this.customTime;
    }

    @NotNull
    public final PowerModeAdvancedAnalysisBean copy(@Nullable String str, @Nullable String str2, @Nullable List<Short> list, @Nullable Byte b10, @Nullable List<Short> list2, @Nullable List<Short> list3, @Nullable List<List<Short>> list4) {
        return new PowerModeAdvancedAnalysisBean(str, str2, list, b10, list2, list3, list4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PowerModeAdvancedAnalysisBean)) {
            return false;
        }
        PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean = (PowerModeAdvancedAnalysisBean) obj;
        return f0.g(this.type, powerModeAdvancedAnalysisBean.type) && f0.g(this.scheduleMode, powerModeAdvancedAnalysisBean.scheduleMode) && f0.g(this.dailyTime, powerModeAdvancedAnalysisBean.dailyTime) && f0.g(this.workdayConfig, powerModeAdvancedAnalysisBean.workdayConfig) && f0.g(this.workdayTime, powerModeAdvancedAnalysisBean.workdayTime) && f0.g(this.weekendTime, powerModeAdvancedAnalysisBean.weekendTime) && f0.g(this.customTime, powerModeAdvancedAnalysisBean.customTime);
    }

    @Nullable
    public final List<List<Short>> getCustomTime() {
        return this.customTime;
    }

    @Nullable
    public final List<Short> getDailyTime() {
        return this.dailyTime;
    }

    @Nullable
    public final String getScheduleMode() {
        return this.scheduleMode;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final List<Short> getWeekendTime() {
        return this.weekendTime;
    }

    @Nullable
    public final Byte getWorkdayConfig() {
        return this.workdayConfig;
    }

    @Nullable
    public final List<Short> getWorkdayTime() {
        return this.workdayTime;
    }

    public int hashCode() {
        String str = this.type;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scheduleMode;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Short> list = this.dailyTime;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Byte b10 = this.workdayConfig;
        int hashCode4 = (hashCode3 + (b10 == null ? 0 : b10.hashCode())) * 31;
        List<Short> list2 = this.workdayTime;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Short> list3 = this.weekendTime;
        int hashCode6 = (hashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<List<Short>> list4 = this.customTime;
        if (list4 != null) {
            i10 = list4.hashCode();
        }
        return hashCode6 + i10;
    }

    public final void merge(@NotNull PowerModeBean powerModeBean) {
        f0.p(powerModeBean, "that");
        if (powerModeBean.getType() != null) {
            this.type = powerModeBean.getType();
        }
        if (powerModeBean.getScheduleMode() != null) {
            this.scheduleMode = powerModeBean.getScheduleMode();
        }
        if (powerModeBean.getDailyTime() != null) {
            this.dailyTime = powerModeBean.getDailyTime();
        }
        if (powerModeBean.getWorkdayTime() != null) {
            this.workdayTime = powerModeBean.getWorkdayTime();
        }
        if (powerModeBean.getWeekendTime() != null) {
            this.weekendTime = powerModeBean.getWeekendTime();
        }
        if (powerModeBean.getWorkdayConfig() != null) {
            this.workdayConfig = powerModeBean.getWorkdayConfig();
        }
        if (powerModeBean.getCustomTime() != null) {
            this.customTime = powerModeBean.getCustomTime();
        }
    }

    public final void setCustomTime(@Nullable List<List<Short>> list) {
        this.customTime = list;
    }

    public final void setDailyTime(@Nullable List<Short> list) {
        this.dailyTime = list;
    }

    public final void setScheduleMode(@Nullable String str) {
        this.scheduleMode = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setWeekendTime(@Nullable List<Short> list) {
        this.weekendTime = list;
    }

    public final void setWorkdayConfig(@Nullable Byte b10) {
        this.workdayConfig = b10;
    }

    public final void setWorkdayTime(@Nullable List<Short> list) {
        this.workdayTime = list;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
