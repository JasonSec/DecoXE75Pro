package com.tplink.apps.feature.ecomode.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.ecomode.advanced.model.DurationBean;
import com.tplink.apps.data.ecomode.general.model.LedControlBean;
import com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean;
import com.tplink.apps.data.ecomode.general.model.WifiScheduleBean;
import com.tplink.apps.data.ecomode.general.model.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0005\b\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bB\u0010CB'\b\u0016\u0012\b\u0010E\u001a\u0004\u0018\u00010D\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bB\u0010FB1\b\u0016\u0012\b\u0010E\u001a\u0004\u0018\u00010D\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bB\u0010GB'\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bB\u0010HJ\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0014\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJX\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\t\u0010#\u001a\u00020\u001bHÖ\u0001J\u0013\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u001e\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010)R$\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010>\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010A¨\u0006I"}, d2 = {"Lcom/tplink/apps/feature/ecomode/analysis/EcoModeGeneralAnalysisBean;", "", "Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "duration", "Lcom/tplink/apps/feature/ecomode/analysis/DurationAnalysisBean;", "getEcoModeDuration", "Lcom/tplink/apps/data/ecomode/general/model/PowerModeGeneralBean;", "powerMode", "Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAnalysisBean;", "getEcoModePowerMode", "Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;", "wifiSchedule", "Lcom/tplink/apps/feature/ecomode/analysis/WifiScheduleAnalysisBean;", "initWifiSchedule", "Lcom/tplink/apps/data/ecomode/general/model/LedControlBean;", "ledBean", "Lcom/tplink/apps/feature/ecomode/analysis/LedControlAnalysisBean;", "initLedControl", "", "toString", "", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "component4", "component5", "", "component6", "()Ljava/lang/Integer;", "enable", "ledControl", "version", "copy", "(Ljava/lang/Boolean;Lcom/tplink/apps/feature/ecomode/analysis/DurationAnalysisBean;Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAnalysisBean;Lcom/tplink/apps/feature/ecomode/analysis/WifiScheduleAnalysisBean;Lcom/tplink/apps/feature/ecomode/analysis/LedControlAnalysisBean;Ljava/lang/Integer;)Lcom/tplink/apps/feature/ecomode/analysis/EcoModeGeneralAnalysisBean;", "hashCode", "other", "equals", "Ljava/lang/Boolean;", "getEnable", "setEnable", "(Ljava/lang/Boolean;)V", "Lcom/tplink/apps/feature/ecomode/analysis/DurationAnalysisBean;", "getDuration", "()Lcom/tplink/apps/feature/ecomode/analysis/DurationAnalysisBean;", "setDuration", "(Lcom/tplink/apps/feature/ecomode/analysis/DurationAnalysisBean;)V", "Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAnalysisBean;", "getPowerMode", "()Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAnalysisBean;", "setPowerMode", "(Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAnalysisBean;)V", "Lcom/tplink/apps/feature/ecomode/analysis/WifiScheduleAnalysisBean;", "getWifiSchedule", "()Lcom/tplink/apps/feature/ecomode/analysis/WifiScheduleAnalysisBean;", "setWifiSchedule", "(Lcom/tplink/apps/feature/ecomode/analysis/WifiScheduleAnalysisBean;)V", "Lcom/tplink/apps/feature/ecomode/analysis/LedControlAnalysisBean;", "getLedControl", "()Lcom/tplink/apps/feature/ecomode/analysis/LedControlAnalysisBean;", "setLedControl", "(Lcom/tplink/apps/feature/ecomode/analysis/LedControlAnalysisBean;)V", "Ljava/lang/Integer;", "getVersion", "setVersion", "(Ljava/lang/Integer;)V", "<init>", "(Ljava/lang/Boolean;Lcom/tplink/apps/feature/ecomode/analysis/DurationAnalysisBean;Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAnalysisBean;Lcom/tplink/apps/feature/ecomode/analysis/WifiScheduleAnalysisBean;Lcom/tplink/apps/feature/ecomode/analysis/LedControlAnalysisBean;Ljava/lang/Integer;)V", "Lcom/tplink/apps/data/ecomode/general/model/a;", "ecoMode", "(Lcom/tplink/apps/data/ecomode/general/model/a;Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;Lcom/tplink/apps/data/ecomode/general/model/LedControlBean;)V", "(Lcom/tplink/apps/data/ecomode/general/model/a;Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;Lcom/tplink/apps/data/ecomode/general/model/LedControlBean;Ljava/lang/Integer;)V", "(Lcom/tplink/apps/data/ecomode/general/model/PowerModeGeneralBean;Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;Lcom/tplink/apps/data/ecomode/general/model/LedControlBean;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeGeneralAnalysisBean {
    @Nullable
    private DurationAnalysisBean duration;
    @Nullable
    private Boolean enable;
    @SerializedName("led_control")
    @Nullable
    private LedControlAnalysisBean ledControl;
    @SerializedName("power_mode")
    @Nullable
    private PowerModeAnalysisBean powerMode;
    @Nullable
    private Integer version;
    @SerializedName("wifi_schedule")
    @Nullable
    private WifiScheduleAnalysisBean wifiSchedule;

    public EcoModeGeneralAnalysisBean() {
        this((Boolean) null, (DurationAnalysisBean) null, (PowerModeAnalysisBean) null, (WifiScheduleAnalysisBean) null, (LedControlAnalysisBean) null, (Integer) null, 63, (u) null);
    }

    public EcoModeGeneralAnalysisBean(@Nullable PowerModeGeneralBean powerModeGeneralBean, @Nullable WifiScheduleBean wifiScheduleBean, @Nullable LedControlBean ledControlBean) {
        this((Boolean) null, (DurationAnalysisBean) null, (PowerModeAnalysisBean) null, (WifiScheduleAnalysisBean) null, (LedControlAnalysisBean) null, (Integer) null, 63, (u) null);
        this.powerMode = getEcoModePowerMode(powerModeGeneralBean);
        this.wifiSchedule = initWifiSchedule(wifiScheduleBean);
        this.ledControl = initLedControl(ledControlBean);
    }

    public EcoModeGeneralAnalysisBean(@Nullable a aVar, @Nullable WifiScheduleBean wifiScheduleBean, @Nullable LedControlBean ledControlBean) {
        this((Boolean) null, (DurationAnalysisBean) null, (PowerModeAnalysisBean) null, (WifiScheduleAnalysisBean) null, (LedControlAnalysisBean) null, (Integer) null, 63, (u) null);
        if (aVar != null) {
            this.enable = aVar.h();
            this.duration = getEcoModeDuration(aVar.g());
            this.powerMode = getEcoModePowerMode(aVar.j());
        }
        this.wifiSchedule = initWifiSchedule(wifiScheduleBean);
        this.ledControl = initLedControl(ledControlBean);
    }

    public EcoModeGeneralAnalysisBean(@Nullable a aVar, @Nullable WifiScheduleBean wifiScheduleBean, @Nullable LedControlBean ledControlBean, @Nullable Integer num) {
        this((Boolean) null, (DurationAnalysisBean) null, (PowerModeAnalysisBean) null, (WifiScheduleAnalysisBean) null, (LedControlAnalysisBean) null, (Integer) null, 63, (u) null);
        if (aVar != null) {
            this.enable = aVar.h();
            this.duration = getEcoModeDuration(aVar.g());
            this.powerMode = getEcoModePowerMode(aVar.j());
        }
        this.wifiSchedule = initWifiSchedule(wifiScheduleBean);
        this.ledControl = initLedControl(ledControlBean);
        this.version = num;
    }

    public EcoModeGeneralAnalysisBean(@Nullable Boolean bool, @Nullable DurationAnalysisBean durationAnalysisBean, @Nullable PowerModeAnalysisBean powerModeAnalysisBean, @Nullable WifiScheduleAnalysisBean wifiScheduleAnalysisBean, @Nullable LedControlAnalysisBean ledControlAnalysisBean, @Nullable Integer num) {
        this.enable = bool;
        this.duration = durationAnalysisBean;
        this.powerMode = powerModeAnalysisBean;
        this.wifiSchedule = wifiScheduleAnalysisBean;
        this.ledControl = ledControlAnalysisBean;
        this.version = num;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ EcoModeGeneralAnalysisBean(java.lang.Boolean r6, com.tplink.apps.feature.ecomode.analysis.DurationAnalysisBean r7, com.tplink.apps.feature.ecomode.analysis.PowerModeAnalysisBean r8, com.tplink.apps.feature.ecomode.analysis.WifiScheduleAnalysisBean r9, com.tplink.apps.feature.ecomode.analysis.LedControlAnalysisBean r10, java.lang.Integer r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.analysis.EcoModeGeneralAnalysisBean.<init>(java.lang.Boolean, com.tplink.apps.feature.ecomode.analysis.DurationAnalysisBean, com.tplink.apps.feature.ecomode.analysis.PowerModeAnalysisBean, com.tplink.apps.feature.ecomode.analysis.WifiScheduleAnalysisBean, com.tplink.apps.feature.ecomode.analysis.LedControlAnalysisBean, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ EcoModeGeneralAnalysisBean copy$default(EcoModeGeneralAnalysisBean ecoModeGeneralAnalysisBean, Boolean bool, DurationAnalysisBean durationAnalysisBean, PowerModeAnalysisBean powerModeAnalysisBean, WifiScheduleAnalysisBean wifiScheduleAnalysisBean, LedControlAnalysisBean ledControlAnalysisBean, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = ecoModeGeneralAnalysisBean.enable;
        }
        if ((i10 & 2) != 0) {
            durationAnalysisBean = ecoModeGeneralAnalysisBean.duration;
        }
        DurationAnalysisBean durationAnalysisBean2 = durationAnalysisBean;
        if ((i10 & 4) != 0) {
            powerModeAnalysisBean = ecoModeGeneralAnalysisBean.powerMode;
        }
        PowerModeAnalysisBean powerModeAnalysisBean2 = powerModeAnalysisBean;
        if ((i10 & 8) != 0) {
            wifiScheduleAnalysisBean = ecoModeGeneralAnalysisBean.wifiSchedule;
        }
        WifiScheduleAnalysisBean wifiScheduleAnalysisBean2 = wifiScheduleAnalysisBean;
        if ((i10 & 16) != 0) {
            ledControlAnalysisBean = ecoModeGeneralAnalysisBean.ledControl;
        }
        LedControlAnalysisBean ledControlAnalysisBean2 = ledControlAnalysisBean;
        if ((i10 & 32) != 0) {
            num = ecoModeGeneralAnalysisBean.version;
        }
        return ecoModeGeneralAnalysisBean.copy(bool, durationAnalysisBean2, powerModeAnalysisBean2, wifiScheduleAnalysisBean2, ledControlAnalysisBean2, num);
    }

    private final DurationAnalysisBean getEcoModeDuration(DurationBean durationBean) {
        if (durationBean == null) {
            return null;
        }
        DurationAnalysisBean durationAnalysisBean = new DurationAnalysisBean((Integer) null, (Integer) null, (Integer) null, 7, (u) null);
        durationAnalysisBean.setEcoModeDuration(durationBean.getEcoModeDuration());
        durationAnalysisBean.setWifiScheduleDuration(durationBean.getWifiScheduleDuration());
        durationAnalysisBean.setLedControlDuration(durationBean.getLedControlDuration());
        return durationAnalysisBean;
    }

    private final PowerModeAnalysisBean getEcoModePowerMode(PowerModeGeneralBean powerModeGeneralBean) {
        if (powerModeGeneralBean == null) {
            return null;
        }
        PowerModeAnalysisBean powerModeAnalysisBean = new PowerModeAnalysisBean((String) null, (Integer) null, (Integer) null, 7, (u) null);
        powerModeAnalysisBean.setType(powerModeGeneralBean.getType());
        if (!f0.g("normal_power", powerModeGeneralBean.getType()) && !f0.g("all_day", powerModeGeneralBean.getScheduleMode())) {
            powerModeAnalysisBean.setTimeBegin(powerModeGeneralBean.getTimeBegin());
            powerModeAnalysisBean.setTimeEnd(powerModeGeneralBean.getTimeEnd());
        }
        return powerModeAnalysisBean;
    }

    private final LedControlAnalysisBean initLedControl(LedControlBean ledControlBean) {
        if (ledControlBean == null) {
            return null;
        }
        LedControlAnalysisBean ledControlAnalysisBean = new LedControlAnalysisBean((Boolean) null, (Boolean) null, (Integer) null, (Integer) null, 15, (u) null);
        ledControlAnalysisBean.setEnable(ledControlBean.getEnable());
        ledControlAnalysisBean.setEnableNightMode(ledControlBean.getEnableNightMode());
        if (f0.g(Boolean.TRUE, ledControlBean.getEnableNightMode())) {
            ledControlAnalysisBean.setTimeBegin(ledControlBean.getTimeBegin());
            ledControlAnalysisBean.setTimeEnd(ledControlBean.getTimeEnd());
        }
        return ledControlAnalysisBean;
    }

    private final WifiScheduleAnalysisBean initWifiSchedule(WifiScheduleBean wifiScheduleBean) {
        if (wifiScheduleBean == null) {
            return null;
        }
        WifiScheduleAnalysisBean wifiScheduleAnalysisBean = new WifiScheduleAnalysisBean((Boolean) null, (Integer) null, (Integer) null, (Boolean) null, 15, (u) null);
        wifiScheduleAnalysisBean.setEnable(wifiScheduleBean.getEnable());
        if (f0.g(wifiScheduleBean.getEnable(), Boolean.TRUE)) {
            wifiScheduleAnalysisBean.setTimeBegin(wifiScheduleBean.getTimeBegin());
            wifiScheduleAnalysisBean.setTimeEnd(wifiScheduleBean.getTimeEnd());
            wifiScheduleAnalysisBean.setEnableBand24(wifiScheduleBean.getEnableBand24());
        }
        return wifiScheduleAnalysisBean;
    }

    @Nullable
    public final Boolean component1() {
        return this.enable;
    }

    @Nullable
    public final DurationAnalysisBean component2() {
        return this.duration;
    }

    @Nullable
    public final PowerModeAnalysisBean component3() {
        return this.powerMode;
    }

    @Nullable
    public final WifiScheduleAnalysisBean component4() {
        return this.wifiSchedule;
    }

    @Nullable
    public final LedControlAnalysisBean component5() {
        return this.ledControl;
    }

    @Nullable
    public final Integer component6() {
        return this.version;
    }

    @NotNull
    public final EcoModeGeneralAnalysisBean copy(@Nullable Boolean bool, @Nullable DurationAnalysisBean durationAnalysisBean, @Nullable PowerModeAnalysisBean powerModeAnalysisBean, @Nullable WifiScheduleAnalysisBean wifiScheduleAnalysisBean, @Nullable LedControlAnalysisBean ledControlAnalysisBean, @Nullable Integer num) {
        return new EcoModeGeneralAnalysisBean(bool, durationAnalysisBean, powerModeAnalysisBean, wifiScheduleAnalysisBean, ledControlAnalysisBean, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcoModeGeneralAnalysisBean)) {
            return false;
        }
        EcoModeGeneralAnalysisBean ecoModeGeneralAnalysisBean = (EcoModeGeneralAnalysisBean) obj;
        return f0.g(this.enable, ecoModeGeneralAnalysisBean.enable) && f0.g(this.duration, ecoModeGeneralAnalysisBean.duration) && f0.g(this.powerMode, ecoModeGeneralAnalysisBean.powerMode) && f0.g(this.wifiSchedule, ecoModeGeneralAnalysisBean.wifiSchedule) && f0.g(this.ledControl, ecoModeGeneralAnalysisBean.ledControl) && f0.g(this.version, ecoModeGeneralAnalysisBean.version);
    }

    @Nullable
    public final DurationAnalysisBean getDuration() {
        return this.duration;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final LedControlAnalysisBean getLedControl() {
        return this.ledControl;
    }

    @Nullable
    public final PowerModeAnalysisBean getPowerMode() {
        return this.powerMode;
    }

    @Nullable
    public final Integer getVersion() {
        return this.version;
    }

    @Nullable
    public final WifiScheduleAnalysisBean getWifiSchedule() {
        return this.wifiSchedule;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        DurationAnalysisBean durationAnalysisBean = this.duration;
        int hashCode2 = (hashCode + (durationAnalysisBean == null ? 0 : durationAnalysisBean.hashCode())) * 31;
        PowerModeAnalysisBean powerModeAnalysisBean = this.powerMode;
        int hashCode3 = (hashCode2 + (powerModeAnalysisBean == null ? 0 : powerModeAnalysisBean.hashCode())) * 31;
        WifiScheduleAnalysisBean wifiScheduleAnalysisBean = this.wifiSchedule;
        int hashCode4 = (hashCode3 + (wifiScheduleAnalysisBean == null ? 0 : wifiScheduleAnalysisBean.hashCode())) * 31;
        LedControlAnalysisBean ledControlAnalysisBean = this.ledControl;
        int hashCode5 = (hashCode4 + (ledControlAnalysisBean == null ? 0 : ledControlAnalysisBean.hashCode())) * 31;
        Integer num = this.version;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode5 + i10;
    }

    public final void setDuration(@Nullable DurationAnalysisBean durationAnalysisBean) {
        this.duration = durationAnalysisBean;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setLedControl(@Nullable LedControlAnalysisBean ledControlAnalysisBean) {
        this.ledControl = ledControlAnalysisBean;
    }

    public final void setPowerMode(@Nullable PowerModeAnalysisBean powerModeAnalysisBean) {
        this.powerMode = powerModeAnalysisBean;
    }

    public final void setVersion(@Nullable Integer num) {
        this.version = num;
    }

    public final void setWifiSchedule(@Nullable WifiScheduleAnalysisBean wifiScheduleAnalysisBean) {
        this.wifiSchedule = wifiScheduleAnalysisBean;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
