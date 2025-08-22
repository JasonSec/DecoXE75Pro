package com.tplink.lib.networktoolsbox.ui.wifi_interfer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.ColorInt;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b,\u0010-J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\t\u0010\t\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003JO\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\nHÆ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b%\u0010!R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b&\u0010!R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b'\u0010!R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b(\u0010!R\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelInterferResult;", "Landroid/os/Parcelable;", "", "component1", "", "component2", "component3", "component4", "component5", "component6", "", "component7", "band", "ssid", "startChannel", "endChannel", "rssi", "color", "selected", "copy", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getBand", "()I", "Ljava/lang/String;", "getSsid", "()Ljava/lang/String;", "getStartChannel", "getEndChannel", "getRssi", "getColor", "Z", "getSelected", "()Z", "<init>", "(ILjava/lang/String;IIIIZ)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ChannelInterferResult implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ChannelInterferResult> CREATOR = new Creator();
    private final int band;
    private final int color;
    private final int endChannel;
    private final int rssi;
    private final boolean selected;
    @NotNull
    private final String ssid;
    private final int startChannel;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ChannelInterferResult> {
        @NotNull
        public final ChannelInterferResult createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ChannelInterferResult(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
        }

        @NotNull
        public final ChannelInterferResult[] newArray(int i10) {
            return new ChannelInterferResult[i10];
        }
    }

    public ChannelInterferResult(int i10, @NotNull String str, int i11, int i12, int i13, @ColorInt int i14, boolean z10) {
        f0.p(str, SmartBulb.KEY_SSID);
        this.band = i10;
        this.ssid = str;
        this.startChannel = i11;
        this.endChannel = i12;
        this.rssi = i13;
        this.color = i14;
        this.selected = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelInterferResult(int i10, String str, int i11, int i12, int i13, int i14, boolean z10, int i15, u uVar) {
        this(i10, (i15 & 2) != 0 ? "<Hidden SSID>" : str, i11, i12, i13, i14, (i15 & 64) != 0 ? true : z10);
    }

    public static /* synthetic */ ChannelInterferResult copy$default(ChannelInterferResult channelInterferResult, int i10, String str, int i11, int i12, int i13, int i14, boolean z10, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = channelInterferResult.band;
        }
        if ((i15 & 2) != 0) {
            str = channelInterferResult.ssid;
        }
        String str2 = str;
        if ((i15 & 4) != 0) {
            i11 = channelInterferResult.startChannel;
        }
        int i16 = i11;
        if ((i15 & 8) != 0) {
            i12 = channelInterferResult.endChannel;
        }
        int i17 = i12;
        if ((i15 & 16) != 0) {
            i13 = channelInterferResult.rssi;
        }
        int i18 = i13;
        if ((i15 & 32) != 0) {
            i14 = channelInterferResult.color;
        }
        int i19 = i14;
        if ((i15 & 64) != 0) {
            z10 = channelInterferResult.selected;
        }
        return channelInterferResult.copy(i10, str2, i16, i17, i18, i19, z10);
    }

    public final int component1() {
        return this.band;
    }

    @NotNull
    public final String component2() {
        return this.ssid;
    }

    public final int component3() {
        return this.startChannel;
    }

    public final int component4() {
        return this.endChannel;
    }

    public final int component5() {
        return this.rssi;
    }

    public final int component6() {
        return this.color;
    }

    public final boolean component7() {
        return this.selected;
    }

    @NotNull
    public final ChannelInterferResult copy(int i10, @NotNull String str, int i11, int i12, int i13, @ColorInt int i14, boolean z10) {
        f0.p(str, SmartBulb.KEY_SSID);
        return new ChannelInterferResult(i10, str, i11, i12, i13, i14, z10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelInterferResult)) {
            return false;
        }
        ChannelInterferResult channelInterferResult = (ChannelInterferResult) obj;
        return this.band == channelInterferResult.band && f0.g(this.ssid, channelInterferResult.ssid) && this.startChannel == channelInterferResult.startChannel && this.endChannel == channelInterferResult.endChannel && this.rssi == channelInterferResult.rssi && this.color == channelInterferResult.color && this.selected == channelInterferResult.selected;
    }

    public final int getBand() {
        return this.band;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getEndChannel() {
        return this.endChannel;
    }

    public final int getRssi() {
        return this.rssi;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getSsid() {
        return this.ssid;
    }

    public final int getStartChannel() {
        return this.startChannel;
    }

    public int hashCode() {
        int hashCode = ((((((((((Integer.hashCode(this.band) * 31) + this.ssid.hashCode()) * 31) + Integer.hashCode(this.startChannel)) * 31) + Integer.hashCode(this.endChannel)) * 31) + Integer.hashCode(this.rssi)) * 31) + Integer.hashCode(this.color)) * 31;
        boolean z10 = this.selected;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "ChannelInterferResult(band=" + this.band + ", ssid=" + this.ssid + ", startChannel=" + this.startChannel + ", endChannel=" + this.endChannel + ", rssi=" + this.rssi + ", color=" + this.color + ", selected=" + this.selected + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.band);
        parcel.writeString(this.ssid);
        parcel.writeInt(this.startChannel);
        parcel.writeInt(this.endChannel);
        parcel.writeInt(this.rssi);
        parcel.writeInt(this.color);
        parcel.writeInt(this.selected ? 1 : 0);
    }
}
