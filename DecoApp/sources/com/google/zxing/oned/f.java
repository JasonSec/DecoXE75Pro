package com.google.zxing.oned;

import androidx.constraintlayout.core.motion.utils.v;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;
import com.google.zxing.k;
import java.util.Arrays;
import java.util.Map;
import org.apache.commons.net.ftp.l;
import org.apache.commons.net.nntp.h;
import org.apache.commons.net.smtp.e;

public final class f extends q {

    /* renamed from: c  reason: collision with root package name */
    static final String f27248c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f27249d = f27248c.toCharArray();

    /* renamed from: e  reason: collision with root package name */
    static final int[] f27250e;

    /* renamed from: f  reason: collision with root package name */
    private static final int f27251f;

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f27252a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    private final int[] f27253b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, v.c.f6186v, 420, 418, 404, v.c.f6167c, 394, 360, 356, e.f95257g, 308, 282, 344, l.f94894v, 326, 300, 278, h.C, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, h.A, 294, 474, 470, 306, l.f94895w};
        f27250e = iArr;
        f27251f = iArr[47];
    }

    private static void h(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        i(charSequence, length - 2, 20);
        i(charSequence, length - 1, 15);
    }

    private static void i(CharSequence charSequence, int i10, int i11) throws ChecksumException {
        int i12 = 0;
        int i13 = 1;
        for (int i14 = i10 - 1; i14 >= 0; i14--) {
            i12 += f27248c.indexOf(charSequence.charAt(i14)) * i13;
            i13++;
            if (i13 > i11) {
                i13 = 1;
            }
        }
        if (charSequence.charAt(i10) != f27249d[i12 % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String j(java.lang.CharSequence r9) throws com.google.zxing.FormatException {
        /*
            int r0 = r9.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r2 = 0
            r3 = r2
        L_0x000b:
            if (r3 >= r0) goto L_0x009b
            char r4 = r9.charAt(r3)
            r5 = 97
            if (r4 < r5) goto L_0x0094
            r5 = 100
            if (r4 > r5) goto L_0x0094
            int r5 = r0 + -1
            if (r3 >= r5) goto L_0x008f
            int r3 = r3 + 1
            char r5 = r9.charAt(r3)
            r6 = 79
            r7 = 90
            r8 = 65
            switch(r4) {
                case 97: goto L_0x0082;
                case 98: goto L_0x004c;
                case 99: goto L_0x003b;
                case 100: goto L_0x002f;
                default: goto L_0x002c;
            }
        L_0x002c:
            r4 = r2
            goto L_0x0094
        L_0x002f:
            if (r5 < r8) goto L_0x0036
            if (r5 > r7) goto L_0x0036
            int r5 = r5 + 32
            goto L_0x0088
        L_0x0036:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L_0x003b:
            if (r5 < r8) goto L_0x0042
            if (r5 > r6) goto L_0x0042
            int r5 = r5 + -32
            goto L_0x0088
        L_0x0042:
            if (r5 != r7) goto L_0x0047
            r4 = 58
            goto L_0x0094
        L_0x0047:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L_0x004c:
            if (r5 < r8) goto L_0x0055
            r4 = 69
            if (r5 > r4) goto L_0x0055
            int r5 = r5 + -38
            goto L_0x0088
        L_0x0055:
            r4 = 70
            if (r5 < r4) goto L_0x0060
            r4 = 74
            if (r5 > r4) goto L_0x0060
            int r5 = r5 + -11
            goto L_0x0088
        L_0x0060:
            r4 = 75
            if (r5 < r4) goto L_0x0069
            if (r5 > r6) goto L_0x0069
            int r5 = r5 + 16
            goto L_0x0088
        L_0x0069:
            r4 = 80
            if (r5 < r4) goto L_0x0074
            r4 = 83
            if (r5 > r4) goto L_0x0074
            int r5 = r5 + 43
            goto L_0x0088
        L_0x0074:
            r4 = 84
            if (r5 < r4) goto L_0x007d
            if (r5 > r7) goto L_0x007d
            r4 = 127(0x7f, float:1.78E-43)
            goto L_0x0094
        L_0x007d:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L_0x0082:
            if (r5 < r8) goto L_0x008a
            if (r5 > r7) goto L_0x008a
            int r5 = r5 + -64
        L_0x0088:
            char r4 = (char) r5
            goto L_0x0094
        L_0x008a:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L_0x008f:
            com.google.zxing.FormatException r9 = com.google.zxing.FormatException.getFormatInstance()
            throw r9
        L_0x0094:
            r1.append(r4)
            int r3 = r3 + 1
            goto L_0x000b
        L_0x009b:
            java.lang.String r9 = r1.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.f.j(java.lang.CharSequence):java.lang.String");
    }

    private int[] k(a aVar) throws NotFoundException {
        int n10 = aVar.n();
        int k10 = aVar.k(0);
        Arrays.fill(this.f27253b, 0);
        int[] iArr = this.f27253b;
        int length = iArr.length;
        boolean z10 = false;
        int i10 = 0;
        int i11 = k10;
        while (k10 < n10) {
            if (aVar.i(k10) != z10) {
                iArr[i10] = iArr[i10] + 1;
            } else {
                if (i10 != length - 1) {
                    i10++;
                } else if (m(iArr) == f27251f) {
                    return new int[]{i11, k10};
                } else {
                    i11 += iArr[0] + iArr[1];
                    int i12 = i10 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i12);
                    iArr[i12] = 0;
                    iArr[i10] = 0;
                    i10--;
                }
                iArr[i10] = 1;
                z10 = !z10;
            }
            k10++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static char l(int i10) throws NotFoundException {
        int i11 = 0;
        while (true) {
            int[] iArr = f27250e;
            if (i11 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            } else if (iArr[i11] == i10) {
                return f27249d[i11];
            } else {
                i11++;
            }
        }
    }

    private static int m(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int round = Math.round((((float) iArr[i13]) * 9.0f) / ((float) i10));
            if (round <= 0 || round > 4) {
                return -1;
            }
            if ((i13 & 1) == 0) {
                for (int i14 = 0; i14 < round; i14++) {
                    i12 = (i12 << 1) | 1;
                }
            } else {
                i12 <<= round;
            }
        }
        return i12;
    }

    public k b(int i10, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] k10 = k(aVar);
        int k11 = aVar.k(k10[1]);
        int n10 = aVar.n();
        int[] iArr = this.f27253b;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f27252a;
        sb2.setLength(0);
        while (true) {
            q.f(aVar, k11, iArr);
            int m10 = m(iArr);
            if (m10 >= 0) {
                char l10 = l(m10);
                sb2.append(l10);
                int i11 = k11;
                for (int i12 : iArr) {
                    i11 += i12;
                }
                int k12 = aVar.k(i11);
                if (l10 == '*') {
                    sb2.deleteCharAt(sb2.length() - 1);
                    int i13 = 0;
                    for (int i14 : iArr) {
                        i13 += i14;
                    }
                    if (k12 == n10 || !aVar.i(k12)) {
                        throw NotFoundException.getNotFoundInstance();
                    } else if (sb2.length() >= 2) {
                        h(sb2);
                        sb2.setLength(sb2.length() - 2);
                        float f10 = (float) i10;
                        return new k(j(sb2), (byte[]) null, new com.google.zxing.l[]{new com.google.zxing.l(((float) (k10[1] + k10[0])) / 2.0f, f10), new com.google.zxing.l(((float) k11) + (((float) i13) / 2.0f), f10)}, BarcodeFormat.CODE_93);
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    k11 = k12;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }
}
