package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAScanDeviceResult;", "", "total", "", "succeeded", "failed", "time", "(IIII)V", "getFailed", "()I", "getSucceeded", "getTime", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAScanDeviceResult {
    private final int failed;
    private final int succeeded;
    private final int time;
    private final int total;

    public GAScanDeviceResult(int i10, int i11, int i12, int i13) {
        this.total = i10;
        this.succeeded = i11;
        this.failed = i12;
        this.time = i13;
    }

    public static /* synthetic */ GAScanDeviceResult copy$default(GAScanDeviceResult gAScanDeviceResult, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gAScanDeviceResult.total;
        }
        if ((i14 & 2) != 0) {
            i11 = gAScanDeviceResult.succeeded;
        }
        if ((i14 & 4) != 0) {
            i12 = gAScanDeviceResult.failed;
        }
        if ((i14 & 8) != 0) {
            i13 = gAScanDeviceResult.time;
        }
        return gAScanDeviceResult.copy(i10, i11, i12, i13);
    }

    public final int component1() {
        return this.total;
    }

    public final int component2() {
        return this.succeeded;
    }

    public final int component3() {
        return this.failed;
    }

    public final int component4() {
        return this.time;
    }

    @NotNull
    public final GAScanDeviceResult copy(int i10, int i11, int i12, int i13) {
        return new GAScanDeviceResult(i10, i11, i12, i13);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAScanDeviceResult)) {
            return false;
        }
        GAScanDeviceResult gAScanDeviceResult = (GAScanDeviceResult) obj;
        return this.total == gAScanDeviceResult.total && this.succeeded == gAScanDeviceResult.succeeded && this.failed == gAScanDeviceResult.failed && this.time == gAScanDeviceResult.time;
    }

    public final int getFailed() {
        return this.failed;
    }

    public final int getSucceeded() {
        return this.succeeded;
    }

    public final int getTime() {
        return this.time;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.total) * 31) + Integer.hashCode(this.succeeded)) * 31) + Integer.hashCode(this.failed)) * 31) + Integer.hashCode(this.time);
    }

    @NotNull
    public String toString() {
        return "GAScanDeviceResult(total=" + this.total + ", succeeded=" + this.succeeded + ", failed=" + this.failed + ", time=" + this.time + ')';
    }
}
