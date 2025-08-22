package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAOpenPortCheckResult;", "", "count", "", "portList", "", "time", "", "(ILjava/lang/String;J)V", "getCount", "()I", "getPortList", "()Ljava/lang/String;", "getTime", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAOpenPortCheckResult {
    private final int count;
    @NotNull
    private final String portList;
    private final long time;

    public GAOpenPortCheckResult(int i10, @NotNull String str, long j10) {
        f0.p(str, "portList");
        this.count = i10;
        this.portList = str;
        this.time = j10;
    }

    public static /* synthetic */ GAOpenPortCheckResult copy$default(GAOpenPortCheckResult gAOpenPortCheckResult, int i10, String str, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = gAOpenPortCheckResult.count;
        }
        if ((i11 & 2) != 0) {
            str = gAOpenPortCheckResult.portList;
        }
        if ((i11 & 4) != 0) {
            j10 = gAOpenPortCheckResult.time;
        }
        return gAOpenPortCheckResult.copy(i10, str, j10);
    }

    public final int component1() {
        return this.count;
    }

    @NotNull
    public final String component2() {
        return this.portList;
    }

    public final long component3() {
        return this.time;
    }

    @NotNull
    public final GAOpenPortCheckResult copy(int i10, @NotNull String str, long j10) {
        f0.p(str, "portList");
        return new GAOpenPortCheckResult(i10, str, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAOpenPortCheckResult)) {
            return false;
        }
        GAOpenPortCheckResult gAOpenPortCheckResult = (GAOpenPortCheckResult) obj;
        return this.count == gAOpenPortCheckResult.count && f0.g(this.portList, gAOpenPortCheckResult.portList) && this.time == gAOpenPortCheckResult.time;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getPortList() {
        return this.portList;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.count) * 31) + this.portList.hashCode()) * 31) + Long.hashCode(this.time);
    }

    @NotNull
    public String toString() {
        return "GAOpenPortCheckResult(count=" + this.count + ", portList=" + this.portList + ", time=" + this.time + ')';
    }
}
