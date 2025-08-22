package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.b;
import java.util.Map;

public final class k extends y {

    /* renamed from: a  reason: collision with root package name */
    private static final int f27258a = 67;

    public b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.a(str, barcodeFormat, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
    }

    public boolean[] d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + x.r(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        } else if (length == 8) {
            try {
                if (!x.i(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[67];
        int c10 = r.c(zArr, 0, x.f27377f, true) + 0;
        for (int i10 = 0; i10 <= 3; i10++) {
            c10 += r.c(zArr, c10, x.f27380i[Character.digit(str.charAt(i10), 10)], false);
        }
        int c11 = c10 + r.c(zArr, c10, x.f27378g, false);
        for (int i11 = 4; i11 <= 7; i11++) {
            c11 += r.c(zArr, c11, x.f27380i[Character.digit(str.charAt(i11), 10)], true);
        }
        r.c(zArr, c11, x.f27377f, true);
        return zArr;
    }
}
