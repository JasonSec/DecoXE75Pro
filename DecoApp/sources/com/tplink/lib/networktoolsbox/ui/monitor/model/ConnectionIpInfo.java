package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ConnectionIpInfo;", "Landroid/os/Parcelable;", "", "component1", "component2", "component3", "ip", "location", "telecomCarrier", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getIp", "()Ljava/lang/String;", "getLocation", "getTelecomCarrier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ConnectionIpInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ConnectionIpInfo> CREATOR = new Creator();
    @NotNull

    /* renamed from: ip  reason: collision with root package name */
    private final String f54408ip;
    @NotNull
    private final String location;
    @NotNull
    private final String telecomCarrier;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ConnectionIpInfo> {
        @NotNull
        public final ConnectionIpInfo createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ConnectionIpInfo(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final ConnectionIpInfo[] newArray(int i10) {
            return new ConnectionIpInfo[i10];
        }
    }

    public ConnectionIpInfo(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "location");
        f0.p(str3, "telecomCarrier");
        this.f54408ip = str;
        this.location = str2;
        this.telecomCarrier = str3;
    }

    public static /* synthetic */ ConnectionIpInfo copy$default(ConnectionIpInfo connectionIpInfo, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = connectionIpInfo.f54408ip;
        }
        if ((i10 & 2) != 0) {
            str2 = connectionIpInfo.location;
        }
        if ((i10 & 4) != 0) {
            str3 = connectionIpInfo.telecomCarrier;
        }
        return connectionIpInfo.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.f54408ip;
    }

    @NotNull
    public final String component2() {
        return this.location;
    }

    @NotNull
    public final String component3() {
        return this.telecomCarrier;
    }

    @NotNull
    public final ConnectionIpInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "location");
        f0.p(str3, "telecomCarrier");
        return new ConnectionIpInfo(str, str2, str3);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectionIpInfo)) {
            return false;
        }
        ConnectionIpInfo connectionIpInfo = (ConnectionIpInfo) obj;
        return f0.g(this.f54408ip, connectionIpInfo.f54408ip) && f0.g(this.location, connectionIpInfo.location) && f0.g(this.telecomCarrier, connectionIpInfo.telecomCarrier);
    }

    @NotNull
    public final String getIp() {
        return this.f54408ip;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getTelecomCarrier() {
        return this.telecomCarrier;
    }

    public int hashCode() {
        return (((this.f54408ip.hashCode() * 31) + this.location.hashCode()) * 31) + this.telecomCarrier.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConnectionIpInfo(ip=" + this.f54408ip + ", location=" + this.location + ", telecomCarrier=" + this.telecomCarrier + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.f54408ip);
        parcel.writeString(this.location);
        parcel.writeString(this.telecomCarrier);
    }
}
