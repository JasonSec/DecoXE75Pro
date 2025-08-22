package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.b;
import java.util.ArrayList;
import java.util.Map;
import org.apache.commons.net.telnet.f;

public final class Code128Writer extends r {

    /* renamed from: a  reason: collision with root package name */
    private static final int f27194a = 103;

    /* renamed from: b  reason: collision with root package name */
    private static final int f27195b = 104;

    /* renamed from: c  reason: collision with root package name */
    private static final int f27196c = 105;

    /* renamed from: d  reason: collision with root package name */
    private static final int f27197d = 101;

    /* renamed from: e  reason: collision with root package name */
    private static final int f27198e = 100;

    /* renamed from: f  reason: collision with root package name */
    private static final int f27199f = 99;

    /* renamed from: g  reason: collision with root package name */
    private static final int f27200g = 106;

    /* renamed from: h  reason: collision with root package name */
    private static final char f27201h = 'ñ';

    /* renamed from: i  reason: collision with root package name */
    private static final char f27202i = 'ò';

    /* renamed from: j  reason: collision with root package name */
    private static final char f27203j = 'ó';

    /* renamed from: k  reason: collision with root package name */
    private static final char f27204k = 'ô';

    /* renamed from: l  reason: collision with root package name */
    private static final int f27205l = 102;

    /* renamed from: m  reason: collision with root package name */
    private static final int f27206m = 97;

    /* renamed from: n  reason: collision with root package name */
    private static final int f27207n = 96;

    /* renamed from: o  reason: collision with root package name */
    private static final int f27208o = 101;

    /* renamed from: p  reason: collision with root package name */
    private static final int f27209p = 100;

    private enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        r5 = r5.charAt(r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int g(java.lang.CharSequence r5, int r6, int r7) {
        /*
            com.google.zxing.oned.Code128Writer$CType r0 = h(r5, r6)
            com.google.zxing.oned.Code128Writer$CType r1 = com.google.zxing.oned.Code128Writer.CType.ONE_DIGIT
            r2 = 100
            if (r0 != r1) goto L_0x000b
            return r2
        L_0x000b:
            com.google.zxing.oned.Code128Writer$CType r3 = com.google.zxing.oned.Code128Writer.CType.UNCODABLE
            if (r0 != r3) goto L_0x0027
            int r0 = r5.length()
            if (r6 >= r0) goto L_0x0026
            char r5 = r5.charAt(r6)
            r6 = 32
            r0 = 101(0x65, float:1.42E-43)
            if (r5 < r6) goto L_0x0025
            if (r7 != r0) goto L_0x0026
            r6 = 96
            if (r5 >= r6) goto L_0x0026
        L_0x0025:
            return r0
        L_0x0026:
            return r2
        L_0x0027:
            r4 = 99
            if (r7 != r4) goto L_0x002c
            return r4
        L_0x002c:
            if (r7 != r2) goto L_0x0060
            com.google.zxing.oned.Code128Writer$CType r7 = com.google.zxing.oned.Code128Writer.CType.FNC_1
            if (r0 != r7) goto L_0x0033
            return r2
        L_0x0033:
            int r0 = r6 + 2
            com.google.zxing.oned.Code128Writer$CType r0 = h(r5, r0)
            if (r0 == r3) goto L_0x005f
            if (r0 != r1) goto L_0x003e
            goto L_0x005f
        L_0x003e:
            if (r0 != r7) goto L_0x004c
            int r6 = r6 + 3
            com.google.zxing.oned.Code128Writer$CType r5 = h(r5, r6)
            com.google.zxing.oned.Code128Writer$CType r6 = com.google.zxing.oned.Code128Writer.CType.TWO_DIGITS
            if (r5 != r6) goto L_0x004b
            return r4
        L_0x004b:
            return r2
        L_0x004c:
            int r6 = r6 + 4
        L_0x004e:
            com.google.zxing.oned.Code128Writer$CType r7 = h(r5, r6)
            com.google.zxing.oned.Code128Writer$CType r0 = com.google.zxing.oned.Code128Writer.CType.TWO_DIGITS
            if (r7 != r0) goto L_0x0059
            int r6 = r6 + 2
            goto L_0x004e
        L_0x0059:
            com.google.zxing.oned.Code128Writer$CType r5 = com.google.zxing.oned.Code128Writer.CType.ONE_DIGIT
            if (r7 != r5) goto L_0x005e
            return r2
        L_0x005e:
            return r4
        L_0x005f:
            return r2
        L_0x0060:
            com.google.zxing.oned.Code128Writer$CType r7 = com.google.zxing.oned.Code128Writer.CType.FNC_1
            if (r0 != r7) goto L_0x006a
            int r6 = r6 + 1
            com.google.zxing.oned.Code128Writer$CType r0 = h(r5, r6)
        L_0x006a:
            com.google.zxing.oned.Code128Writer$CType r5 = com.google.zxing.oned.Code128Writer.CType.TWO_DIGITS
            if (r0 != r5) goto L_0x006f
            return r4
        L_0x006f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code128Writer.g(java.lang.CharSequence, int, int):int");
    }

    private static CType h(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        if (i10 >= length) {
            return CType.UNCODABLE;
        }
        char charAt = charSequence.charAt(i10);
        if (charAt == 241) {
            return CType.FNC_1;
        }
        if (charAt < '0' || charAt > '9') {
            return CType.UNCODABLE;
        }
        int i11 = i10 + 1;
        if (i11 >= length) {
            return CType.ONE_DIGIT;
        }
        char charAt2 = charSequence.charAt(i11);
        return (charAt2 < '0' || charAt2 > '9') ? CType.ONE_DIGIT : CType.TWO_DIGITS;
    }

    public b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.a(str, barcodeFormat, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }

    public boolean[] d(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            switch (charAt) {
                case 241:
                case 242:
                case 243:
                case f.f95296m /*244*/:
                    break;
                default:
                    if (charAt <= 127) {
                        break;
                    } else {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(charAt)));
                    }
            }
        }
        ArrayList<int[]> arrayList = new ArrayList<>();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1;
        while (true) {
            int i16 = 103;
            if (i12 < length) {
                int g10 = g(str, i12, i14);
                int i17 = 100;
                if (g10 == i14) {
                    switch (str.charAt(i12)) {
                        case 241:
                            i17 = 102;
                            break;
                        case 242:
                            i17 = 97;
                            break;
                        case 243:
                            i17 = 96;
                            break;
                        case f.f95296m /*244*/:
                            if (i14 == 101) {
                                i17 = 101;
                                break;
                            }
                            break;
                        default:
                            if (i14 != 100) {
                                if (i14 == 101) {
                                    i17 = str.charAt(i12) - ' ';
                                    if (i17 < 0) {
                                        i17 += 96;
                                        break;
                                    }
                                } else {
                                    i17 = Integer.parseInt(str.substring(i12, i12 + 2));
                                    i12++;
                                    break;
                                }
                            } else {
                                i17 = str.charAt(i12) - ' ';
                                break;
                            }
                            break;
                    }
                    i12++;
                } else {
                    if (i14 != 0) {
                        i16 = g10;
                    } else if (g10 == 100) {
                        i16 = 104;
                    } else if (g10 != 101) {
                        i16 = 105;
                    }
                    i17 = i16;
                    i14 = g10;
                }
                arrayList.add(c.f27225a[i17]);
                i13 += i17 * i15;
                if (i12 != 0) {
                    i15++;
                }
            } else {
                int[][] iArr = c.f27225a;
                arrayList.add(iArr[i13 % 103]);
                arrayList.add(iArr[106]);
                int i18 = 0;
                for (int[] iArr2 : arrayList) {
                    for (int i19 : (int[]) r13.next()) {
                        i18 += i19;
                    }
                }
                boolean[] zArr = new boolean[i18];
                for (int[] c10 : arrayList) {
                    i10 += r.c(zArr, i10, c10, true);
                }
                return zArr;
            }
        }
    }
}
