package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAApInterferResult;", "", "result", "", "coChannel", "adjChannel", "time", "", "(IIIJ)V", "getAdjChannel", "()I", "getCoChannel", "getResult", "getTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAApInterferResult {
    private final int adjChannel;
    private final int coChannel;
    private final int result;
    private final long time;

    public GAApInterferResult(int i10, int i11, int i12, long j10) {
        this.result = i10;
        this.coChannel = i11;
        this.adjChannel = i12;
        this.time = j10;
    }

    public static /* synthetic */ GAApInterferResult copy$default(GAApInterferResult gAApInterferResult, int i10, int i11, int i12, long j10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = gAApInterferResult.result;
        }
        if ((i13 & 2) != 0) {
            i11 = gAApInterferResult.coChannel;
        }
        int i14 = i11;
        if ((i13 & 4) != 0) {
            i12 = gAApInterferResult.adjChannel;
        }
        int i15 = i12;
        if ((i13 & 8) != 0) {
            j10 = gAApInterferResult.time;
        }
        return gAApInterferResult.copy(i10, i14, i15, j10);
    }

    public final int component1() {
        return this.result;
    }

    public final int component2() {
        return this.coChannel;
    }

    public final int component3() {
        return this.adjChannel;
    }

    public final long component4() {
        return this.time;
    }

    @NotNull
    public final GAApInterferResult copy(int i10, int i11, int i12, long j10) {
        return new GAApInterferResult(i10, i11, i12, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAApInterferResult)) {
            return false;
        }
        GAApInterferResult gAApInterferResult = (GAApInterferResult) obj;
        return this.result == gAApInterferResult.result && this.coChannel == gAApInterferResult.coChannel && this.adjChannel == gAApInterferResult.adjChannel && this.time == gAApInterferResult.time;
    }

    public final int getAdjChannel() {
        return this.adjChannel;
    }

    public final int getCoChannel() {
        return this.coChannel;
    }

    public final int getResult() {
        return this.result;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.result) * 31) + Integer.hashCode(this.coChannel)) * 31) + Integer.hashCode(this.adjChannel)) * 31) + Long.hashCode(this.time);
    }

    @NotNull
    public String toString() {
        return "GAApInterferResult(result=" + this.result + ", coChannel=" + this.coChannel + ", adjChannel=" + this.adjChannel + ", time=" + this.time + ')';
    }
}
