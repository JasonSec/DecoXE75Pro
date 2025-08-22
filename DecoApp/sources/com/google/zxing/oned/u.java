package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.a;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.EnumMap;
import java.util.Map;

final class u {

    /* renamed from: a  reason: collision with root package name */
    private final int[] f27367a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    private final StringBuilder f27368b = new StringBuilder();

    u() {
    }

    private int a(a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f27367a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int n10 = aVar.n();
        int i10 = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 2 && i10 < n10; i12++) {
            int j10 = x.j(aVar, iArr2, i10, x.f27381j);
            sb2.append((char) ((j10 % 10) + 48));
            for (int i13 : iArr2) {
                i10 += i13;
            }
            if (j10 >= 10) {
                i11 |= 1 << (1 - i12);
            }
            if (i12 != 1) {
                i10 = aVar.l(aVar.k(i10));
            }
        }
        if (sb2.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        } else if (Integer.parseInt(sb2.toString()) % 4 == i11) {
            return i10;
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    private static Map<ResultMetadataType, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put(ResultMetadataType.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    /* access modifiers changed from: package-private */
    public k b(int i10, a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb2 = this.f27368b;
        sb2.setLength(0);
        int a10 = a(aVar, iArr, sb2);
        String sb3 = sb2.toString();
        Map<ResultMetadataType, Object> c10 = c(sb3);
        float f10 = (float) i10;
        k kVar = new k(sb3, (byte[]) null, new l[]{new l(((float) (iArr[0] + iArr[1])) / 2.0f, f10), new l((float) a10, f10)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (c10 != null) {
            kVar.i(c10);
        }
        return kVar;
    }
}
