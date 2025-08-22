package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J3\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u0004HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b#\u0010\u001f¨\u0006&"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/PingData;", "Landroid/os/Parcelable;", "", "component1", "", "component2", "", "component3", "component4", "level", "ping", "gateway", "gatewayDelay", "copy", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getLevel", "()I", "F", "getPing", "()F", "Ljava/lang/String;", "getGateway", "()Ljava/lang/String;", "getGatewayDelay", "<init>", "(IFLjava/lang/String;F)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class PingData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<PingData> CREATOR = new Creator();
    @Nullable
    private final String gateway;
    private final float gatewayDelay;
    private final int level;
    private final float ping;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PingData> {
        @NotNull
        public final PingData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new PingData(parcel.readInt(), parcel.readFloat(), parcel.readString(), parcel.readFloat());
        }

        @NotNull
        public final PingData[] newArray(int i10) {
            return new PingData[i10];
        }
    }

    public PingData() {
        this(0, 0.0f, (String) null, 0.0f, 15, (u) null);
    }

    public PingData(int i10, float f10, @Nullable String str, float f11) {
        this.level = i10;
        this.ping = f10;
        this.gateway = str;
        this.gatewayDelay = f11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PingData(int i10, float f10, String str, float f11, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0.0f : f10, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? 0.0f : f11);
    }

    public static /* synthetic */ PingData copy$default(PingData pingData, int i10, float f10, String str, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = pingData.level;
        }
        if ((i11 & 2) != 0) {
            f10 = pingData.ping;
        }
        if ((i11 & 4) != 0) {
            str = pingData.gateway;
        }
        if ((i11 & 8) != 0) {
            f11 = pingData.gatewayDelay;
        }
        return pingData.copy(i10, f10, str, f11);
    }

    public final int component1() {
        return this.level;
    }

    public final float component2() {
        return this.ping;
    }

    @Nullable
    public final String component3() {
        return this.gateway;
    }

    public final float component4() {
        return this.gatewayDelay;
    }

    @NotNull
    public final PingData copy(int i10, float f10, @Nullable String str, float f11) {
        return new PingData(i10, f10, str, f11);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PingData)) {
            return false;
        }
        PingData pingData = (PingData) obj;
        return this.level == pingData.level && Float.compare(this.ping, pingData.ping) == 0 && f0.g(this.gateway, pingData.gateway) && Float.compare(this.gatewayDelay, pingData.gatewayDelay) == 0;
    }

    @Nullable
    public final String getGateway() {
        return this.gateway;
    }

    public final float getGatewayDelay() {
        return this.gatewayDelay;
    }

    public final int getLevel() {
        return this.level;
    }

    public final float getPing() {
        return this.ping;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.level) * 31) + Float.hashCode(this.ping)) * 31;
        String str = this.gateway;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.hashCode(this.gatewayDelay);
    }

    @NotNull
    public String toString() {
        return "PingData(level=" + this.level + ", ping=" + this.ping + ", gateway=" + this.gateway + ", gatewayDelay=" + this.gatewayDelay + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.level);
        parcel.writeFloat(this.ping);
        parcel.writeString(this.gateway);
        parcel.writeFloat(this.gatewayDelay);
    }
}
