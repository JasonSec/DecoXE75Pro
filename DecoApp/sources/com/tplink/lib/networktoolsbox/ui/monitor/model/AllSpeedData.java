package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J1\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\f\u0010\"¨\u0006%"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/AllSpeedData;", "Landroid/os/Parcelable;", "", "component1", "", "component2", "component3", "", "component4", "networkBandwidth", "upstreamSpeed", "downstreamSpeed", "isFailed", "copy", "", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getNetworkBandwidth", "()I", "F", "getUpstreamSpeed", "()F", "getDownstreamSpeed", "Z", "()Z", "<init>", "(IFFZ)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class AllSpeedData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<AllSpeedData> CREATOR = new Creator();
    private final float downstreamSpeed;
    private final boolean isFailed;
    private final int networkBandwidth;
    private final float upstreamSpeed;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AllSpeedData> {
        @NotNull
        public final AllSpeedData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new AllSpeedData(parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt() != 0);
        }

        @NotNull
        public final AllSpeedData[] newArray(int i10) {
            return new AllSpeedData[i10];
        }
    }

    public AllSpeedData() {
        this(0, 0.0f, 0.0f, false, 15, (u) null);
    }

    public AllSpeedData(int i10, float f10, float f11, boolean z10) {
        this.networkBandwidth = i10;
        this.upstreamSpeed = f10;
        this.downstreamSpeed = f11;
        this.isFailed = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AllSpeedData(int i10, float f10, float f11, boolean z10, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0.0f : f10, (i11 & 4) != 0 ? 0.0f : f11, (i11 & 8) != 0 ? false : z10);
    }

    public static /* synthetic */ AllSpeedData copy$default(AllSpeedData allSpeedData, int i10, float f10, float f11, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = allSpeedData.networkBandwidth;
        }
        if ((i11 & 2) != 0) {
            f10 = allSpeedData.upstreamSpeed;
        }
        if ((i11 & 4) != 0) {
            f11 = allSpeedData.downstreamSpeed;
        }
        if ((i11 & 8) != 0) {
            z10 = allSpeedData.isFailed;
        }
        return allSpeedData.copy(i10, f10, f11, z10);
    }

    public final int component1() {
        return this.networkBandwidth;
    }

    public final float component2() {
        return this.upstreamSpeed;
    }

    public final float component3() {
        return this.downstreamSpeed;
    }

    public final boolean component4() {
        return this.isFailed;
    }

    @NotNull
    public final AllSpeedData copy(int i10, float f10, float f11, boolean z10) {
        return new AllSpeedData(i10, f10, f11, z10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AllSpeedData)) {
            return false;
        }
        AllSpeedData allSpeedData = (AllSpeedData) obj;
        return this.networkBandwidth == allSpeedData.networkBandwidth && Float.compare(this.upstreamSpeed, allSpeedData.upstreamSpeed) == 0 && Float.compare(this.downstreamSpeed, allSpeedData.downstreamSpeed) == 0 && this.isFailed == allSpeedData.isFailed;
    }

    public final float getDownstreamSpeed() {
        return this.downstreamSpeed;
    }

    public final int getNetworkBandwidth() {
        return this.networkBandwidth;
    }

    public final float getUpstreamSpeed() {
        return this.upstreamSpeed;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.networkBandwidth) * 31) + Float.hashCode(this.upstreamSpeed)) * 31) + Float.hashCode(this.downstreamSpeed)) * 31;
        boolean z10 = this.isFailed;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final boolean isFailed() {
        return this.isFailed;
    }

    @NotNull
    public String toString() {
        return "AllSpeedData(networkBandwidth=" + this.networkBandwidth + ", upstreamSpeed=" + this.upstreamSpeed + ", downstreamSpeed=" + this.downstreamSpeed + ", isFailed=" + this.isFailed + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.networkBandwidth);
        parcel.writeFloat(this.upstreamSpeed);
        parcel.writeFloat(this.downstreamSpeed);
        parcel.writeInt(this.isFailed ? 1 : 0);
    }
}
