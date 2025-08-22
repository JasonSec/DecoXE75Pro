package com.google.mlkit.vision.common.internal;

import android.graphics.Matrix;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "VisionImageMetadataParcelCreator")
public class VisionImageMetadataParcel extends AbstractSafeParcelable {
    @NonNull
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new m();
    @SafeParcelable.Field(id = 1)
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    public final int f26691a;
    @SafeParcelable.Field(id = 2)
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public final int f26692b;
    @SafeParcelable.Field(id = 4)
    @KeepForSdk

    /* renamed from: c  reason: collision with root package name */
    public final long f26693c;
    @SafeParcelable.Field(id = 5)
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    public final int f26694d;
    @SafeParcelable.Field(id = 3)

    /* renamed from: e  reason: collision with root package name */
    public final int f26695e;

    @SafeParcelable.Constructor
    public VisionImageMetadataParcel(@SafeParcelable.Param(id = 1) int i10, @SafeParcelable.Param(id = 2) int i11, @SafeParcelable.Param(id = 3) int i12, @SafeParcelable.Param(id = 4) long j10, @SafeParcelable.Param(id = 5) int i13) {
        this.f26691a = i10;
        this.f26692b = i11;
        this.f26695e = i12;
        this.f26693c = j10;
        this.f26694d = i13;
    }

    @KeepForSdk
    @Nullable
    public Matrix c() {
        return e.b().e(this.f26691a, this.f26692b, this.f26694d);
    }

    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.f26691a);
        SafeParcelWriter.writeInt(parcel, 2, this.f26692b);
        SafeParcelWriter.writeInt(parcel, 3, this.f26695e);
        SafeParcelWriter.writeLong(parcel, 4, this.f26693c);
        SafeParcelWriter.writeInt(parcel, 5, this.f26694d);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
