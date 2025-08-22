package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.f;
import com.google.zxing.common.h;
import com.google.zxing.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import q3.c;

public final class Detector {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.b f27085a;

    /* renamed from: b  reason: collision with root package name */
    private final c f27086b;

    private static final class ResultPointsAndTransitionsComparator implements Serializable, Comparator<b> {
        private ResultPointsAndTransitionsComparator() {
        }

        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            return bVar.c() - bVar2.c();
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final l f27087a;

        /* renamed from: b  reason: collision with root package name */
        private final l f27088b;

        /* renamed from: c  reason: collision with root package name */
        private final int f27089c;

        private b(l lVar, l lVar2, int i10) {
            this.f27087a = lVar;
            this.f27088b = lVar2;
            this.f27089c = i10;
        }

        /* access modifiers changed from: package-private */
        public l a() {
            return this.f27087a;
        }

        /* access modifiers changed from: package-private */
        public l b() {
            return this.f27088b;
        }

        /* access modifiers changed from: package-private */
        public int c() {
            return this.f27089c;
        }

        public String toString() {
            return this.f27087a + com.tplink.tpm5.component.more.wan.b.K + this.f27088b + i.c.f16177b + this.f27089c;
        }
    }

    public Detector(com.google.zxing.common.b bVar) throws NotFoundException {
        this.f27085a = bVar;
        this.f27086b = new c(bVar);
    }

    private l a(l lVar, l lVar2, l lVar3, l lVar4, int i10) {
        float f10 = (float) i10;
        float d10 = ((float) d(lVar, lVar2)) / f10;
        float d11 = (float) d(lVar3, lVar4);
        l lVar5 = new l(lVar4.c() + (((lVar4.c() - lVar3.c()) / d11) * d10), lVar4.d() + (d10 * ((lVar4.d() - lVar3.d()) / d11)));
        float d12 = ((float) d(lVar, lVar3)) / f10;
        float d13 = (float) d(lVar2, lVar4);
        l lVar6 = new l(lVar4.c() + (((lVar4.c() - lVar2.c()) / d13) * d12), lVar4.d() + (d12 * ((lVar4.d() - lVar2.d()) / d13)));
        if (f(lVar5)) {
            return (f(lVar6) && Math.abs(h(lVar3, lVar5).c() - h(lVar2, lVar5).c()) > Math.abs(h(lVar3, lVar6).c() - h(lVar2, lVar6).c())) ? lVar6 : lVar5;
        }
        if (f(lVar6)) {
            return lVar6;
        }
        return null;
    }

    private l b(l lVar, l lVar2, l lVar3, l lVar4, int i10, int i11) {
        float d10 = ((float) d(lVar, lVar2)) / ((float) i10);
        float d11 = (float) d(lVar3, lVar4);
        l lVar5 = new l(lVar4.c() + (((lVar4.c() - lVar3.c()) / d11) * d10), lVar4.d() + (d10 * ((lVar4.d() - lVar3.d()) / d11)));
        float d12 = ((float) d(lVar, lVar3)) / ((float) i11);
        float d13 = (float) d(lVar2, lVar4);
        l lVar6 = new l(lVar4.c() + (((lVar4.c() - lVar2.c()) / d13) * d12), lVar4.d() + (d12 * ((lVar4.d() - lVar2.d()) / d13)));
        if (f(lVar5)) {
            return (f(lVar6) && Math.abs(i10 - h(lVar3, lVar5).c()) + Math.abs(i11 - h(lVar2, lVar5).c()) > Math.abs(i10 - h(lVar3, lVar6).c()) + Math.abs(i11 - h(lVar2, lVar6).c())) ? lVar6 : lVar5;
        }
        if (f(lVar6)) {
            return lVar6;
        }
        return null;
    }

    private static int d(l lVar, l lVar2) {
        return q3.a.c(l.b(lVar, lVar2));
    }

    private static void e(Map<l, Integer> map, l lVar) {
        Integer num = map.get(lVar);
        int i10 = 1;
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        map.put(lVar, Integer.valueOf(i10));
    }

    private boolean f(l lVar) {
        return lVar.c() >= 0.0f && lVar.c() < ((float) this.f27085a.n()) && lVar.d() > 0.0f && lVar.d() < ((float) this.f27085a.i());
    }

    private static com.google.zxing.common.b g(com.google.zxing.common.b bVar, l lVar, l lVar2, l lVar3, l lVar4, int i10, int i11) throws NotFoundException {
        float f10 = ((float) i10) - 0.5f;
        float f11 = ((float) i11) - 0.5f;
        return h.b().c(bVar, i10, i11, 0.5f, 0.5f, f10, 0.5f, f10, f11, 0.5f, f11, lVar.c(), lVar.d(), lVar4.c(), lVar4.d(), lVar3.c(), lVar3.d(), lVar2.c(), lVar2.d());
    }

    private b h(l lVar, l lVar2) {
        int c10 = (int) lVar.c();
        int d10 = (int) lVar.d();
        int c11 = (int) lVar2.c();
        int d11 = (int) lVar2.d();
        int i10 = 0;
        int i11 = 1;
        boolean z10 = Math.abs(d11 - d10) > Math.abs(c11 - c10);
        if (z10) {
            int i12 = d10;
            d10 = c10;
            c10 = i12;
            int i13 = d11;
            d11 = c11;
            c11 = i13;
        }
        int abs = Math.abs(c11 - c10);
        int abs2 = Math.abs(d11 - d10);
        int i14 = (-abs) / 2;
        int i15 = d10 < d11 ? 1 : -1;
        if (c10 >= c11) {
            i11 = -1;
        }
        boolean f10 = this.f27085a.f(z10 ? d10 : c10, z10 ? c10 : d10);
        while (c10 != c11) {
            boolean f11 = this.f27085a.f(z10 ? d10 : c10, z10 ? c10 : d10);
            if (f11 != f10) {
                i10++;
                f10 = f11;
            }
            i14 += abs2;
            if (i14 > 0) {
                if (d10 == d11) {
                    break;
                }
                d10 += i15;
                i14 -= abs;
            }
            c10 += i11;
        }
        return new b(lVar, lVar2, i10);
    }

    public f c() throws NotFoundException {
        l lVar;
        com.google.zxing.common.b bVar;
        l[] c10 = this.f27086b.c();
        l lVar2 = c10[0];
        l lVar3 = c10[1];
        l lVar4 = c10[2];
        l lVar5 = c10[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(h(lVar2, lVar3));
        arrayList.add(h(lVar2, lVar4));
        arrayList.add(h(lVar3, lVar5));
        arrayList.add(h(lVar4, lVar5));
        l lVar6 = null;
        Collections.sort(arrayList, new ResultPointsAndTransitionsComparator());
        b bVar2 = (b) arrayList.get(0);
        b bVar3 = (b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        e(hashMap, bVar2.a());
        e(hashMap, bVar2.b());
        e(hashMap, bVar3.a());
        e(hashMap, bVar3.b());
        l lVar7 = null;
        l lVar8 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            l lVar9 = (l) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                lVar7 = lVar9;
            } else if (lVar6 == null) {
                lVar6 = lVar9;
            } else {
                lVar8 = lVar9;
            }
        }
        if (lVar6 == null || lVar7 == null || lVar8 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        l[] lVarArr = {lVar6, lVar7, lVar8};
        l.e(lVarArr);
        l lVar10 = lVarArr[0];
        l lVar11 = lVarArr[1];
        l lVar12 = lVarArr[2];
        l lVar13 = !hashMap.containsKey(lVar2) ? lVar2 : !hashMap.containsKey(lVar3) ? lVar3 : !hashMap.containsKey(lVar4) ? lVar4 : lVar5;
        int c11 = h(lVar12, lVar13).c();
        int c12 = h(lVar10, lVar13).c();
        if ((c11 & 1) == 1) {
            c11++;
        }
        int i10 = c11 + 2;
        if ((c12 & 1) == 1) {
            c12++;
        }
        int i11 = c12 + 2;
        if (i10 * 4 >= i11 * 7 || i11 * 4 >= i10 * 7) {
            lVar = lVar12;
            l b10 = b(lVar11, lVar10, lVar12, lVar13, i10, i11);
            if (b10 != null) {
                lVar13 = b10;
            }
            int c13 = h(lVar, lVar13).c();
            int c14 = h(lVar10, lVar13).c();
            if ((c13 & 1) == 1) {
                c13++;
            }
            int i12 = c13;
            if ((c14 & 1) == 1) {
                c14++;
            }
            bVar = g(this.f27085a, lVar, lVar11, lVar10, lVar13, i12, c14);
        } else {
            l a10 = a(lVar11, lVar10, lVar12, lVar13, Math.min(i11, i10));
            if (a10 != null) {
                lVar13 = a10;
            }
            int max = Math.max(h(lVar12, lVar13).c(), h(lVar10, lVar13).c()) + 1;
            if ((max & 1) == 1) {
                max++;
            }
            int i13 = max;
            bVar = g(this.f27085a, lVar12, lVar11, lVar10, lVar13, i13, i13);
            lVar = lVar12;
        }
        return new f(bVar, new l[]{lVar, lVar11, lVar10, lVar13});
    }
}
