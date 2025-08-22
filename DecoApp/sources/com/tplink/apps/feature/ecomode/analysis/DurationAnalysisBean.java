package com.tplink.apps.feature.ecomode.analysis;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/ecomode/analysis/DurationAnalysisBean;", "", "ecoModeDuration", "", "wifiScheduleDuration", "ledControlDuration", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getEcoModeDuration", "()Ljava/lang/Integer;", "setEcoModeDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getLedControlDuration", "setLedControlDuration", "getWifiScheduleDuration", "setWifiScheduleDuration", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/apps/feature/ecomode/analysis/DurationAnalysisBean;", "equals", "", "other", "hashCode", "toString", "", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DurationAnalysisBean {
    @SerializedName("eco_mode_duration")
    @Nullable
    private Integer ecoModeDuration;
    @SerializedName("led_control_duration")
    @Nullable
    private Integer ledControlDuration;
    @SerializedName("wifi_schedule_duration")
    @Nullable
    private Integer wifiScheduleDuration;

    public DurationAnalysisBean() {
        this((Integer) null, (Integer) null, (Integer) null, 7, (u) null);
    }

    public DurationAnalysisBean(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        this.ecoModeDuration = num;
        this.wifiScheduleDuration = num2;
        this.ledControlDuration = num3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DurationAnalysisBean(Integer num, Integer num2, Integer num3, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3);
    }

    public static /* synthetic */ DurationAnalysisBean copy$default(DurationAnalysisBean durationAnalysisBean, Integer num, Integer num2, Integer num3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = durationAnalysisBean.ecoModeDuration;
        }
        if ((i10 & 2) != 0) {
            num2 = durationAnalysisBean.wifiScheduleDuration;
        }
        if ((i10 & 4) != 0) {
            num3 = durationAnalysisBean.ledControlDuration;
        }
        return durationAnalysisBean.copy(num, num2, num3);
    }

    @Nullable
    public final Integer component1() {
        return this.ecoModeDuration;
    }

    @Nullable
    public final Integer component2() {
        return this.wifiScheduleDuration;
    }

    @Nullable
    public final Integer component3() {
        return this.ledControlDuration;
    }

    @NotNull
    public final DurationAnalysisBean copy(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        return new DurationAnalysisBean(num, num2, num3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DurationAnalysisBean)) {
            return false;
        }
        DurationAnalysisBean durationAnalysisBean = (DurationAnalysisBean) obj;
        return f0.g(this.ecoModeDuration, durationAnalysisBean.ecoModeDuration) && f0.g(this.wifiScheduleDuration, durationAnalysisBean.wifiScheduleDuration) && f0.g(this.ledControlDuration, durationAnalysisBean.ledControlDuration);
    }

    @Nullable
    public final Integer getEcoModeDuration() {
        return this.ecoModeDuration;
    }

    @Nullable
    public final Integer getLedControlDuration() {
        return this.ledControlDuration;
    }

    @Nullable
    public final Integer getWifiScheduleDuration() {
        return this.wifiScheduleDuration;
    }

    public int hashCode() {
        Integer num = this.ecoModeDuration;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.wifiScheduleDuration;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.ledControlDuration;
        if (num3 != null) {
            i10 = num3.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setEcoModeDuration(@Nullable Integer num) {
        this.ecoModeDuration = num;
    }

    public final void setLedControlDuration(@Nullable Integer num) {
        this.ledControlDuration = num;
    }

    public final void setWifiScheduleDuration(@Nullable Integer num) {
        this.wifiScheduleDuration = num;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
