package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "BarcodeParcelCreator")
public final class zzsm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzsm> CREATOR = new zzsn();
    @SafeParcelable.Field(getter = "getFormat", id = 1)
    private final int zza;
    @SafeParcelable.Field(getter = "getDisplayValue", id = 2)
    @Nullable
    private final String zzb;
    @SafeParcelable.Field(getter = "getRawValue", id = 3)
    @Nullable
    private final String zzc;
    @SafeParcelable.Field(getter = "getRawBytes", id = 4)
    @Nullable
    private final byte[] zzd;
    @SafeParcelable.Field(getter = "getCornerPoints", id = 5)
    @Nullable
    private final Point[] zze;
    @SafeParcelable.Field(getter = "getValueType", id = 6)
    private final int zzf;
    @SafeParcelable.Field(getter = "getEmailParcel", id = 7)
    @Nullable
    private final zzsf zzg;
    @SafeParcelable.Field(getter = "getPhoneParcel", id = 8)
    @Nullable
    private final zzsi zzh;
    @SafeParcelable.Field(getter = "getSmsParcel", id = 9)
    @Nullable
    private final zzsj zzi;
    @SafeParcelable.Field(getter = "getWiFiParcel", id = 10)
    @Nullable
    private final zzsl zzj;
    @SafeParcelable.Field(getter = "getUrlBookmarkParcel", id = 11)
    @Nullable
    private final zzsk zzk;
    @SafeParcelable.Field(getter = "getGeoPointParcel", id = 12)
    @Nullable
    private final zzsg zzl;
    @SafeParcelable.Field(getter = "getCalendarEventParcel", id = 13)
    @Nullable
    private final zzsc zzm;
    @SafeParcelable.Field(getter = "getContactInfoParcel", id = 14)
    @Nullable
    private final zzsd zzn;
    @SafeParcelable.Field(getter = "getDriverLicenseParcel", id = 15)
    @Nullable
    private final zzse zzo;

    @SafeParcelable.Constructor
    public zzsm(@SafeParcelable.Param(id = 1) int i10, @SafeParcelable.Param(id = 2) @Nullable String str, @SafeParcelable.Param(id = 3) @Nullable String str2, @SafeParcelable.Param(id = 4) @Nullable byte[] bArr, @SafeParcelable.Param(id = 5) @Nullable Point[] pointArr, @SafeParcelable.Param(id = 6) int i11, @SafeParcelable.Param(id = 7) @Nullable zzsf zzsf, @SafeParcelable.Param(id = 8) @Nullable zzsi zzsi, @SafeParcelable.Param(id = 9) @Nullable zzsj zzsj, @SafeParcelable.Param(id = 10) @Nullable zzsl zzsl, @SafeParcelable.Param(id = 11) @Nullable zzsk zzsk, @SafeParcelable.Param(id = 12) @Nullable zzsg zzsg, @SafeParcelable.Param(id = 13) @Nullable zzsc zzsc, @SafeParcelable.Param(id = 14) @Nullable zzsd zzsd, @SafeParcelable.Param(id = 15) @Nullable zzse zzse) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bArr;
        this.zze = pointArr;
        this.zzf = i11;
        this.zzg = zzsf;
        this.zzh = zzsi;
        this.zzi = zzsj;
        this.zzj = zzsl;
        this.zzk = zzsk;
        this.zzl = zzsg;
        this.zzm = zzsc;
        this.zzn = zzsd;
        this.zzo = zzse;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeByteArray(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeTypedArray(parcel, 5, this.zze, i10, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzf);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zzg, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzh, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 9, this.zzi, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzj, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 11, this.zzk, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzl, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 13, this.zzm, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 14, this.zzn, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 15, this.zzo, i10, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzf;
    }

    @Nullable
    public final zzsc zzc() {
        return this.zzm;
    }

    @Nullable
    public final zzsd zzd() {
        return this.zzn;
    }

    @Nullable
    public final zzse zze() {
        return this.zzo;
    }

    @Nullable
    public final zzsf zzf() {
        return this.zzg;
    }

    @Nullable
    public final zzsg zzg() {
        return this.zzl;
    }

    @Nullable
    public final zzsi zzh() {
        return this.zzh;
    }

    @Nullable
    public final zzsj zzi() {
        return this.zzi;
    }

    @Nullable
    public final zzsk zzj() {
        return this.zzk;
    }

    @Nullable
    public final zzsl zzk() {
        return this.zzj;
    }

    @Nullable
    public final String zzl() {
        return this.zzb;
    }

    @Nullable
    public final String zzm() {
        return this.zzc;
    }

    @Nullable
    public final byte[] zzn() {
        return this.zzd;
    }

    @Nullable
    public final Point[] zzo() {
        return this.zze;
    }
}
