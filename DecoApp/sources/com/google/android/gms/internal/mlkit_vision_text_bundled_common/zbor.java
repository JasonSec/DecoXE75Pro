package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.os.Parcelable;

public final class zbor implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r1v3, types: [android.os.Parcelable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel r10) {
        /*
            r9 = this;
            int r0 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.validateObjectHeader(r10)
            r1 = 0
            r2 = 0
            r7 = r1
            r8 = r7
            r4 = r2
            r5 = r4
            r6 = r5
        L_0x000b:
            int r1 = r10.dataPosition()
            if (r1 >= r0) goto L_0x004c
            int r1 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readHeader(r10)
            int r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.getFieldId(r1)
            r3 = 1
            if (r2 == r3) goto L_0x0047
            r3 = 2
            if (r2 == r3) goto L_0x003d
            r3 = 3
            if (r2 == r3) goto L_0x0036
            r3 = 4
            if (r2 == r3) goto L_0x0031
            r3 = 5
            if (r2 == r3) goto L_0x002c
            com.google.android.gms.common.internal.safeparcel.SafeParcelReader.skipUnknownField(r10, r1)
            goto L_0x000b
        L_0x002c:
            float r8 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloat(r10, r1)
            goto L_0x000b
        L_0x0031:
            float r7 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloat(r10, r1)
            goto L_0x000b
        L_0x0036:
            android.os.Parcelable$Creator r2 = android.graphics.Point.CREATOR
            java.util.ArrayList r6 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createTypedList(r10, r1, r2)
            goto L_0x000b
        L_0x003d:
            android.os.Parcelable$Creator r2 = android.graphics.Rect.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createParcelable(r10, r1, r2)
            r5 = r1
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            goto L_0x000b
        L_0x0047:
            java.lang.String r4 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r10, r1)
            goto L_0x000b
        L_0x004c:
            com.google.android.gms.common.internal.safeparcel.SafeParcelReader.ensureAtEnd(r10, r0)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboq r10 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboq
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbor.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final /* synthetic */ Object[] newArray(int i10) {
        return new zboq[i10];
    }
}
