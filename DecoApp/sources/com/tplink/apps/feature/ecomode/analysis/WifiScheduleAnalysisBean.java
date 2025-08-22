package com.tplink.apps.feature.ecomode.analysis;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ>\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u0002\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u0007\u0010\t\"\u0004\b\r\u0010\u000bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/ecomode/analysis/WifiScheduleAnalysisBean;", "", "isEnable", "", "timeBegin", "", "timeEnd", "isEnableBand24", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setEnableBand24", "getTimeBegin", "()Ljava/lang/Integer;", "setTimeBegin", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTimeEnd", "setTimeEnd", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/tplink/apps/feature/ecomode/analysis/WifiScheduleAnalysisBean;", "equals", "other", "hashCode", "toString", "", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WifiScheduleAnalysisBean {
    @Nullable
    private Boolean isEnable;
    @SerializedName("enable_band2_4")
    @Nullable
    private Boolean isEnableBand24;
    @SerializedName("time_begin")
    @Nullable
    private Integer timeBegin;
    @SerializedName("time_end")
    @Nullable
    private Integer timeEnd;

    public WifiScheduleAnalysisBean() {
        this((Boolean) null, (Integer) null, (Integer) null, (Boolean) null, 15, (u) null);
    }

    public WifiScheduleAnalysisBean(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool2) {
        this.isEnable = bool;
        this.timeBegin = num;
        this.timeEnd = num2;
        this.isEnableBand24 = bool2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WifiScheduleAnalysisBean(Boolean bool, Integer num, Integer num2, Boolean bool2, int i10, u uVar) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : bool2);
    }

    public static /* synthetic */ WifiScheduleAnalysisBean copy$default(WifiScheduleAnalysisBean wifiScheduleAnalysisBean, Boolean bool, Integer num, Integer num2, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = wifiScheduleAnalysisBean.isEnable;
        }
        if ((i10 & 2) != 0) {
            num = wifiScheduleAnalysisBean.timeBegin;
        }
        if ((i10 & 4) != 0) {
            num2 = wifiScheduleAnalysisBean.timeEnd;
        }
        if ((i10 & 8) != 0) {
            bool2 = wifiScheduleAnalysisBean.isEnableBand24;
        }
        return wifiScheduleAnalysisBean.copy(bool, num, num2, bool2);
    }

    @Nullable
    public final Boolean component1() {
        return this.isEnable;
    }

    @Nullable
    public final Integer component2() {
        return this.timeBegin;
    }

    @Nullable
    public final Integer component3() {
        return this.timeEnd;
    }

    @Nullable
    public final Boolean component4() {
        return this.isEnableBand24;
    }

    @NotNull
    public final WifiScheduleAnalysisBean copy(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool2) {
        return new WifiScheduleAnalysisBean(bool, num, num2, bool2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WifiScheduleAnalysisBean)) {
            return false;
        }
        WifiScheduleAnalysisBean wifiScheduleAnalysisBean = (WifiScheduleAnalysisBean) obj;
        return f0.g(this.isEnable, wifiScheduleAnalysisBean.isEnable) && f0.g(this.timeBegin, wifiScheduleAnalysisBean.timeBegin) && f0.g(this.timeEnd, wifiScheduleAnalysisBean.timeEnd) && f0.g(this.isEnableBand24, wifiScheduleAnalysisBean.isEnableBand24);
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
        Boolean bool = this.isEnable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.timeBegin;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.timeEnd;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.isEnableBand24;
        if (bool2 != null) {
            i10 = bool2.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final Boolean isEnable() {
        return this.isEnable;
    }

    @Nullable
    public final Boolean isEnableBand24() {
        return this.isEnableBand24;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.isEnable = bool;
    }

    public final void setEnableBand24(@Nullable Boolean bool) {
        this.isEnableBand24 = bool;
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
