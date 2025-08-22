package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.Arrays;
import java.util.Map;
import jcifs.smb.q;
import org.xbill.DNS.WKSRecord;
import tj.a;

public final class d extends q {

    /* renamed from: e  reason: collision with root package name */
    static final String f27241e = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%";

    /* renamed from: f  reason: collision with root package name */
    static final int[] f27242f = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, q.f91970o1, 76, 28, q.f91968n1, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, WKSRecord.Service.STATSRV, 388, 196, 168, a.L, WKSRecord.Service.NETBIOS_DGM, 42};

    /* renamed from: g  reason: collision with root package name */
    static final int f27243g = 148;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f27244a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f27245b;

    /* renamed from: c  reason: collision with root package name */
    private final StringBuilder f27246c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f27247d;

    public d() {
        this(false);
    }

    public d(boolean z10) {
        this(z10, false);
    }

    public d(boolean z10, boolean z11) {
        this.f27244a = z10;
        this.f27245b = z11;
        this.f27246c = new StringBuilder(20);
        this.f27247d = new int[9];
    }

    private static String h(CharSequence charSequence) throws FormatException {
        int i10;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        while (i11 < length) {
            char charAt = charSequence.charAt(i11);
            if (charAt == '+' || charAt == '$' || charAt == '%' || charAt == '/') {
                i11++;
                char charAt2 = charSequence.charAt(i11);
                if (charAt != '$') {
                    if (charAt != '%') {
                        if (charAt != '+') {
                            if (charAt == '/') {
                                if (charAt2 >= 'A' && charAt2 <= 'O') {
                                    i10 = charAt2 - ' ';
                                } else if (charAt2 == 'Z') {
                                    charAt = ':';
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            }
                        } else if (charAt2 < 'A' || charAt2 > 'Z') {
                            throw FormatException.getFormatInstance();
                        } else {
                            i10 = charAt2 + ' ';
                        }
                    } else if (charAt2 >= 'A' && charAt2 <= 'E') {
                        i10 = charAt2 - '&';
                    } else if (charAt2 >= 'F' && charAt2 <= 'J') {
                        i10 = charAt2 - 11;
                    } else if (charAt2 >= 'K' && charAt2 <= 'O') {
                        i10 = charAt2 + 16;
                    } else if (charAt2 >= 'P' && charAt2 <= 'T') {
                        i10 = charAt2 + '+';
                    } else if (charAt2 != 'U') {
                        if (charAt2 == 'V') {
                            charAt = '@';
                        } else if (charAt2 == 'W') {
                            charAt = '`';
                        } else if (charAt2 == 'X' || charAt2 == 'Y' || charAt2 == 'Z') {
                            charAt = 127;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    }
                    charAt = 0;
                } else if (charAt2 < 'A' || charAt2 > 'Z') {
                    throw FormatException.getFormatInstance();
                } else {
                    i10 = charAt2 - '@';
                }
                charAt = (char) i10;
            }
            sb2.append(charAt);
            i11++;
        }
        return sb2.toString();
    }

    private static int[] i(com.google.zxing.common.a aVar, int[] iArr) throws NotFoundException {
        int n10 = aVar.n();
        int k10 = aVar.k(0);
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
                } else if (k(iArr) != f27243g || !aVar.p(Math.max(0, i11 - ((k10 - i11) / 2)), i11, false)) {
                    i11 += iArr[0] + iArr[1];
                    int i12 = i10 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i12);
                    iArr[i12] = 0;
                    iArr[i10] = 0;
                    i10--;
                } else {
                    return new int[]{i11, k10};
                }
                iArr[i10] = 1;
                z10 = !z10;
            }
            k10++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static char j(int i10) throws NotFoundException {
        int i11 = 0;
        while (true) {
            int[] iArr = f27242f;
            if (i11 < iArr.length) {
                if (iArr[i11] == i10) {
                    return f27241e.charAt(i11);
                }
                i11++;
            } else if (i10 == f27243g) {
                return '*';
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    private static int k(int[] iArr) {
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            int i11 = Integer.MAX_VALUE;
            for (int i12 : iArr) {
                if (i12 < i11 && i12 > i10) {
                    i11 = i12;
                }
            }
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = iArr[i16];
                if (i17 > i11) {
                    i14 |= 1 << ((length - 1) - i16);
                    i13++;
                    i15 += i17;
                }
            }
            if (i13 == 3) {
                for (int i18 = 0; i18 < length && i13 > 0; i18++) {
                    int i19 = iArr[i18];
                    if (i19 > i11) {
                        i13--;
                        if ((i19 << 1) >= i15) {
                            return -1;
                        }
                    }
                }
                return i14;
            } else if (i13 <= 3) {
                return -1;
            } else {
                i10 = i11;
            }
        }
    }

    public k b(int i10, com.google.zxing.common.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] iArr = this.f27247d;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f27246c;
        sb2.setLength(0);
        int[] i11 = i(aVar, iArr);
        int k10 = aVar.k(i11[1]);
        int n10 = aVar.n();
        while (true) {
            q.f(aVar, k10, iArr);
            int k11 = k(iArr);
            if (k11 >= 0) {
                char j10 = j(k11);
                sb2.append(j10);
                int i12 = k10;
                for (int i13 : iArr) {
                    i12 += i13;
                }
                int k12 = aVar.k(i12);
                if (j10 == '*') {
                    sb2.setLength(sb2.length() - 1);
                    int i14 = 0;
                    for (int i15 : iArr) {
                        i14 += i15;
                    }
                    int i16 = (k12 - k10) - i14;
                    if (k12 == n10 || (i16 << 1) >= i14) {
                        if (this.f27244a) {
                            int length = sb2.length() - 1;
                            int i17 = 0;
                            for (int i18 = 0; i18 < length; i18++) {
                                i17 += f27241e.indexOf(this.f27246c.charAt(i18));
                            }
                            if (sb2.charAt(length) == f27241e.charAt(i17 % 43)) {
                                sb2.setLength(length);
                            } else {
                                throw ChecksumException.getChecksumInstance();
                            }
                        }
                        if (sb2.length() != 0) {
                            float f10 = (float) i10;
                            return new k(this.f27245b ? h(sb2) : sb2.toString(), (byte[]) null, new l[]{new l(((float) (i11[1] + i11[0])) / 2.0f, f10), new l(((float) k10) + (((float) i14) / 2.0f), f10)}, BarcodeFormat.CODE_39);
                        }
                        throw NotFoundException.getNotFoundInstance();
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                k10 = k12;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }
}
