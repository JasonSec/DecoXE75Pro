package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\t\u0010\t\u001a\u00020\u0002HÆ\u0003J\t\u0010\n\u001a\u00020\u0002HÆ\u0003JO\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\u0019\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b'\u0010!R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b(\u0010!R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b)\u0010!¨\u0006,"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/NetworkInfo;", "Landroid/os/Parcelable;", "", "component1", "component2", "component3", "", "component4", "component5", "component6", "component7", "IP", "MAC", "encryptType", "speed", "gateway", "DNS", "region", "copy", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/String;", "getIP", "()Ljava/lang/String;", "getMAC", "getEncryptType", "I", "getSpeed", "()I", "getGateway", "getDNS", "getRegion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class NetworkInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<NetworkInfo> CREATOR = new Creator();
    @NotNull
    private final String DNS;
    @NotNull
    private final String IP;
    @NotNull
    private final String MAC;
    @NotNull
    private final String encryptType;
    @NotNull
    private final String gateway;
    @NotNull
    private final String region;
    private final int speed;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NetworkInfo> {
        @NotNull
        public final NetworkInfo createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new NetworkInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final NetworkInfo[] newArray(int i10) {
            return new NetworkInfo[i10];
        }
    }

    public NetworkInfo() {
        this((String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, 127, (u) null);
    }

    public NetworkInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, int i10, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        f0.p(str, "IP");
        f0.p(str2, "MAC");
        f0.p(str3, "encryptType");
        f0.p(str4, "gateway");
        f0.p(str5, "DNS");
        f0.p(str6, "region");
        this.IP = str;
        this.MAC = str2;
        this.encryptType = str3;
        this.speed = i10;
        this.gateway = str4;
        this.DNS = str5;
        this.region = str6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ NetworkInfo(java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            java.lang.String r0 = ""
            if (r15 == 0) goto L_0x0008
            r15 = r0
            goto L_0x0009
        L_0x0008:
            r15 = r7
        L_0x0009:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000f
            r1 = r0
            goto L_0x0010
        L_0x000f:
            r1 = r8
        L_0x0010:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0016
            r2 = r0
            goto L_0x0017
        L_0x0016:
            r2 = r9
        L_0x0017:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r10 = 0
        L_0x001c:
            r3 = r10
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.model.NetworkInfo.<init>(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ NetworkInfo copy$default(NetworkInfo networkInfo, String str, String str2, String str3, int i10, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = networkInfo.IP;
        }
        if ((i11 & 2) != 0) {
            str2 = networkInfo.MAC;
        }
        String str7 = str2;
        if ((i11 & 4) != 0) {
            str3 = networkInfo.encryptType;
        }
        String str8 = str3;
        if ((i11 & 8) != 0) {
            i10 = networkInfo.speed;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            str4 = networkInfo.gateway;
        }
        String str9 = str4;
        if ((i11 & 32) != 0) {
            str5 = networkInfo.DNS;
        }
        String str10 = str5;
        if ((i11 & 64) != 0) {
            str6 = networkInfo.region;
        }
        return networkInfo.copy(str, str7, str8, i12, str9, str10, str6);
    }

    @NotNull
    public final String component1() {
        return this.IP;
    }

    @NotNull
    public final String component2() {
        return this.MAC;
    }

    @NotNull
    public final String component3() {
        return this.encryptType;
    }

    public final int component4() {
        return this.speed;
    }

    @NotNull
    public final String component5() {
        return this.gateway;
    }

    @NotNull
    public final String component6() {
        return this.DNS;
    }

    @NotNull
    public final String component7() {
        return this.region;
    }

    @NotNull
    public final NetworkInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, int i10, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        f0.p(str, "IP");
        f0.p(str2, "MAC");
        f0.p(str3, "encryptType");
        f0.p(str4, "gateway");
        f0.p(str5, "DNS");
        String str7 = str6;
        f0.p(str7, "region");
        return new NetworkInfo(str, str2, str3, i10, str4, str5, str7);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkInfo)) {
            return false;
        }
        NetworkInfo networkInfo = (NetworkInfo) obj;
        return f0.g(this.IP, networkInfo.IP) && f0.g(this.MAC, networkInfo.MAC) && f0.g(this.encryptType, networkInfo.encryptType) && this.speed == networkInfo.speed && f0.g(this.gateway, networkInfo.gateway) && f0.g(this.DNS, networkInfo.DNS) && f0.g(this.region, networkInfo.region);
    }

    @NotNull
    public final String getDNS() {
        return this.DNS;
    }

    @NotNull
    public final String getEncryptType() {
        return this.encryptType;
    }

    @NotNull
    public final String getGateway() {
        return this.gateway;
    }

    @NotNull
    public final String getIP() {
        return this.IP;
    }

    @NotNull
    public final String getMAC() {
        return this.MAC;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    public final int getSpeed() {
        return this.speed;
    }

    public int hashCode() {
        return (((((((((((this.IP.hashCode() * 31) + this.MAC.hashCode()) * 31) + this.encryptType.hashCode()) * 31) + Integer.hashCode(this.speed)) * 31) + this.gateway.hashCode()) * 31) + this.DNS.hashCode()) * 31) + this.region.hashCode();
    }

    @NotNull
    public String toString() {
        return "NetworkInfo(IP=" + this.IP + ", MAC=" + this.MAC + ", encryptType=" + this.encryptType + ", speed=" + this.speed + ", gateway=" + this.gateway + ", DNS=" + this.DNS + ", region=" + this.region + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.IP);
        parcel.writeString(this.MAC);
        parcel.writeString(this.encryptType);
        parcel.writeInt(this.speed);
        parcel.writeString(this.gateway);
        parcel.writeString(this.DNS);
        parcel.writeString(this.region);
    }
}
