package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class QuantizerWu implements e6 {

    /* renamed from: g  reason: collision with root package name */
    private static final int f23404g = 5;

    /* renamed from: h  reason: collision with root package name */
    private static final int f23405h = 33;

    /* renamed from: i  reason: collision with root package name */
    private static final int f23406i = 35937;

    /* renamed from: a  reason: collision with root package name */
    int[] f23407a;

    /* renamed from: b  reason: collision with root package name */
    int[] f23408b;

    /* renamed from: c  reason: collision with root package name */
    int[] f23409c;

    /* renamed from: d  reason: collision with root package name */
    int[] f23410d;

    /* renamed from: e  reason: collision with root package name */
    double[] f23411e;

    /* renamed from: f  reason: collision with root package name */
    b[] f23412f;

    private enum Direction {
        RED,
        GREEN,
        BLUE
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f23413a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.google.android.material.color.utilities.QuantizerWu$Direction[] r0 = com.google.android.material.color.utilities.QuantizerWu.Direction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f23413a = r0
                com.google.android.material.color.utilities.QuantizerWu$Direction r1 = com.google.android.material.color.utilities.QuantizerWu.Direction.RED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f23413a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.material.color.utilities.QuantizerWu$Direction r1 = com.google.android.material.color.utilities.QuantizerWu.Direction.GREEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f23413a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.material.color.utilities.QuantizerWu$Direction r1 = com.google.android.material.color.utilities.QuantizerWu.Direction.BLUE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.utilities.QuantizerWu.a.<clinit>():void");
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        int f23414a;

        /* renamed from: b  reason: collision with root package name */
        int f23415b;

        /* renamed from: c  reason: collision with root package name */
        int f23416c;

        /* renamed from: d  reason: collision with root package name */
        int f23417d;

        /* renamed from: e  reason: collision with root package name */
        int f23418e;

        /* renamed from: f  reason: collision with root package name */
        int f23419f;

        /* renamed from: g  reason: collision with root package name */
        int f23420g;

        private b() {
            this.f23414a = 0;
            this.f23415b = 0;
            this.f23416c = 0;
            this.f23417d = 0;
            this.f23418e = 0;
            this.f23419f = 0;
            this.f23420g = 0;
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private static final class c {

        /* renamed from: a  reason: collision with root package name */
        int f23421a;

        c(int i10, int i11) {
            this.f23421a = i11;
        }
    }

    private static final class d {

        /* renamed from: a  reason: collision with root package name */
        int f23422a;

        /* renamed from: b  reason: collision with root package name */
        double f23423b;

        d(int i10, double d10) {
            this.f23422a = i10;
            this.f23423b = d10;
        }
    }

    static int b(b bVar, Direction direction, int[] iArr) {
        int i10;
        int i11;
        int i12 = a.f23413a[direction.ordinal()];
        if (i12 == 1) {
            i10 = (-iArr[h(bVar.f23414a, bVar.f23417d, bVar.f23419f)]) + iArr[h(bVar.f23414a, bVar.f23417d, bVar.f23418e)] + iArr[h(bVar.f23414a, bVar.f23416c, bVar.f23419f)];
            i11 = iArr[h(bVar.f23414a, bVar.f23416c, bVar.f23418e)];
        } else if (i12 == 2) {
            i10 = (-iArr[h(bVar.f23415b, bVar.f23416c, bVar.f23419f)]) + iArr[h(bVar.f23415b, bVar.f23416c, bVar.f23418e)] + iArr[h(bVar.f23414a, bVar.f23416c, bVar.f23419f)];
            i11 = iArr[h(bVar.f23414a, bVar.f23416c, bVar.f23418e)];
        } else if (i12 == 3) {
            i10 = (-iArr[h(bVar.f23415b, bVar.f23417d, bVar.f23418e)]) + iArr[h(bVar.f23415b, bVar.f23416c, bVar.f23418e)] + iArr[h(bVar.f23414a, bVar.f23417d, bVar.f23418e)];
            i11 = iArr[h(bVar.f23414a, bVar.f23416c, bVar.f23418e)];
        } else {
            throw new IllegalArgumentException("unexpected direction " + direction);
        }
        return i10 - i11;
    }

    static int h(int i10, int i11, int i12) {
        return (i10 << 10) + (i10 << 6) + i10 + (i11 << 5) + i11 + i12;
    }

    static int j(b bVar, Direction direction, int i10, int[] iArr) {
        int i11;
        int i12;
        int i13 = a.f23413a[direction.ordinal()];
        if (i13 == 1) {
            i11 = (iArr[h(i10, bVar.f23417d, bVar.f23419f)] - iArr[h(i10, bVar.f23417d, bVar.f23418e)]) - iArr[h(i10, bVar.f23416c, bVar.f23419f)];
            i12 = iArr[h(i10, bVar.f23416c, bVar.f23418e)];
        } else if (i13 == 2) {
            i11 = (iArr[h(bVar.f23415b, i10, bVar.f23419f)] - iArr[h(bVar.f23415b, i10, bVar.f23418e)]) - iArr[h(bVar.f23414a, i10, bVar.f23419f)];
            i12 = iArr[h(bVar.f23414a, i10, bVar.f23418e)];
        } else if (i13 == 3) {
            i11 = (iArr[h(bVar.f23415b, bVar.f23417d, i10)] - iArr[h(bVar.f23415b, bVar.f23416c, i10)]) - iArr[h(bVar.f23414a, bVar.f23417d, i10)];
            i12 = iArr[h(bVar.f23414a, bVar.f23416c, i10)];
        } else {
            throw new IllegalArgumentException("unexpected direction " + direction);
        }
        return i11 + i12;
    }

    static int l(b bVar, int[] iArr) {
        return ((((((iArr[h(bVar.f23415b, bVar.f23417d, bVar.f23419f)] - iArr[h(bVar.f23415b, bVar.f23417d, bVar.f23418e)]) - iArr[h(bVar.f23415b, bVar.f23416c, bVar.f23419f)]) + iArr[h(bVar.f23415b, bVar.f23416c, bVar.f23418e)]) - iArr[h(bVar.f23414a, bVar.f23417d, bVar.f23419f)]) + iArr[h(bVar.f23414a, bVar.f23417d, bVar.f23418e)]) + iArr[h(bVar.f23414a, bVar.f23416c, bVar.f23419f)]) - iArr[h(bVar.f23414a, bVar.f23416c, bVar.f23418e)];
    }

    public h6 a(int[] iArr, int i10) {
        c(new g6().a(iArr, i10).f23503a);
        e();
        List<Integer> f10 = f(d(i10).f23421a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Integer intValue : f10) {
            linkedHashMap.put(Integer.valueOf(intValue.intValue()), 0);
        }
        return new h6(linkedHashMap);
    }

    /* access modifiers changed from: package-private */
    public void c(Map<Integer, Integer> map) {
        this.f23407a = new int[f23406i];
        this.f23408b = new int[f23406i];
        this.f23409c = new int[f23406i];
        this.f23410d = new int[f23406i];
        this.f23411e = new double[f23406i];
        for (Map.Entry next : map.entrySet()) {
            int intValue = ((Integer) next.getKey()).intValue();
            int intValue2 = ((Integer) next.getValue()).intValue();
            int q10 = c.q(intValue);
            int i10 = c.i(intValue);
            int g10 = c.g(intValue);
            int h10 = h((q10 >> 3) + 1, (i10 >> 3) + 1, (g10 >> 3) + 1);
            int[] iArr = this.f23407a;
            iArr[h10] = iArr[h10] + intValue2;
            int[] iArr2 = this.f23408b;
            iArr2[h10] = iArr2[h10] + (q10 * intValue2);
            int[] iArr3 = this.f23409c;
            iArr3[h10] = iArr3[h10] + (i10 * intValue2);
            int[] iArr4 = this.f23410d;
            iArr4[h10] = iArr4[h10] + (g10 * intValue2);
            double[] dArr = this.f23411e;
            dArr[h10] = dArr[h10] + ((double) (intValue2 * ((q10 * q10) + (i10 * i10) + (g10 * g10))));
        }
    }

    /* access modifiers changed from: package-private */
    public c d(int i10) {
        int i11;
        this.f23412f = new b[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            this.f23412f[i12] = new b((a) null);
        }
        double[] dArr = new double[i10];
        b bVar = this.f23412f[0];
        bVar.f23415b = 32;
        bVar.f23417d = 32;
        bVar.f23419f = 32;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            if (i14 >= i10) {
                i11 = i10;
                break;
            }
            b[] bVarArr = this.f23412f;
            if (g(bVarArr[i13], bVarArr[i14]).booleanValue()) {
                b bVar2 = this.f23412f[i13];
                dArr[i13] = bVar2.f23420g > 1 ? k(bVar2) : 0.0d;
                b bVar3 = this.f23412f[i14];
                dArr[i14] = bVar3.f23420g > 1 ? k(bVar3) : 0.0d;
            } else {
                dArr[i13] = 0.0d;
                i14--;
            }
            double d10 = dArr[0];
            int i15 = 0;
            for (int i16 = 1; i16 <= i14; i16++) {
                double d11 = dArr[i16];
                if (d11 > d10) {
                    i15 = i16;
                    d10 = d11;
                }
            }
            if (d10 <= 0.0d) {
                i11 = i14 + 1;
                break;
            }
            i14++;
            i13 = i15;
        }
        return new c(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public void e() {
        int i10 = 1;
        while (true) {
            int i11 = 33;
            if (i10 < 33) {
                int[] iArr = new int[33];
                int[] iArr2 = new int[33];
                int[] iArr3 = new int[33];
                int[] iArr4 = new int[33];
                double[] dArr = new double[33];
                int i12 = 1;
                while (i12 < i11) {
                    int i13 = 0;
                    int i14 = 0;
                    double d10 = 0.0d;
                    int i15 = 1;
                    int i16 = 0;
                    int i17 = 0;
                    while (i15 < i11) {
                        int h10 = h(i10, i12, i15);
                        int i18 = i13 + this.f23407a[h10];
                        i16 += this.f23408b[h10];
                        i17 += this.f23409c[h10];
                        i14 += this.f23410d[h10];
                        d10 += this.f23411e[h10];
                        iArr[i15] = iArr[i15] + i18;
                        iArr2[i15] = iArr2[i15] + i16;
                        iArr3[i15] = iArr3[i15] + i17;
                        iArr4[i15] = iArr4[i15] + i14;
                        dArr[i15] = dArr[i15] + d10;
                        int h11 = h(i10 - 1, i12, i15);
                        int i19 = i18;
                        int[] iArr5 = this.f23407a;
                        iArr5[h10] = iArr5[h11] + iArr[i15];
                        int[] iArr6 = this.f23408b;
                        iArr6[h10] = iArr6[h11] + iArr2[i15];
                        int[] iArr7 = this.f23409c;
                        iArr7[h10] = iArr7[h11] + iArr3[i15];
                        int[] iArr8 = this.f23410d;
                        iArr8[h10] = iArr8[h11] + iArr4[i15];
                        double[] dArr2 = this.f23411e;
                        dArr2[h10] = dArr2[h11] + dArr[i15];
                        i15++;
                        i13 = i19;
                        i11 = 33;
                    }
                    i12++;
                    i11 = 33;
                }
                i10++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public List<Integer> f(int i10) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            b bVar = this.f23412f[i11];
            int l10 = l(bVar, this.f23407a);
            if (l10 > 0) {
                int l11 = l(bVar, this.f23409c) / l10;
                arrayList.add(Integer.valueOf(((l(bVar, this.f23410d) / l10) & 255) | (((l(bVar, this.f23408b) / l10) & 255) << 16) | -16777216 | ((l11 & 255) << 8)));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public Boolean g(b bVar, b bVar2) {
        int i10;
        int i11;
        b bVar3 = bVar;
        b bVar4 = bVar2;
        int l10 = l(bVar3, this.f23408b);
        int l11 = l(bVar3, this.f23409c);
        int l12 = l(bVar3, this.f23410d);
        int l13 = l(bVar3, this.f23407a);
        Direction direction = Direction.RED;
        b bVar5 = bVar;
        int i12 = l10;
        int i13 = l11;
        int i14 = l12;
        d i15 = i(bVar5, direction, bVar3.f23414a + 1, bVar3.f23415b, i12, i13, i14, l13);
        Direction direction2 = Direction.GREEN;
        d dVar = i15;
        d i16 = i(bVar5, direction2, bVar3.f23416c + 1, bVar3.f23417d, i12, i13, i14, l13);
        Direction direction3 = Direction.BLUE;
        d dVar2 = i16;
        d i17 = i(bVar5, direction3, bVar3.f23418e + 1, bVar3.f23419f, i12, i13, i14, l13);
        d dVar3 = dVar;
        double d10 = dVar3.f23423b;
        double d11 = dVar2.f23423b;
        double d12 = i17.f23423b;
        if (d10 < d11 || d10 < d12) {
            direction = (d11 < d10 || d11 < d12) ? direction3 : direction2;
        } else if (dVar3.f23422a < 0) {
            return Boolean.FALSE;
        }
        bVar4.f23415b = bVar3.f23415b;
        bVar4.f23417d = bVar3.f23417d;
        bVar4.f23419f = bVar3.f23419f;
        int i18 = a.f23413a[direction.ordinal()];
        if (i18 == 1) {
            int i19 = dVar3.f23422a;
            bVar3.f23415b = i19;
            bVar4.f23414a = i19;
            i11 = bVar3.f23416c;
        } else if (i18 != 2) {
            if (i18 == 3) {
                i10 = i17.f23422a;
                bVar3.f23419f = i10;
                bVar4.f23414a = bVar3.f23414a;
                bVar4.f23416c = bVar3.f23416c;
                bVar4.f23418e = i10;
            }
            bVar3.f23420g = (bVar3.f23415b - bVar3.f23414a) * (bVar3.f23417d - bVar3.f23416c) * (bVar3.f23419f - bVar3.f23418e);
            bVar4.f23420g = (bVar4.f23415b - bVar4.f23414a) * (bVar4.f23417d - bVar4.f23416c) * (bVar4.f23419f - bVar4.f23418e);
            return Boolean.TRUE;
        } else {
            i11 = dVar2.f23422a;
            bVar3.f23417d = i11;
            bVar4.f23414a = bVar3.f23414a;
        }
        bVar4.f23416c = i11;
        i10 = bVar3.f23418e;
        bVar4.f23418e = i10;
        bVar3.f23420g = (bVar3.f23415b - bVar3.f23414a) * (bVar3.f23417d - bVar3.f23416c) * (bVar3.f23419f - bVar3.f23418e);
        bVar4.f23420g = (bVar4.f23415b - bVar4.f23414a) * (bVar4.f23417d - bVar4.f23416c) * (bVar4.f23419f - bVar4.f23418e);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: package-private */
    public d i(b bVar, Direction direction, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16;
        QuantizerWu quantizerWu = this;
        b bVar2 = bVar;
        Direction direction2 = direction;
        int b10 = b(bVar2, direction2, quantizerWu.f23408b);
        int b11 = b(bVar2, direction2, quantizerWu.f23409c);
        int b12 = b(bVar2, direction2, quantizerWu.f23410d);
        int b13 = b(bVar2, direction2, quantizerWu.f23407a);
        int i17 = i11;
        int i18 = -1;
        double d10 = 0.0d;
        int i19 = i10;
        while (i19 < i17) {
            int j10 = j(bVar2, direction2, i19, quantizerWu.f23408b) + b10;
            int j11 = j(bVar2, direction2, i19, quantizerWu.f23409c) + b11;
            int j12 = j(bVar2, direction2, i19, quantizerWu.f23410d) + b12;
            int j13 = j(bVar2, direction2, i19, quantizerWu.f23407a) + b13;
            if (j13 == 0) {
                i16 = b10;
            } else {
                i16 = b10;
                double d11 = ((double) (((j10 * j10) + (j11 * j11)) + (j12 * j12))) / ((double) j13);
                int i20 = i12 - j10;
                int i21 = i13 - j11;
                int i22 = i14 - j12;
                int i23 = i15 - j13;
                if (i23 != 0) {
                    double d12 = d11 + (((double) (((i20 * i20) + (i21 * i21)) + (i22 * i22))) / ((double) i23));
                    if (d12 > d10) {
                        d10 = d12;
                        i18 = i19;
                    }
                }
            }
            i19++;
            quantizerWu = this;
            bVar2 = bVar;
            direction2 = direction;
            b10 = i16;
        }
        return new d(i18, d10);
    }

    /* access modifiers changed from: package-private */
    public double k(b bVar) {
        int l10 = l(bVar, this.f23408b);
        int l11 = l(bVar, this.f23409c);
        int l12 = l(bVar, this.f23410d);
        return (((((((this.f23411e[h(bVar.f23415b, bVar.f23417d, bVar.f23419f)] - this.f23411e[h(bVar.f23415b, bVar.f23417d, bVar.f23418e)]) - this.f23411e[h(bVar.f23415b, bVar.f23416c, bVar.f23419f)]) + this.f23411e[h(bVar.f23415b, bVar.f23416c, bVar.f23418e)]) - this.f23411e[h(bVar.f23414a, bVar.f23417d, bVar.f23419f)]) + this.f23411e[h(bVar.f23414a, bVar.f23417d, bVar.f23418e)]) + this.f23411e[h(bVar.f23414a, bVar.f23416c, bVar.f23419f)]) - this.f23411e[h(bVar.f23414a, bVar.f23416c, bVar.f23418e)]) - (((double) (((l10 * l10) + (l11 * l11)) + (l12 * l12))) / ((double) l(bVar, this.f23407a)));
    }
}
