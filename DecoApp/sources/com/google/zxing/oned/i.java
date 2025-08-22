package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.b;
import java.util.Map;

public final class i extends y {

    /* renamed from: a  reason: collision with root package name */
    private static final int f27256a = 95;

    public b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.a(str, barcodeFormat, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }

    public boolean[] d(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + x.r(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        } else if (length == 13) {
            try {
                if (!x.i(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
        }
        int i10 = h.f27254l[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int c10 = r.c(zArr, 0, x.f27377f, true) + 0;
        for (int i11 = 1; i11 <= 6; i11++) {
            int digit = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                digit += 10;
            }
            c10 += r.c(zArr, c10, x.f27381j[digit], false);
        }
        int c11 = c10 + r.c(zArr, c10, x.f27378g, false);
        for (int i12 = 7; i12 <= 12; i12++) {
            c11 += r.c(zArr, c11, x.f27380i[Character.digit(str.charAt(i12), 10)], true);
        }
        r.c(zArr, c11, x.f27377f, true);
        return zArr;
    }
}
