package com.tplink.apps.network.matter.bean;

import android.os.Parcel;
import android.os.Parcelable;
import chip.setuppayload.OptionalQRCodeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J1\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b$\u0010\u001d¨\u0006'"}, d2 = {"Lcom/tplink/apps/network/matter/bean/IotMatterQrCodeInfo;", "Landroid/os/Parcelable;", "", "b", "Lchip/setuppayload/OptionalQRCodeInfo$OptionalQRCodeInfoType;", "c", "", "d", "f", "tag", "type", "data", "intDataValue", "i", "toString", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "I", "o", "()I", "Lchip/setuppayload/OptionalQRCodeInfo$OptionalQRCodeInfoType;", "p", "()Lchip/setuppayload/OptionalQRCodeInfo$OptionalQRCodeInfoType;", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "n", "<init>", "(ILchip/setuppayload/OptionalQRCodeInfo$OptionalQRCodeInfoType;Ljava/lang/String;I)V", "matter_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class IotMatterQrCodeInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<IotMatterQrCodeInfo> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f44551a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final OptionalQRCodeInfo.OptionalQRCodeInfoType f44552b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f44553c;

    /* renamed from: d  reason: collision with root package name */
    private final int f44554d;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<IotMatterQrCodeInfo> {
        @NotNull
        /* renamed from: a */
        public final IotMatterQrCodeInfo createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new IotMatterQrCodeInfo(parcel.readInt(), OptionalQRCodeInfo.OptionalQRCodeInfoType.valueOf(parcel.readString()), parcel.readString(), parcel.readInt());
        }

        @NotNull
        /* renamed from: b */
        public final IotMatterQrCodeInfo[] newArray(int i10) {
            return new IotMatterQrCodeInfo[i10];
        }
    }

    public IotMatterQrCodeInfo(int i10, @NotNull OptionalQRCodeInfo.OptionalQRCodeInfoType optionalQRCodeInfoType, @NotNull String str, int i11) {
        f0.p(optionalQRCodeInfoType, "type");
        f0.p(str, "data");
        this.f44551a = i10;
        this.f44552b = optionalQRCodeInfoType;
        this.f44553c = str;
        this.f44554d = i11;
    }

    public static /* synthetic */ IotMatterQrCodeInfo k(IotMatterQrCodeInfo iotMatterQrCodeInfo, int i10, OptionalQRCodeInfo.OptionalQRCodeInfoType optionalQRCodeInfoType, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = iotMatterQrCodeInfo.f44551a;
        }
        if ((i12 & 2) != 0) {
            optionalQRCodeInfoType = iotMatterQrCodeInfo.f44552b;
        }
        if ((i12 & 4) != 0) {
            str = iotMatterQrCodeInfo.f44553c;
        }
        if ((i12 & 8) != 0) {
            i11 = iotMatterQrCodeInfo.f44554d;
        }
        return iotMatterQrCodeInfo.i(i10, optionalQRCodeInfoType, str, i11);
    }

    public final int b() {
        return this.f44551a;
    }

    @NotNull
    public final OptionalQRCodeInfo.OptionalQRCodeInfoType c() {
        return this.f44552b;
    }

    @NotNull
    public final String d() {
        return this.f44553c;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IotMatterQrCodeInfo)) {
            return false;
        }
        IotMatterQrCodeInfo iotMatterQrCodeInfo = (IotMatterQrCodeInfo) obj;
        return this.f44551a == iotMatterQrCodeInfo.f44551a && this.f44552b == iotMatterQrCodeInfo.f44552b && f0.g(this.f44553c, iotMatterQrCodeInfo.f44553c) && this.f44554d == iotMatterQrCodeInfo.f44554d;
    }

    public final int f() {
        return this.f44554d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f44551a) * 31) + this.f44552b.hashCode()) * 31) + this.f44553c.hashCode()) * 31) + Integer.hashCode(this.f44554d);
    }

    @NotNull
    public final IotMatterQrCodeInfo i(int i10, @NotNull OptionalQRCodeInfo.OptionalQRCodeInfoType optionalQRCodeInfoType, @NotNull String str, int i11) {
        f0.p(optionalQRCodeInfoType, "type");
        f0.p(str, "data");
        return new IotMatterQrCodeInfo(i10, optionalQRCodeInfoType, str, i11);
    }

    @NotNull
    public final String m() {
        return this.f44553c;
    }

    public final int n() {
        return this.f44554d;
    }

    public final int o() {
        return this.f44551a;
    }

    @NotNull
    public final OptionalQRCodeInfo.OptionalQRCodeInfoType p() {
        return this.f44552b;
    }

    @NotNull
    public String toString() {
        return "IotMatterQrCodeInfo(tag=" + this.f44551a + ", type=" + this.f44552b + ", data=" + this.f44553c + ", intDataValue=" + this.f44554d + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.f44551a);
        parcel.writeString(this.f44552b.name());
        parcel.writeString(this.f44553c);
        parcel.writeInt(this.f44554d);
    }
}
