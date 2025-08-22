package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "TextRecognizerOptionsCreator")
public final class zboo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zboo> CREATOR = new zbop();
    @SafeParcelable.Field(getter = "getConfigLabel", id = 1)
    private final String zba;
    @SafeParcelable.Field(getter = "getLoggingLibraryName", id = 2)
    private final String zbb;
    @SafeParcelable.Field(getter = "getModelPath", id = 3)
    @Nullable
    private final String zbc;
    @SafeParcelable.Field(getter = "getIsMLKit", id = 4)
    private final boolean zbd;
    @SafeParcelable.Field(getter = "getDetectionTypeValue", id = 5)
    private final int zbe;
    @SafeParcelable.Field(getter = "getLanguageHint", id = 6)
    @Nullable
    private final String zbf;

    @SafeParcelable.Constructor
    public zboo(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String str2, @SafeParcelable.Param(id = 3) @Nullable String str3, @SafeParcelable.Param(id = 4) boolean z10, @SafeParcelable.Param(id = 5) int i10, @SafeParcelable.Param(id = 6) String str4) {
        this.zba = str;
        this.zbb = str2;
        this.zbc = str3;
        this.zbf = str4;
        this.zbe = i10;
        this.zbd = z10;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zba, false);
        SafeParcelWriter.writeString(parcel, 2, this.zbb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zbc, false);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zbd);
        SafeParcelWriter.writeInt(parcel, 5, this.zbe);
        SafeParcelWriter.writeString(parcel, 6, this.zbf, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final String zba() {
        return this.zba;
    }

    @Nullable
    public final String zbb() {
        return this.zbf;
    }

    @Nullable
    public final String zbc() {
        return this.zbc;
    }
}
