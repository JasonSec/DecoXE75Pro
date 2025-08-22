package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J;\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0015\u001a\u00020\u000fHÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000fHÖ\u0001R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b \u0010\u001dR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b!\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GANetworkInfo;", "Landroid/os/Parcelable;", "", "component1", "component2", "component3", "component4", "component5", "ip", "mac", "gateway", "dns", "isp", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getIp", "()Ljava/lang/String;", "getMac", "getGateway", "getDns", "getIsp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class GANetworkInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<GANetworkInfo> CREATOR = new Creator();
    @NotNull
    private final String dns;
    @NotNull
    private final String gateway;
    @NotNull

    /* renamed from: ip  reason: collision with root package name */
    private final String f54127ip;
    @NotNull
    private final String isp;
    @NotNull
    private final String mac;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GANetworkInfo> {
        @NotNull
        public final GANetworkInfo createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new GANetworkInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final GANetworkInfo[] newArray(int i10) {
            return new GANetworkInfo[i10];
        }
    }

    public GANetworkInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "gateway");
        f0.p(str4, "dns");
        f0.p(str5, "isp");
        this.f54127ip = str;
        this.mac = str2;
        this.gateway = str3;
        this.dns = str4;
        this.isp = str5;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GANetworkInfo(String str, String str2, String str3, String str4, String str5, int i10, u uVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, str5);
    }

    public static /* synthetic */ GANetworkInfo copy$default(GANetworkInfo gANetworkInfo, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gANetworkInfo.f54127ip;
        }
        if ((i10 & 2) != 0) {
            str2 = gANetworkInfo.mac;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = gANetworkInfo.gateway;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = gANetworkInfo.dns;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = gANetworkInfo.isp;
        }
        return gANetworkInfo.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.f54127ip;
    }

    @NotNull
    public final String component2() {
        return this.mac;
    }

    @NotNull
    public final String component3() {
        return this.gateway;
    }

    @NotNull
    public final String component4() {
        return this.dns;
    }

    @NotNull
    public final String component5() {
        return this.isp;
    }

    @NotNull
    public final GANetworkInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "gateway");
        f0.p(str4, "dns");
        f0.p(str5, "isp");
        return new GANetworkInfo(str, str2, str3, str4, str5);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GANetworkInfo)) {
            return false;
        }
        GANetworkInfo gANetworkInfo = (GANetworkInfo) obj;
        return f0.g(this.f54127ip, gANetworkInfo.f54127ip) && f0.g(this.mac, gANetworkInfo.mac) && f0.g(this.gateway, gANetworkInfo.gateway) && f0.g(this.dns, gANetworkInfo.dns) && f0.g(this.isp, gANetworkInfo.isp);
    }

    @NotNull
    public final String getDns() {
        return this.dns;
    }

    @NotNull
    public final String getGateway() {
        return this.gateway;
    }

    @NotNull
    public final String getIp() {
        return this.f54127ip;
    }

    @NotNull
    public final String getIsp() {
        return this.isp;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public int hashCode() {
        return (((((((this.f54127ip.hashCode() * 31) + this.mac.hashCode()) * 31) + this.gateway.hashCode()) * 31) + this.dns.hashCode()) * 31) + this.isp.hashCode();
    }

    @NotNull
    public String toString() {
        return "GANetworkInfo(ip=" + this.f54127ip + ", mac=" + this.mac + ", gateway=" + this.gateway + ", dns=" + this.dns + ", isp=" + this.isp + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.f54127ip);
        parcel.writeString(this.mac);
        parcel.writeString(this.gateway);
        parcel.writeString(this.dns);
        parcel.writeString(this.isp);
    }
}
