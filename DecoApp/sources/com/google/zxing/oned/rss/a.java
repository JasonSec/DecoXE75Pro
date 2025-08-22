package com.google.zxing.oned.rss;

import com.google.zxing.NotFoundException;
import com.google.zxing.oned.q;

public abstract class a extends q {

    /* renamed from: g  reason: collision with root package name */
    private static final float f27278g = 0.2f;

    /* renamed from: h  reason: collision with root package name */
    private static final float f27279h = 0.45f;

    /* renamed from: i  reason: collision with root package name */
    private static final float f27280i = 0.7916667f;

    /* renamed from: j  reason: collision with root package name */
    private static final float f27281j = 0.89285713f;

    /* renamed from: a  reason: collision with root package name */
    private final int[] f27282a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    private final int[] f27283b;

    /* renamed from: c  reason: collision with root package name */
    private final float[] f27284c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f27285d;

    /* renamed from: e  reason: collision with root package name */
    private final int[] f27286e;

    /* renamed from: f  reason: collision with root package name */
    private final int[] f27287f;

    protected a() {
        int[] iArr = new int[8];
        this.f27283b = iArr;
        this.f27284c = new float[4];
        this.f27285d = new float[4];
        this.f27286e = new int[(iArr.length / 2)];
        this.f27287f = new int[(iArr.length / 2)];
    }

    @Deprecated
    protected static int h(int[] iArr) {
        return q3.a.d(iArr);
    }

    protected static void i(int[] iArr, float[] fArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 < f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] - 1;
    }

    protected static void p(int[] iArr, float[] fArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 > f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] + 1;
    }

    protected static boolean q(int[] iArr) {
        int i10 = iArr[0] + iArr[1];
        float f10 = ((float) i10) / ((float) ((iArr[2] + i10) + iArr[3]));
        if (f10 >= f27280i && f10 <= f27281j) {
            int i11 = Integer.MAX_VALUE;
            int i12 = Integer.MIN_VALUE;
            for (int i13 : iArr) {
                if (i13 > i12) {
                    i12 = i13;
                }
                if (i13 < i11) {
                    i11 = i13;
                }
            }
            if (i12 < i11 * 10) {
                return true;
            }
        }
        return false;
    }

    protected static int r(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            if (q.e(iArr, iArr2[i10], f27279h) < 0.2f) {
                return i10;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* access modifiers changed from: protected */
    public final int[] j() {
        return this.f27283b;
    }

    /* access modifiers changed from: protected */
    public final int[] k() {
        return this.f27282a;
    }

    /* access modifiers changed from: protected */
    public final int[] l() {
        return this.f27287f;
    }

    /* access modifiers changed from: protected */
    public final float[] m() {
        return this.f27285d;
    }

    /* access modifiers changed from: protected */
    public final int[] n() {
        return this.f27286e;
    }

    /* access modifiers changed from: protected */
    public final float[] o() {
        return this.f27284c;
    }
}
