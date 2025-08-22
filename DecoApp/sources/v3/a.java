package v3;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.b;
import com.google.zxing.l;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f35120a = {0, 4, 1, 5};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f35121b = {6, 2, 7, 3};

    /* renamed from: c  reason: collision with root package name */
    private static final float f35122c = 0.42f;

    /* renamed from: d  reason: collision with root package name */
    private static final float f35123d = 0.8f;

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f35124e = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f35125f = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* renamed from: g  reason: collision with root package name */
    private static final int f35126g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static final int f35127h = 5;

    /* renamed from: i  reason: collision with root package name */
    private static final int f35128i = 25;

    /* renamed from: j  reason: collision with root package name */
    private static final int f35129j = 5;

    /* renamed from: k  reason: collision with root package name */
    private static final int f35130k = 10;

    private a() {
    }

    private static void a(l[] lVarArr, l[] lVarArr2, int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            lVarArr[iArr[i10]] = lVarArr2[i10];
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0027, code lost:
        if (r3.hasNext() == false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0029, code lost:
        r4 = (com.google.zxing.l[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        if (r7 == null) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0033, code lost:
        r2 = (int) java.lang.Math.max((float) r2, r7.d());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003d, code lost:
        r4 = r4[3];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003f, code lost:
        if (r4 == null) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0041, code lost:
        r2 = java.lang.Math.max(r2, (int) r4.d());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        if (r4 == 0) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        r3 = r0.iterator();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.List<com.google.zxing.l[]> b(boolean r8, com.google.zxing.common.b r9) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x0008:
            r4 = r3
        L_0x0009:
            int r5 = r9.i()
            if (r2 >= r5) goto L_0x0073
            com.google.zxing.l[] r3 = f(r9, r2, r3)
            r5 = r3[r1]
            r6 = 1
            if (r5 != 0) goto L_0x004f
            r5 = 3
            r7 = r3[r5]
            if (r7 != 0) goto L_0x004f
            if (r4 == 0) goto L_0x0073
            java.util.Iterator r3 = r0.iterator()
        L_0x0023:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x004b
            java.lang.Object r4 = r3.next()
            com.google.zxing.l[] r4 = (com.google.zxing.l[]) r4
            r7 = r4[r6]
            if (r7 == 0) goto L_0x003d
            float r2 = (float) r2
            float r7 = r7.d()
            float r2 = java.lang.Math.max(r2, r7)
            int r2 = (int) r2
        L_0x003d:
            r4 = r4[r5]
            if (r4 == 0) goto L_0x0023
            float r4 = r4.d()
            int r4 = (int) r4
            int r2 = java.lang.Math.max(r2, r4)
            goto L_0x0023
        L_0x004b:
            int r2 = r2 + 5
            r3 = r1
            goto L_0x0008
        L_0x004f:
            r0.add(r3)
            if (r8 == 0) goto L_0x0073
            r2 = 2
            r4 = r3[r2]
            if (r4 == 0) goto L_0x0061
            float r4 = r4.c()
            int r4 = (int) r4
            r2 = r3[r2]
            goto L_0x006b
        L_0x0061:
            r2 = 4
            r4 = r3[r2]
            float r4 = r4.c()
            int r4 = (int) r4
            r2 = r3[r2]
        L_0x006b:
            float r2 = r2.d()
            int r2 = (int) r2
            r3 = r4
            r4 = r6
            goto L_0x0009
        L_0x0073:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.a.b(boolean, com.google.zxing.common.b):java.util.List");
    }

    public static b c(b bVar, Map<DecodeHintType, ?> map, boolean z10) throws NotFoundException {
        com.google.zxing.common.b b10 = bVar.b();
        List<l[]> b11 = b(z10, b10);
        if (b11.isEmpty()) {
            b10 = b10.clone();
            b10.q();
            b11 = b(z10, b10);
        }
        return new b(b10, b11);
    }

    private static int[] d(com.google.zxing.common.b bVar, int i10, int i11, int i12, boolean z10, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i13 = 0;
        while (bVar.f(i10, i11) && i10 > 0) {
            int i14 = i13 + 1;
            if (i13 >= 3) {
                break;
            }
            i10--;
            i13 = i14;
        }
        int length = iArr.length;
        boolean z11 = z10;
        int i15 = 0;
        int i16 = i10;
        while (i10 < i12) {
            if (bVar.f(i10, i11) != z11) {
                iArr2[i15] = iArr2[i15] + 1;
            } else {
                if (i15 != length - 1) {
                    i15++;
                } else if (g(iArr2, iArr, 0.8f) < f35122c) {
                    return new int[]{i16, i10};
                } else {
                    i16 += iArr2[0] + iArr2[1];
                    int i17 = i15 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i17);
                    iArr2[i17] = 0;
                    iArr2[i15] = 0;
                    i15--;
                }
                iArr2[i15] = 1;
                z11 = !z11;
            }
            i10++;
        }
        if (i15 != length - 1 || g(iArr2, iArr, 0.8f) >= f35122c) {
            return null;
        }
        return new int[]{i16, i10 - 1};
    }

    private static l[] e(com.google.zxing.common.b bVar, int i10, int i11, int i12, int i13, int[] iArr) {
        boolean z10;
        int i14;
        int i15;
        int i16;
        int i17 = i10;
        l[] lVarArr = new l[4];
        int[] iArr2 = new int[iArr.length];
        int i18 = i12;
        while (true) {
            if (i18 >= i17) {
                z10 = false;
                break;
            }
            int[] d10 = d(bVar, i13, i18, i11, false, iArr, iArr2);
            if (d10 != null) {
                int i19 = i18;
                int[] iArr3 = d10;
                int i20 = i19;
                while (true) {
                    if (i20 <= 0) {
                        i16 = i20;
                        break;
                    }
                    int i21 = i20 - 1;
                    int[] d11 = d(bVar, i13, i21, i11, false, iArr, iArr2);
                    if (d11 == null) {
                        i16 = i21 + 1;
                        break;
                    }
                    iArr3 = d11;
                    i20 = i21;
                }
                float f10 = (float) i16;
                lVarArr[0] = new l((float) iArr3[0], f10);
                lVarArr[1] = new l((float) iArr3[1], f10);
                z10 = true;
                i18 = i16;
            } else {
                i18 += 5;
            }
        }
        int i22 = i18 + 1;
        if (z10) {
            int[] iArr4 = {(int) lVarArr[0].c(), (int) lVarArr[1].c()};
            int i23 = i22;
            int i24 = 0;
            while (true) {
                if (i23 >= i17) {
                    i14 = i24;
                    i15 = i23;
                    break;
                }
                i14 = i24;
                i15 = i23;
                int[] d12 = d(bVar, iArr4[0], i23, i11, false, iArr, iArr2);
                if (d12 == null || Math.abs(iArr4[0] - d12[0]) >= 5 || Math.abs(iArr4[1] - d12[1]) >= 5) {
                    if (i14 > 25) {
                        break;
                    }
                    i24 = i14 + 1;
                } else {
                    iArr4 = d12;
                    i24 = 0;
                }
                i23 = i15 + 1;
            }
            i22 = i15 - (i14 + 1);
            float f11 = (float) i22;
            lVarArr[2] = new l((float) iArr4[0], f11);
            lVarArr[3] = new l((float) iArr4[1], f11);
        }
        if (i22 - i18 < 10) {
            Arrays.fill(lVarArr, (Object) null);
        }
        return lVarArr;
    }

    private static l[] f(com.google.zxing.common.b bVar, int i10, int i11) {
        int i12 = bVar.i();
        int n10 = bVar.n();
        l[] lVarArr = new l[8];
        a(lVarArr, e(bVar, i12, n10, i10, i11, f35124e), f35120a);
        l lVar = lVarArr[4];
        if (lVar != null) {
            i11 = (int) lVar.c();
            i10 = (int) lVarArr[4].d();
        }
        a(lVarArr, e(bVar, i12, n10, i10, i11, f35125f), f35121b);
        return lVarArr;
    }

    private static float g(int[] iArr, int[] iArr2, float f10) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = (float) i10;
        float f12 = f11 / ((float) i11);
        float f13 = f10 * f12;
        float f14 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            float f15 = ((float) iArr2[i13]) * f12;
            float f16 = (float) i14;
            float f17 = f16 > f15 ? f16 - f15 : f15 - f16;
            if (f17 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f17;
        }
        return f14 / f11;
    }
}
