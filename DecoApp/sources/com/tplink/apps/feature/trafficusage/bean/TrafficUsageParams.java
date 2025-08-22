package com.tplink.apps.feature.trafficusage.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "Ljava/io/Serializable;", "periodMode", "", "startDate", "", "endDate", "(Ljava/lang/String;JLjava/lang/Long;)V", "getEndDate", "()Ljava/lang/Long;", "setEndDate", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getPeriodMode", "()Ljava/lang/String;", "setPeriodMode", "(Ljava/lang/String;)V", "getStartDate", "()J", "setStartDate", "(J)V", "component1", "component2", "component3", "copy", "(Ljava/lang/String;JLjava/lang/Long;)Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "equals", "", "other", "", "hashCode", "", "toString", "trafficusage_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrafficUsageParams implements Serializable {
    @Nullable
    private Long endDate;
    @NotNull
    private String periodMode;
    private long startDate;

    public TrafficUsageParams(@NotNull String str, long j10, @Nullable Long l10) {
        f0.p(str, "periodMode");
        this.periodMode = str;
        this.startDate = j10;
        this.endDate = l10;
    }

    public static /* synthetic */ TrafficUsageParams copy$default(TrafficUsageParams trafficUsageParams, String str, long j10, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = trafficUsageParams.periodMode;
        }
        if ((i10 & 2) != 0) {
            j10 = trafficUsageParams.startDate;
        }
        if ((i10 & 4) != 0) {
            l10 = trafficUsageParams.endDate;
        }
        return trafficUsageParams.copy(str, j10, l10);
    }

    @NotNull
    public final String component1() {
        return this.periodMode;
    }

    public final long component2() {
        return this.startDate;
    }

    @Nullable
    public final Long component3() {
        return this.endDate;
    }

    @NotNull
    public final TrafficUsageParams copy(@NotNull String str, long j10, @Nullable Long l10) {
        f0.p(str, "periodMode");
        return new TrafficUsageParams(str, j10, l10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrafficUsageParams)) {
            return false;
        }
        TrafficUsageParams trafficUsageParams = (TrafficUsageParams) obj;
        return f0.g(this.periodMode, trafficUsageParams.periodMode) && this.startDate == trafficUsageParams.startDate && f0.g(this.endDate, trafficUsageParams.endDate);
    }

    @Nullable
    public final Long getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getPeriodMode() {
        return this.periodMode;
    }

    public final long getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        int hashCode = ((this.periodMode.hashCode() * 31) + Long.hashCode(this.startDate)) * 31;
        Long l10 = this.endDate;
        return hashCode + (l10 == null ? 0 : l10.hashCode());
    }

    public final void setEndDate(@Nullable Long l10) {
        this.endDate = l10;
    }

    public final void setPeriodMode(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.periodMode = str;
    }

    public final void setStartDate(long j10) {
        this.startDate = j10;
    }

    @NotNull
    public String toString() {
        return "TrafficUsageParams(periodMode=" + this.periodMode + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ')';
    }
}
