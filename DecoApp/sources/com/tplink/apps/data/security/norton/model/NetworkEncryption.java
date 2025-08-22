package com.tplink.apps.data.security.norton.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0006HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/security/norton/model/NetworkEncryption;", "Landroid/os/Parcelable;", "", "other", "", "equals", "", "hashCode", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "b", "Lcom/tplink/apps/data/security/norton/model/EncryptionMode;", "c", "wirelessType", "wirelessEncryptionMode", "d", "", "toString", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "k", "()Lcom/tplink/apps/data/security/norton/model/WirelessType;", "Lcom/tplink/apps/data/security/norton/model/EncryptionMode;", "i", "()Lcom/tplink/apps/data/security/norton/model/EncryptionMode;", "<init>", "(Lcom/tplink/apps/data/security/norton/model/WirelessType;Lcom/tplink/apps/data/security/norton/model/EncryptionMode;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class NetworkEncryption implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<NetworkEncryption> CREATOR = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WirelessType f29165a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final EncryptionMode f29166b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<NetworkEncryption> {
        @NotNull
        /* renamed from: a */
        public final NetworkEncryption createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new NetworkEncryption(WirelessType.valueOf(parcel.readString()), EncryptionMode.valueOf(parcel.readString()));
        }

        @NotNull
        /* renamed from: b */
        public final NetworkEncryption[] newArray(int i10) {
            return new NetworkEncryption[i10];
        }
    }

    public NetworkEncryption(@NotNull WirelessType wirelessType, @NotNull EncryptionMode encryptionMode) {
        f0.p(wirelessType, "wirelessType");
        f0.p(encryptionMode, "wirelessEncryptionMode");
        this.f29165a = wirelessType;
        this.f29166b = encryptionMode;
    }

    public static /* synthetic */ NetworkEncryption f(NetworkEncryption networkEncryption, WirelessType wirelessType, EncryptionMode encryptionMode, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            wirelessType = networkEncryption.f29165a;
        }
        if ((i10 & 2) != 0) {
            encryptionMode = networkEncryption.f29166b;
        }
        return networkEncryption.d(wirelessType, encryptionMode);
    }

    @NotNull
    public final WirelessType b() {
        return this.f29165a;
    }

    @NotNull
    public final EncryptionMode c() {
        return this.f29166b;
    }

    @NotNull
    public final NetworkEncryption d(@NotNull WirelessType wirelessType, @NotNull EncryptionMode encryptionMode) {
        f0.p(wirelessType, "wirelessType");
        f0.p(encryptionMode, "wirelessEncryptionMode");
        return new NetworkEncryption(wirelessType, encryptionMode);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.g(obj.getClass(), NetworkEncryption.class)) {
            NetworkEncryption networkEncryption = obj instanceof NetworkEncryption ? (NetworkEncryption) obj : null;
            if (networkEncryption != null) {
                return (this.f29165a == networkEncryption.f29165a) && (this.f29166b == networkEncryption.f29166b);
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f29165a, this.f29166b});
    }

    @NotNull
    public final EncryptionMode i() {
        return this.f29166b;
    }

    @NotNull
    public final WirelessType k() {
        return this.f29165a;
    }

    @NotNull
    public String toString() {
        return "NetworkEncryption(wirelessType=" + this.f29165a + ", wirelessEncryptionMode=" + this.f29166b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.f29165a.name());
        parcel.writeString(this.f29166b.name());
    }
}
