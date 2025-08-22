package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.os.Parcelable;

public final class zbol implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r1v3, types: [android.os.Parcelable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel r12) {
        /*
            r11 = this;
            int r0 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.validateObjectHeader(r12)
            r1 = 0
            r2 = 0
            r9 = r1
            r10 = r9
            r4 = r2
            r5 = r4
            r6 = r5
            r7 = r6
            r8 = r7
        L_0x000d:
            int r1 = r12.dataPosition()
            if (r1 >= r0) goto L_0x004e
            int r1 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readHeader(r12)
            int r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.getFieldId(r1)
            switch(r2) {
                case 1: goto L_0x0049;
                case 2: goto L_0x003f;
                case 3: goto L_0x0038;
                case 4: goto L_0x0033;
                case 5: goto L_0x002c;
                case 6: goto L_0x0027;
                case 7: goto L_0x0022;
                default: goto L_0x001e;
            }
        L_0x001e:
            com.google.android.gms.common.internal.safeparcel.SafeParcelReader.skipUnknownField(r12, r1)
            goto L_0x000d
        L_0x0022:
            float r10 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloat(r12, r1)
            goto L_0x000d
        L_0x0027:
            float r9 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloat(r12, r1)
            goto L_0x000d
        L_0x002c:
            android.os.Parcelable$Creator<com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboi> r2 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zboi.CREATOR
            java.util.ArrayList r8 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createTypedList(r12, r1, r2)
            goto L_0x000d
        L_0x0033:
            java.lang.String r7 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r12, r1)
            goto L_0x000d
        L_0x0038:
            android.os.Parcelable$Creator r2 = android.graphics.Point.CREATOR
            java.util.ArrayList r6 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createTypedList(r12, r1, r2)
            goto L_0x000d
        L_0x003f:
            android.os.Parcelable$Creator r2 = android.graphics.Rect.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createParcelable(r12, r1, r2)
            r5 = r1
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            goto L_0x000d
        L_0x0049:
            java.lang.String r4 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r12, r1)
            goto L_0x000d
        L_0x004e:
            com.google.android.gms.common.internal.safeparcel.SafeParcelReader.ensureAtEnd(r12, r0)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbok r12 = new com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbok
            r3 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbol.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final /* synthetic */ Object[] newArray(int i10) {
        return new zbok[i10];
    }
}
