package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class(creator = "TextLineParcelCreator")
public final class zbok extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zbok> CREATOR = new zbol();
    @SafeParcelable.Field(getter = "getText", id = 1)
    private final String zba;
    @SafeParcelable.Field(getter = "getBoundingBox", id = 2)
    private final Rect zbb;
    @SafeParcelable.Field(getter = "getCornerPointList", id = 3)
    private final List zbc;
    @SafeParcelable.Field(getter = "getRecognizedLanguage", id = 4)
    private final String zbd;
    @SafeParcelable.Field(getter = "getTextElementList", id = 5)
    private final List zbe;
    @SafeParcelable.Field(getter = "getConfidence", id = 6)
    private final float zbf;
    @SafeParcelable.Field(getter = "getAngle", id = 7)
    private final float zbg;

    @SafeParcelable.Constructor
    public zbok(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) Rect rect, @SafeParcelable.Param(id = 3) List list, @SafeParcelable.Param(id = 4) String str2, @SafeParcelable.Param(id = 5) List list2, @SafeParcelable.Param(id = 6) float f10, @SafeParcelable.Param(id = 7) float f11) {
        this.zba = str;
        this.zbb = rect;
        this.zbc = list;
        this.zbd = str2;
        this.zbe = list2;
        this.zbf = f10;
        this.zbg = f11;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zba, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zbb, i10, false);
        SafeParcelWriter.writeTypedList(parcel, 3, this.zbc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zbd, false);
        SafeParcelWriter.writeTypedList(parcel, 5, this.zbe, false);
        SafeParcelWriter.writeFloat(parcel, 6, this.zbf);
        SafeParcelWriter.writeFloat(parcel, 7, this.zbg);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final Rect zba() {
        return this.zbb;
    }

    public final String zbb() {
        return this.zbd;
    }

    public final String zbc() {
        return this.zba;
    }

    public final List zbd() {
        return this.zbc;
    }
}
