package com.tplink.apps.data.security.norton.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0006HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/security/norton/model/NetworkPsw;", "Landroid/os/Parcelable;", "", "other", "", "equals", "", "hashCode", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "b", "Lcom/tplink/apps/data/security/norton/model/PswStrengthLevel;", "c", "wirelessType", "wirelessPswStrength", "d", "", "toString", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "k", "()Lcom/tplink/apps/data/security/norton/model/WirelessType;", "Lcom/tplink/apps/data/security/norton/model/PswStrengthLevel;", "i", "()Lcom/tplink/apps/data/security/norton/model/PswStrengthLevel;", "<init>", "(Lcom/tplink/apps/data/security/norton/model/WirelessType;Lcom/tplink/apps/data/security/norton/model/PswStrengthLevel;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class NetworkPsw implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<NetworkPsw> CREATOR = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WirelessType f29167a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final PswStrengthLevel f29168b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<NetworkPsw> {
        @NotNull
        /* renamed from: a */
        public final NetworkPsw createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new NetworkPsw(WirelessType.valueOf(parcel.readString()), PswStrengthLevel.valueOf(parcel.readString()));
        }

        @NotNull
        /* renamed from: b */
        public final NetworkPsw[] newArray(int i10) {
            return new NetworkPsw[i10];
        }
    }

    public NetworkPsw(@NotNull WirelessType wirelessType, @NotNull PswStrengthLevel pswStrengthLevel) {
        f0.p(wirelessType, "wirelessType");
        f0.p(pswStrengthLevel, "wirelessPswStrength");
        this.f29167a = wirelessType;
        this.f29168b = pswStrengthLevel;
    }

    public static /* synthetic */ NetworkPsw f(NetworkPsw networkPsw, WirelessType wirelessType, PswStrengthLevel pswStrengthLevel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            wirelessType = networkPsw.f29167a;
        }
        if ((i10 & 2) != 0) {
            pswStrengthLevel = networkPsw.f29168b;
        }
        return networkPsw.d(wirelessType, pswStrengthLevel);
    }

    @NotNull
    public final WirelessType b() {
        return this.f29167a;
    }

    @NotNull
    public final PswStrengthLevel c() {
        return this.f29168b;
    }

    @NotNull
    public final NetworkPsw d(@NotNull WirelessType wirelessType, @NotNull PswStrengthLevel pswStrengthLevel) {
        f0.p(wirelessType, "wirelessType");
        f0.p(pswStrengthLevel, "wirelessPswStrength");
        return new NetworkPsw(wirelessType, pswStrengthLevel);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.g(obj.getClass(), NetworkPsw.class)) {
            NetworkPsw networkPsw = obj instanceof NetworkPsw ? (NetworkPsw) obj : null;
            if (networkPsw != null) {
                return (this.f29167a == networkPsw.f29167a) && (this.f29168b == networkPsw.f29168b);
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f29167a, this.f29168b});
    }

    @NotNull
    public final PswStrengthLevel i() {
        return this.f29168b;
    }

    @NotNull
    public final WirelessType k() {
        return this.f29167a;
    }

    @NotNull
    public String toString() {
        return "NetworkPsw(wirelessType=" + this.f29167a + ", wirelessPswStrength=" + this.f29168b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.f29167a.name());
        parcel.writeString(this.f29168b.name());
    }
}
