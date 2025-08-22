package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\u0010\u001a\u00020\nHÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAPingData;", "Landroid/os/Parcelable;", "", "component1", "component2", "ping", "gateway", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "F", "getPing", "()F", "getGateway", "<init>", "(FF)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class GAPingData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<GAPingData> CREATOR = new Creator();
    private final float gateway;
    private final float ping;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GAPingData> {
        @NotNull
        public final GAPingData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new GAPingData(parcel.readFloat(), parcel.readFloat());
        }

        @NotNull
        public final GAPingData[] newArray(int i10) {
            return new GAPingData[i10];
        }
    }

    public GAPingData() {
        this(0.0f, 0.0f, 3, (u) null);
    }

    public GAPingData(float f10, float f11) {
        this.ping = f10;
        this.gateway = f11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GAPingData(float f10, float f11, int i10, u uVar) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11);
    }

    public static /* synthetic */ GAPingData copy$default(GAPingData gAPingData, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = gAPingData.ping;
        }
        if ((i10 & 2) != 0) {
            f11 = gAPingData.gateway;
        }
        return gAPingData.copy(f10, f11);
    }

    public final float component1() {
        return this.ping;
    }

    public final float component2() {
        return this.gateway;
    }

    @NotNull
    public final GAPingData copy(float f10, float f11) {
        return new GAPingData(f10, f11);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAPingData)) {
            return false;
        }
        GAPingData gAPingData = (GAPingData) obj;
        return Float.compare(this.ping, gAPingData.ping) == 0 && Float.compare(this.gateway, gAPingData.gateway) == 0;
    }

    public final float getGateway() {
        return this.gateway;
    }

    public final float getPing() {
        return this.ping;
    }

    public int hashCode() {
        return (Float.hashCode(this.ping) * 31) + Float.hashCode(this.gateway);
    }

    @NotNull
    public String toString() {
        return "GAPingData(ping=" + this.ping + ", gateway=" + this.gateway + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeFloat(this.ping);
        parcel.writeFloat(this.gateway);
    }
}
