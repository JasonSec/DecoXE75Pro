package com.tplink.apps.feature.ecomode.analysis;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\b\u0010 \u001a\u00020!H\u0016R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/ecomode/analysis/LedControlAnalysisBean;", "", "enable", "", "enableNightMode", "timeBegin", "", "timeEnd", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEnableNightMode", "setEnableNightMode", "getTimeBegin", "()Ljava/lang/Integer;", "setTimeBegin", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTimeEnd", "setTimeEnd", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/apps/feature/ecomode/analysis/LedControlAnalysisBean;", "equals", "other", "hashCode", "toString", "", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LedControlAnalysisBean {
    @Nullable
    private Boolean enable;
    @SerializedName("enable_night_mode")
    @Nullable
    private Boolean enableNightMode;
    @SerializedName("time_begin")
    @Nullable
    private Integer timeBegin;
    @SerializedName("time_end")
    @Nullable
    private Integer timeEnd;

    public LedControlAnalysisBean() {
        this((Boolean) null, (Boolean) null, (Integer) null, (Integer) null, 15, (u) null);
    }

    public LedControlAnalysisBean(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Integer num2) {
        this.enable = bool;
        this.enableNightMode = bool2;
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LedControlAnalysisBean(Boolean bool, Boolean bool2, Integer num, Integer num2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : num2);
    }

    public static /* synthetic */ LedControlAnalysisBean copy$default(LedControlAnalysisBean ledControlAnalysisBean, Boolean bool, Boolean bool2, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = ledControlAnalysisBean.enable;
        }
        if ((i10 & 2) != 0) {
            bool2 = ledControlAnalysisBean.enableNightMode;
        }
        if ((i10 & 4) != 0) {
            num = ledControlAnalysisBean.timeBegin;
        }
        if ((i10 & 8) != 0) {
            num2 = ledControlAnalysisBean.timeEnd;
        }
        return ledControlAnalysisBean.copy(bool, bool2, num, num2);
    }

    @Nullable
    public final Boolean component1() {
        return this.enable;
    }

    @Nullable
    public final Boolean component2() {
        return this.enableNightMode;
    }

    @Nullable
    public final Integer component3() {
        return this.timeBegin;
    }

    @Nullable
    public final Integer component4() {
        return this.timeEnd;
    }

    @NotNull
    public final LedControlAnalysisBean copy(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Integer num2) {
        return new LedControlAnalysisBean(bool, bool2, num, num2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LedControlAnalysisBean)) {
            return false;
        }
        LedControlAnalysisBean ledControlAnalysisBean = (LedControlAnalysisBean) obj;
        return f0.g(this.enable, ledControlAnalysisBean.enable) && f0.g(this.enableNightMode, ledControlAnalysisBean.enableNightMode) && f0.g(this.timeBegin, ledControlAnalysisBean.timeBegin) && f0.g(this.timeEnd, ledControlAnalysisBean.timeEnd);
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Boolean getEnableNightMode() {
        return this.enableNightMode;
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
        Boolean bool = this.enable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.enableNightMode;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.timeBegin;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.timeEnd;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return hashCode3 + i10;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setEnableNightMode(@Nullable Boolean bool) {
        this.enableNightMode = bool;
    }

    public final void setTimeBegin(@Nullable Integer num) {
        this.timeBegin = num;
    }

    public final void setTimeEnd(@Nullable Integer num) {
        this.timeEnd = num;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
