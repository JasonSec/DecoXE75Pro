package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.l;
import com.google.zxing.m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class FinderPatternFinder {

    /* renamed from: f  reason: collision with root package name */
    private static final int f27533f = 2;

    /* renamed from: g  reason: collision with root package name */
    protected static final int f27534g = 3;

    /* renamed from: h  reason: collision with root package name */
    protected static final int f27535h = 97;

    /* renamed from: a  reason: collision with root package name */
    private final b f27536a;

    /* renamed from: b  reason: collision with root package name */
    private final List<d> f27537b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f27538c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f27539d;

    /* renamed from: e  reason: collision with root package name */
    private final m f27540e;

    private static final class CenterComparator implements Serializable, Comparator<d> {
        private final float average;

        private CenterComparator(float f10) {
            this.average = f10;
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            int compare = Integer.compare(dVar2.h(), dVar.h());
            return compare == 0 ? Float.compare(Math.abs(dVar.i() - this.average), Math.abs(dVar2.i() - this.average)) : compare;
        }
    }

    private static final class FurthestFromAverageComparator implements Serializable, Comparator<d> {
        private final float average;

        private FurthestFromAverageComparator(float f10) {
            this.average = f10;
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return Float.compare(Math.abs(dVar2.i() - this.average), Math.abs(dVar.i() - this.average));
        }
    }

    public FinderPatternFinder(b bVar) {
        this(bVar, (m) null);
    }

    public FinderPatternFinder(b bVar, m mVar) {
        this.f27536a = bVar;
        this.f27537b = new ArrayList();
        this.f27539d = new int[5];
        this.f27540e = mVar;
    }

    private static float a(int[] iArr, int i10) {
        return ((float) ((i10 - iArr[4]) - iArr[3])) - (((float) iArr[2]) / 2.0f);
    }

    private boolean c(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int[] j10 = j();
        int i15 = 0;
        while (i10 >= i15 && i11 >= i15 && this.f27536a.f(i11 - i15, i10 - i15)) {
            j10[2] = j10[2] + 1;
            i15++;
        }
        if (j10[2] == 0) {
            return false;
        }
        while (i10 >= i15 && i11 >= i15 && !this.f27536a.f(i11 - i15, i10 - i15)) {
            j10[1] = j10[1] + 1;
            i15++;
        }
        if (j10[1] == 0) {
            return false;
        }
        while (i10 >= i15 && i11 >= i15 && this.f27536a.f(i11 - i15, i10 - i15)) {
            j10[0] = j10[0] + 1;
            i15++;
        }
        if (j10[0] == 0) {
            return false;
        }
        int i16 = this.f27536a.i();
        int n10 = this.f27536a.n();
        int i17 = 1;
        while (true) {
            int i18 = i10 + i17;
            if (i18 < i16 && (i14 = i11 + i17) < n10 && this.f27536a.f(i14, i18)) {
                j10[2] = j10[2] + 1;
                i17++;
            }
        }
        while (true) {
            int i19 = i10 + i17;
            if (i19 < i16 && (i13 = i11 + i17) < n10 && !this.f27536a.f(i13, i19)) {
                j10[3] = j10[3] + 1;
                i17++;
            }
        }
        if (j10[3] == 0) {
            return false;
        }
        while (true) {
            int i20 = i10 + i17;
            if (i20 < i16 && (i12 = i11 + i17) < n10 && this.f27536a.f(i12, i20)) {
                j10[4] = j10[4] + 1;
                i17++;
            }
        }
        if (j10[4] == 0) {
            return false;
        }
        return i(j10);
    }

    private float d(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        b bVar = this.f27536a;
        int n10 = bVar.n();
        int[] j10 = j();
        int i17 = i10;
        while (i17 >= 0 && bVar.f(i17, i11)) {
            j10[2] = j10[2] + 1;
            i17--;
        }
        if (i17 < 0) {
            return Float.NaN;
        }
        while (i17 >= 0 && !bVar.f(i17, i11)) {
            int i18 = j10[1];
            if (i18 > i12) {
                break;
            }
            j10[1] = i18 + 1;
            i17--;
        }
        if (i17 >= 0 && j10[1] <= i12) {
            while (i17 >= 0 && bVar.f(i17, i11) && (i16 = j10[0]) <= i12) {
                j10[0] = i16 + 1;
                i17--;
            }
            if (j10[0] > i12) {
                return Float.NaN;
            }
            int i19 = i10 + 1;
            while (i19 < n10 && bVar.f(i19, i11)) {
                j10[2] = j10[2] + 1;
                i19++;
            }
            if (i19 == n10) {
                return Float.NaN;
            }
            while (i19 < n10 && !bVar.f(i19, i11) && (i15 = j10[3]) < i12) {
                j10[3] = i15 + 1;
                i19++;
            }
            if (i19 != n10 && j10[3] < i12) {
                while (i19 < n10 && bVar.f(i19, i11) && (i14 = j10[4]) < i12) {
                    j10[4] = i14 + 1;
                    i19++;
                }
                int i20 = j10[4];
                if (i20 < i12 && Math.abs(((((j10[0] + j10[1]) + j10[2]) + j10[3]) + i20) - i13) * 5 < i13 && h(j10)) {
                    return a(j10, i19);
                }
            }
        }
        return Float.NaN;
    }

    private float e(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        b bVar = this.f27536a;
        int i17 = bVar.i();
        int[] j10 = j();
        int i18 = i10;
        while (i18 >= 0 && bVar.f(i11, i18)) {
            j10[2] = j10[2] + 1;
            i18--;
        }
        if (i18 < 0) {
            return Float.NaN;
        }
        while (i18 >= 0 && !bVar.f(i11, i18)) {
            int i19 = j10[1];
            if (i19 > i12) {
                break;
            }
            j10[1] = i19 + 1;
            i18--;
        }
        if (i18 >= 0 && j10[1] <= i12) {
            while (i18 >= 0 && bVar.f(i11, i18) && (i16 = j10[0]) <= i12) {
                j10[0] = i16 + 1;
                i18--;
            }
            if (j10[0] > i12) {
                return Float.NaN;
            }
            int i20 = i10 + 1;
            while (i20 < i17 && bVar.f(i11, i20)) {
                j10[2] = j10[2] + 1;
                i20++;
            }
            if (i20 == i17) {
                return Float.NaN;
            }
            while (i20 < i17 && !bVar.f(i11, i20) && (i15 = j10[3]) < i12) {
                j10[3] = i15 + 1;
                i20++;
            }
            if (i20 != i17 && j10[3] < i12) {
                while (i20 < i17 && bVar.f(i11, i20) && (i14 = j10[4]) < i12) {
                    j10[4] = i14 + 1;
                    i20++;
                }
                int i21 = j10[4];
                if (i21 < i12 && Math.abs(((((j10[0] + j10[1]) + j10[2]) + j10[3]) + i21) - i13) * 5 < i13 * 2 && h(j10)) {
                    return a(j10, i20);
                }
            }
        }
        return Float.NaN;
    }

    private int g() {
        if (this.f27537b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d next : this.f27537b) {
            if (next.h() >= 2) {
                if (dVar == null) {
                    dVar = next;
                } else {
                    this.f27538c = true;
                    return ((int) (Math.abs(dVar.c() - next.c()) - Math.abs(dVar.d() - next.d()))) / 2;
                }
            }
        }
        return 0;
    }

    protected static boolean h(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = ((float) i10) / 7.0f;
        float f11 = f10 / 2.0f;
        return Math.abs(f10 - ((float) iArr[0])) < f11 && Math.abs(f10 - ((float) iArr[1])) < f11 && Math.abs((f10 * 3.0f) - ((float) iArr[2])) < 3.0f * f11 && Math.abs(f10 - ((float) iArr[3])) < f11 && Math.abs(f10 - ((float) iArr[4])) < f11;
    }

    protected static boolean i(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = ((float) i10) / 7.0f;
        float f11 = f10 / 1.333f;
        return Math.abs(f10 - ((float) iArr[0])) < f11 && Math.abs(f10 - ((float) iArr[1])) < f11 && Math.abs((f10 * 3.0f) - ((float) iArr[2])) < 3.0f * f11 && Math.abs(f10 - ((float) iArr[3])) < f11 && Math.abs(f10 - ((float) iArr[4])) < f11;
    }

    private int[] j() {
        b(this.f27539d);
        return this.f27539d;
    }

    private boolean o() {
        int size = this.f27537b.size();
        float f10 = 0.0f;
        int i10 = 0;
        float f11 = 0.0f;
        for (d next : this.f27537b) {
            if (next.h() >= 2) {
                i10++;
                f11 += next.i();
            }
        }
        if (i10 < 3) {
            return false;
        }
        float f12 = f11 / ((float) size);
        for (d i11 : this.f27537b) {
            f10 += Math.abs(i11.i() - f12);
        }
        return f10 <= f11 * 0.05f;
    }

    private d[] p() throws NotFoundException {
        int size = this.f27537b.size();
        if (size >= 3) {
            float f10 = 0.0f;
            if (size > 3) {
                float f11 = 0.0f;
                float f12 = 0.0f;
                for (d i10 : this.f27537b) {
                    float i11 = i10.i();
                    f11 += i11;
                    f12 += i11 * i11;
                }
                float f13 = (float) size;
                float f14 = f11 / f13;
                float sqrt = (float) Math.sqrt((double) ((f12 / f13) - (f14 * f14)));
                Collections.sort(this.f27537b, new FurthestFromAverageComparator(f14));
                float max = Math.max(0.2f * f14, sqrt);
                int i12 = 0;
                while (i12 < this.f27537b.size() && this.f27537b.size() > 3) {
                    if (Math.abs(this.f27537b.get(i12).i() - f14) > max) {
                        this.f27537b.remove(i12);
                        i12--;
                    }
                    i12++;
                }
            }
            if (this.f27537b.size() > 3) {
                for (d i13 : this.f27537b) {
                    f10 += i13.i();
                }
                Collections.sort(this.f27537b, new CenterComparator(f10 / ((float) this.f27537b.size())));
                List<d> list = this.f27537b;
                list.subList(3, list.size()).clear();
            }
            return new d[]{this.f27537b.get(0), this.f27537b.get(1), this.f27537b.get(2)};
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* access modifiers changed from: protected */
    public final void b(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr[i10] = 0;
        }
    }

    /* access modifiers changed from: package-private */
    public final e f(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z10 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int i10 = this.f27536a.i();
        int n10 = this.f27536a.n();
        int i11 = (i10 * 3) / 388;
        if (i11 < 3 || z10) {
            i11 = 3;
        }
        int[] iArr = new int[5];
        int i12 = i11 - 1;
        boolean z11 = false;
        while (i12 < i10 && !z11) {
            b(iArr);
            int i13 = 0;
            int i14 = 0;
            while (i13 < n10) {
                if (this.f27536a.f(i13, i12)) {
                    if ((i14 & 1) == 1) {
                        i14++;
                    }
                    iArr[i14] = iArr[i14] + 1;
                } else if ((i14 & 1) != 0) {
                    iArr[i14] = iArr[i14] + 1;
                } else if (i14 != 4) {
                    i14++;
                    iArr[i14] = iArr[i14] + 1;
                } else if (!h(iArr) || !m(iArr, i12, i13)) {
                    q(iArr);
                    i14 = 3;
                } else {
                    if (this.f27538c) {
                        z11 = o();
                    } else {
                        int g10 = g();
                        int i15 = iArr[2];
                        if (g10 > i15) {
                            i12 += (g10 - i15) - 2;
                            i13 = n10 - 1;
                        }
                    }
                    b(iArr);
                    i11 = 2;
                    i14 = 0;
                }
                i13++;
            }
            if (h(iArr) && m(iArr, i12, n10)) {
                i11 = iArr[0];
                if (this.f27538c) {
                    z11 = o();
                }
            }
            i12 += i11;
        }
        d[] p10 = p();
        l.e(p10);
        return new e(p10);
    }

    /* access modifiers changed from: protected */
    public final b k() {
        return this.f27536a;
    }

    /* access modifiers changed from: protected */
    public final List<d> l() {
        return this.f27537b;
    }

    /* access modifiers changed from: protected */
    public final boolean m(int[] iArr, int i10, int i11) {
        boolean z10 = false;
        int i12 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int a10 = (int) a(iArr, i11);
        float e10 = e(i10, a10, iArr[2], i12);
        if (!Float.isNaN(e10)) {
            int i13 = (int) e10;
            float d10 = d(a10, i13, iArr[2], i12);
            if (!Float.isNaN(d10) && c(i13, (int) d10)) {
                float f10 = ((float) i12) / 7.0f;
                int i14 = 0;
                while (true) {
                    if (i14 >= this.f27537b.size()) {
                        break;
                    }
                    d dVar = this.f27537b.get(i14);
                    if (dVar.f(f10, e10, d10)) {
                        this.f27537b.set(i14, dVar.g(e10, d10, f10));
                        z10 = true;
                        break;
                    }
                    i14++;
                }
                if (!z10) {
                    d dVar2 = new d(d10, e10, f10);
                    this.f27537b.add(dVar2);
                    m mVar = this.f27540e;
                    if (mVar != null) {
                        mVar.a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public final boolean n(int[] iArr, int i10, int i11, boolean z10) {
        return m(iArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public final void q(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }
}
