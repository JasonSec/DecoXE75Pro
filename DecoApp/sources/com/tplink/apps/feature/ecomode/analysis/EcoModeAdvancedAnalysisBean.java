package com.tplink.apps.feature.ecomode.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.ecomode.advanced.model.DurationBean;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u001f\u0010 B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001f\u0010!B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010\"B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010#B\u0013\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001f\u0010$B'\b\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010%B\u001d\b\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001f\u0010&J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\fJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0012\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0014\u001a\u00020\u0013H\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/ecomode/analysis/EcoModeAdvancedAnalysisBean;", "", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "powerMode", "Lkotlin/d1;", "setAnalysisPowerType", "", "isEnable", "()Ljava/lang/Boolean;", "enable", "setEnable", "(Ljava/lang/Boolean;)V", "Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "getDuration", "duration", "setDuration", "Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAdvancedAnalysisBean;", "getPowerMode", "setPowerMode", "", "toString", "type", "Ljava/lang/String;", "deviceId", "deviceModel", "Ljava/lang/Boolean;", "Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAdvancedAnalysisBean;", "", "version", "Ljava/lang/Integer;", "<init>", "()V", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;ZLcom/tplink/apps/data/ecomode/advanced/model/DurationBean;)V", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Boolean;)V", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Boolean;I)V", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeAdvancedAnalysisBean {
    @Nullable
    private String deviceId;
    @SerializedName("device_model")
    @Nullable
    private String deviceModel;
    @Nullable
    private DurationBean duration;
    @Nullable
    private Boolean enable;
    @SerializedName("power_mode")
    @Nullable
    private PowerModeAdvancedAnalysisBean powerMode;
    @Nullable
    private String type;
    @Nullable
    private Integer version;

    public EcoModeAdvancedAnalysisBean() {
    }

    public EcoModeAdvancedAnalysisBean(@Nullable PowerModeBean powerModeBean, @Nullable Boolean bool) {
        setAnalysisPowerType(powerModeBean);
        this.enable = bool;
    }

    public EcoModeAdvancedAnalysisBean(@Nullable PowerModeBean powerModeBean, @Nullable Boolean bool, int i10) {
        setAnalysisPowerType(powerModeBean);
        this.enable = bool;
        this.version = Integer.valueOf(i10);
    }

    public EcoModeAdvancedAnalysisBean(@Nullable PowerModeBean powerModeBean, boolean z10, @Nullable DurationBean durationBean) {
        setAnalysisPowerType(powerModeBean);
        this.enable = Boolean.valueOf(z10);
        this.duration = durationBean;
    }

    public EcoModeAdvancedAnalysisBean(@Nullable String str) {
        this.type = str;
    }

    public EcoModeAdvancedAnalysisBean(@Nullable String str, @Nullable Boolean bool, @Nullable PowerModeBean powerModeBean) {
        this.deviceModel = str;
        this.enable = bool;
        setAnalysisPowerType(powerModeBean);
    }

    public EcoModeAdvancedAnalysisBean(@Nullable String str, @Nullable String str2) {
        this.deviceId = str;
        this.type = str2;
    }

    private final void setAnalysisPowerType(PowerModeBean powerModeBean) {
        if (powerModeBean != null) {
            if (this.powerMode == null) {
                this.powerMode = new PowerModeAdvancedAnalysisBean((String) null, (String) null, (List) null, (Byte) null, (List) null, (List) null, (List) null, 127, (u) null);
            }
            PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean = this.powerMode;
            f0.m(powerModeAdvancedAnalysisBean);
            powerModeAdvancedAnalysisBean.setType(powerModeBean.getType());
            PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean2 = this.powerMode;
            f0.m(powerModeAdvancedAnalysisBean2);
            powerModeAdvancedAnalysisBean2.setScheduleMode(powerModeBean.getScheduleMode());
            String scheduleMode = powerModeBean.getScheduleMode();
            if (scheduleMode != null) {
                int hashCode = scheduleMode.hashCode();
                if (hashCode != -1349088399) {
                    if (hashCode != 95346201) {
                        if (hashCode == 1525159659 && scheduleMode.equals("workday")) {
                            PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean3 = this.powerMode;
                            f0.m(powerModeAdvancedAnalysisBean3);
                            powerModeAdvancedAnalysisBean3.setWorkdayTime(powerModeBean.getWorkdayTime());
                            PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean4 = this.powerMode;
                            f0.m(powerModeAdvancedAnalysisBean4);
                            powerModeAdvancedAnalysisBean4.setWeekendTime(powerModeBean.getWeekendTime());
                            PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean5 = this.powerMode;
                            f0.m(powerModeAdvancedAnalysisBean5);
                            powerModeAdvancedAnalysisBean5.setWorkdayConfig(powerModeBean.getWorkdayConfig());
                        }
                    } else if (scheduleMode.equals("daily")) {
                        PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean6 = this.powerMode;
                        f0.m(powerModeAdvancedAnalysisBean6);
                        powerModeAdvancedAnalysisBean6.setDailyTime(powerModeBean.getDailyTime());
                    }
                } else if (scheduleMode.equals("custom")) {
                    PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean7 = this.powerMode;
                    f0.m(powerModeAdvancedAnalysisBean7);
                    powerModeAdvancedAnalysisBean7.setCustomTime(powerModeBean.getCustomTime());
                }
            }
        }
    }

    @Nullable
    public final DurationBean getDuration() {
        return this.duration;
    }

    @Nullable
    public final PowerModeAdvancedAnalysisBean getPowerMode() {
        return this.powerMode;
    }

    @Nullable
    public final Boolean isEnable() {
        return this.enable;
    }

    public final void setDuration(@Nullable DurationBean durationBean) {
        this.duration = durationBean;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setPowerMode(@Nullable PowerModeAdvancedAnalysisBean powerModeAdvancedAnalysisBean) {
        this.powerMode = powerModeAdvancedAnalysisBean;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
