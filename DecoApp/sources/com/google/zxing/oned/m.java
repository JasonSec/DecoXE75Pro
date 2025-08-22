package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.Map;

public final class m extends q {

    /* renamed from: b  reason: collision with root package name */
    private static final float f27261b = 0.38f;

    /* renamed from: c  reason: collision with root package name */
    private static final float f27262c = 0.5f;

    /* renamed from: d  reason: collision with root package name */
    private static final int f27263d = 3;

    /* renamed from: e  reason: collision with root package name */
    private static final int f27264e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final int f27265f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f27266g = {6, 8, 10, 12, 14};

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f27267h = {1, 1, 1, 1};

    /* renamed from: i  reason: collision with root package name */
    private static final int[][] f27268i = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: j  reason: collision with root package name */
    private static final int[][] f27269j = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a  reason: collision with root package name */
    private int f27270a = -1;

    private static int h(int[] iArr) throws NotFoundException {
        int length = f27269j.length;
        float f10 = 0.38f;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            float e10 = q.e(iArr, f27269j[i11], 0.5f);
            if (e10 < f10) {
                i10 = i11;
                f10 = e10;
            } else if (e10 == f10) {
                i10 = -1;
            }
        }
        if (i10 >= 0) {
            return i10 % 10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:6|7) */
    /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
        r0 = l(r7, r0, f27268i[1]);
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0012 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int[] i(com.google.zxing.common.a r7) throws com.google.zxing.NotFoundException {
        /*
            r6 = this;
            r7.r()
            int r0 = m(r7)     // Catch:{ all -> 0x0035 }
            r1 = 1
            r2 = 0
            int[][] r3 = f27268i     // Catch:{ NotFoundException -> 0x0012 }
            r3 = r3[r2]     // Catch:{ NotFoundException -> 0x0012 }
            int[] r0 = l(r7, r0, r3)     // Catch:{ NotFoundException -> 0x0012 }
            goto L_0x001a
        L_0x0012:
            int[][] r3 = f27268i     // Catch:{ all -> 0x0035 }
            r3 = r3[r1]     // Catch:{ all -> 0x0035 }
            int[] r0 = l(r7, r0, r3)     // Catch:{ all -> 0x0035 }
        L_0x001a:
            r3 = r0[r2]     // Catch:{ all -> 0x0035 }
            r6.n(r7, r3)     // Catch:{ all -> 0x0035 }
            r3 = r0[r2]     // Catch:{ all -> 0x0035 }
            int r4 = r7.n()     // Catch:{ all -> 0x0035 }
            r5 = r0[r1]     // Catch:{ all -> 0x0035 }
            int r4 = r4 - r5
            r0[r2] = r4     // Catch:{ all -> 0x0035 }
            int r2 = r7.n()     // Catch:{ all -> 0x0035 }
            int r2 = r2 - r3
            r0[r1] = r2     // Catch:{ all -> 0x0035 }
            r7.r()
            return r0
        L_0x0035:
            r0 = move-exception
            r7.r()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.m.i(com.google.zxing.common.a):int[]");
    }

    private static void j(a aVar, int i10, int i11, StringBuilder sb2) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i10 < i11) {
            q.f(aVar, i10, iArr);
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = i12 * 2;
                iArr2[i12] = iArr[i13];
                iArr3[i12] = iArr[i13 + 1];
            }
            sb2.append((char) (h(iArr2) + 48));
            sb2.append((char) (h(iArr3) + 48));
            for (int i14 = 0; i14 < 10; i14++) {
                i10 += iArr[i14];
            }
        }
    }

    private int[] k(a aVar) throws NotFoundException {
        int[] l10 = l(aVar, m(aVar), f27267h);
        int i10 = l10[1];
        int i11 = l10[0];
        this.f27270a = (i10 - i11) / 4;
        n(aVar, i11);
        return l10;
    }

    private static int[] l(a aVar, int i10, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int n10 = aVar.n();
        int i11 = i10;
        boolean z10 = false;
        int i12 = 0;
        while (i10 < n10) {
            if (aVar.i(i10) != z10) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else if (q.e(iArr2, iArr, 0.5f) < 0.38f) {
                    return new int[]{i11, i10};
                } else {
                    i11 += iArr2[0] + iArr2[1];
                    int i13 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i12] = 0;
                    i12--;
                }
                iArr2[i12] = 1;
                z10 = !z10;
            }
            i10++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int m(a aVar) throws NotFoundException {
        int n10 = aVar.n();
        int k10 = aVar.k(0);
        if (k10 != n10) {
            return k10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private void n(a aVar, int i10) throws NotFoundException {
        int i11 = this.f27270a * 10;
        if (i11 >= i10) {
            i11 = i10;
        }
        int i12 = i10 - 1;
        while (i11 > 0 && i12 >= 0 && !aVar.i(i12)) {
            i11--;
            i12--;
        }
        if (i11 != 0) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public k b(int i10, a aVar, Map<DecodeHintType, ?> map) throws FormatException, NotFoundException {
        boolean z10;
        int[] k10 = k(aVar);
        int[] i11 = i(aVar);
        StringBuilder sb2 = new StringBuilder(20);
        j(aVar, k10[1], i11[0], sb2);
        String sb3 = sb2.toString();
        int[] iArr = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f27266g;
        }
        int length = sb3.length();
        int length2 = iArr.length;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i12 >= length2) {
                z10 = false;
                break;
            }
            int i14 = iArr[i12];
            if (length == i14) {
                z10 = true;
                break;
            }
            if (i14 > i13) {
                i13 = i14;
            }
            i12++;
        }
        if (!z10 && length > i13) {
            z10 = true;
        }
        if (z10) {
            float f10 = (float) i10;
            return new k(sb3, (byte[]) null, new l[]{new l((float) k10[1], f10), new l((float) i11[0], f10)}, BarcodeFormat.ITF);
        }
        throw FormatException.getFormatInstance();
    }
}
