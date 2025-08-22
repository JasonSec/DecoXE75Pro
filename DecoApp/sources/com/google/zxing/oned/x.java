package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.a;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.m;
import java.util.Arrays;
import java.util.Map;

public abstract class x extends q {

    /* renamed from: d  reason: collision with root package name */
    private static final float f27375d = 0.48f;

    /* renamed from: e  reason: collision with root package name */
    private static final float f27376e = 0.7f;

    /* renamed from: f  reason: collision with root package name */
    static final int[] f27377f = {1, 1, 1};

    /* renamed from: g  reason: collision with root package name */
    static final int[] f27378g = {1, 1, 1, 1, 1};

    /* renamed from: h  reason: collision with root package name */
    static final int[] f27379h = {1, 1, 1, 1, 1, 1};

    /* renamed from: i  reason: collision with root package name */
    static final int[][] f27380i;

    /* renamed from: j  reason: collision with root package name */
    static final int[][] f27381j;

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f27382a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    private final w f27383b = new w();

    /* renamed from: c  reason: collision with root package name */
    private final l f27384c = new l();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f27380i = iArr;
        int[][] iArr2 = new int[20][];
        f27381j = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f27380i[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            f27381j[i10] = iArr4;
        }
    }

    protected x() {
    }

    static boolean i(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i10 = length - 1;
        return r(charSequence.subSequence(0, i10)) == Character.digit(charSequence.charAt(i10), 10);
    }

    static int j(a aVar, int[] iArr, int i10, int[][] iArr2) throws NotFoundException {
        q.f(aVar, i10, iArr);
        int length = iArr2.length;
        float f10 = f27375d;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float e10 = q.e(iArr, iArr2[i12], 0.7f);
            if (e10 < f10) {
                i11 = i12;
                f10 = e10;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    static int[] n(a aVar, int i10, boolean z10, int[] iArr) throws NotFoundException {
        return o(aVar, i10, z10, iArr, new int[iArr.length]);
    }

    private static int[] o(a aVar, int i10, boolean z10, int[] iArr, int[] iArr2) throws NotFoundException {
        int n10 = aVar.n();
        int l10 = z10 ? aVar.l(i10) : aVar.k(i10);
        int length = iArr.length;
        boolean z11 = z10;
        int i11 = 0;
        int i12 = l10;
        while (l10 < n10) {
            if (aVar.i(l10) != z11) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else if (q.e(iArr2, iArr, 0.7f) < f27375d) {
                    return new int[]{i12, l10};
                } else {
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                }
                iArr2[i11] = 1;
                z11 = !z11;
            }
            l10++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    static int[] p(a aVar) throws NotFoundException {
        int[] iArr = new int[f27377f.length];
        int[] iArr2 = null;
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            int[] iArr3 = f27377f;
            Arrays.fill(iArr, 0, iArr3.length, 0);
            iArr2 = o(aVar, i10, false, iArr3, iArr);
            int i11 = iArr2[0];
            int i12 = iArr2[1];
            int i13 = i11 - (i12 - i11);
            if (i13 >= 0) {
                z10 = aVar.p(i13, i11, false);
            }
            i10 = i12;
        }
        return iArr2;
    }

    static int r(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int charAt = charSequence.charAt(i11) - '0';
            if (charAt < 0 || charAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i10 += charAt;
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int charAt2 = charSequence.charAt(i13) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i12 += charAt2;
        }
        return (1000 - i12) % 10;
    }

    public k b(int i10, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return m(i10, aVar, p(aVar), map);
    }

    /* access modifiers changed from: package-private */
    public boolean h(String str) throws FormatException {
        return i(str);
    }

    /* access modifiers changed from: package-private */
    public int[] k(a aVar, int i10) throws NotFoundException {
        return n(aVar, i10, false, f27377f);
    }

    /* access modifiers changed from: protected */
    public abstract int l(a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException;

    public k m(int i10, a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int i11;
        String c10;
        int[] iArr2 = null;
        m mVar = map == null ? null : (m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        boolean z10 = true;
        if (mVar != null) {
            mVar.a(new l(((float) (iArr[0] + iArr[1])) / 2.0f, (float) i10));
        }
        StringBuilder sb2 = this.f27382a;
        sb2.setLength(0);
        int l10 = l(aVar, iArr, sb2);
        if (mVar != null) {
            mVar.a(new l((float) l10, (float) i10));
        }
        int[] k10 = k(aVar, l10);
        if (mVar != null) {
            mVar.a(new l(((float) (k10[0] + k10[1])) / 2.0f, (float) i10));
        }
        int i12 = k10[1];
        int i13 = (i12 - k10[0]) + i12;
        if (i13 >= aVar.n() || !aVar.p(i12, i13, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String sb3 = sb2.toString();
        if (sb3.length() < 8) {
            throw FormatException.getFormatInstance();
        } else if (h(sb3)) {
            BarcodeFormat q10 = q();
            float f10 = (float) i10;
            k kVar = new k(sb3, (byte[]) null, new l[]{new l(((float) (iArr[1] + iArr[0])) / 2.0f, f10), new l(((float) (k10[1] + k10[0])) / 2.0f, f10)}, q10);
            try {
                k a10 = this.f27383b.a(i10, aVar, k10[1]);
                kVar.j(ResultMetadataType.UPC_EAN_EXTENSION, a10.g());
                kVar.i(a10.e());
                kVar.a(a10.f());
                i11 = a10.g().length();
            } catch (ReaderException unused) {
                i11 = 0;
            }
            if (map != null) {
                iArr2 = (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS);
            }
            if (iArr2 != null) {
                int length = iArr2.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        z10 = false;
                        break;
                    } else if (i11 == iArr2[i14]) {
                        break;
                    } else {
                        i14++;
                    }
                }
                if (!z10) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            if ((q10 == BarcodeFormat.EAN_13 || q10 == BarcodeFormat.UPC_A) && (c10 = this.f27384c.c(sb3)) != null) {
                kVar.j(ResultMetadataType.POSSIBLE_COUNTRY, c10);
            }
            return kVar;
        } else {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* access modifiers changed from: package-private */
    public abstract BarcodeFormat q();
}
