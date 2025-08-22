package com.tplink.apps.feature.ecomode.analysis;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\b\u0010\u001c\u001a\u00020\u0003H\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAnalysisBean;", "", "type", "", "timeBegin", "", "timeEnd", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getTimeBegin", "()Ljava/lang/Integer;", "setTimeBegin", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTimeEnd", "setTimeEnd", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/apps/feature/ecomode/analysis/PowerModeAnalysisBean;", "equals", "", "other", "hashCode", "toString", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PowerModeAnalysisBean {
    @SerializedName("time_begin")
    @Nullable
    private Integer timeBegin;
    @SerializedName("time_end")
    @Nullable
    private Integer timeEnd;
    @Nullable
    private String type;

    public PowerModeAnalysisBean() {
        this((String) null, (Integer) null, (Integer) null, 7, (u) null);
    }

    public PowerModeAnalysisBean(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        this.type = str;
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PowerModeAnalysisBean(String str, Integer num, Integer num2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2);
    }

    public static /* synthetic */ PowerModeAnalysisBean copy$default(PowerModeAnalysisBean powerModeAnalysisBean, String str, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = powerModeAnalysisBean.type;
        }
        if ((i10 & 2) != 0) {
            num = powerModeAnalysisBean.timeBegin;
        }
        if ((i10 & 4) != 0) {
            num2 = powerModeAnalysisBean.timeEnd;
        }
        return powerModeAnalysisBean.copy(str, num, num2);
    }

    @Nullable
    public final String component1() {
        return this.type;
    }

    @Nullable
    public final Integer component2() {
        return this.timeBegin;
    }

    @Nullable
    public final Integer component3() {
        return this.timeEnd;
    }

    @NotNull
    public final PowerModeAnalysisBean copy(@Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        return new PowerModeAnalysisBean(str, num, num2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PowerModeAnalysisBean)) {
            return false;
        }
        PowerModeAnalysisBean powerModeAnalysisBean = (PowerModeAnalysisBean) obj;
        return f0.g(this.type, powerModeAnalysisBean.type) && f0.g(this.timeBegin, powerModeAnalysisBean.timeBegin) && f0.g(this.timeEnd, powerModeAnalysisBean.timeEnd);
    }

    @Nullable
    public final Integer getTimeBegin() {
        return this.timeBegin;
    }

    @Nullable
    public final Integer getTimeEnd() {
        return this.timeEnd;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.timeBegin;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.timeEnd;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setTimeBegin(@Nullable Integer num) {
        this.timeBegin = num;
    }

    public final void setTimeEnd(@Nullable Integer num) {
        this.timeEnd = num;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
