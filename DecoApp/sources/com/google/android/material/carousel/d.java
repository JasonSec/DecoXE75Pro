package com.google.android.material.carousel;

import com.google.android.material.animation.b;
import com.google.android.material.carousel.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class d {

    /* renamed from: h  reason: collision with root package name */
    private static final int f23132h = -1;

    /* renamed from: a  reason: collision with root package name */
    private final c f23133a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f23134b;

    /* renamed from: c  reason: collision with root package name */
    private final List<c> f23135c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f23136d;

    /* renamed from: e  reason: collision with root package name */
    private final float[] f23137e;

    /* renamed from: f  reason: collision with root package name */
    private final float f23138f;

    /* renamed from: g  reason: collision with root package name */
    private final float f23139g;

    private d(c cVar, List<c> list, List<c> list2) {
        this.f23133a = cVar;
        this.f23134b = Collections.unmodifiableList(list);
        this.f23135c = Collections.unmodifiableList(list2);
        float f10 = list.get(list.size() - 1).c().f23128a - cVar.c().f23128a;
        this.f23138f = f10;
        float f11 = cVar.h().f23128a - list2.get(list2.size() - 1).h().f23128a;
        this.f23139g = f11;
        this.f23136d = j(f10, list, true);
        this.f23137e = j(f11, list2, false);
    }

    private static int a(c cVar) {
        for (int i10 = 0; i10 < cVar.e().size(); i10++) {
            if (cVar.e().get(i10).f23129b >= 0.0f) {
                return i10;
            }
        }
        return -1;
    }

    private static int b(c cVar, float f10) {
        for (int g10 = cVar.g(); g10 < cVar.e().size(); g10++) {
            if (f10 == cVar.e().get(g10).f23130c) {
                return g10;
            }
        }
        return cVar.e().size() - 1;
    }

    private static int c(a aVar, c cVar) {
        for (int size = cVar.e().size() - 1; size >= 0; size--) {
            if (cVar.e().get(size).f23129b <= ((float) aVar.a())) {
                return size;
            }
        }
        return -1;
    }

    private static int d(c cVar, float f10) {
        for (int b10 = cVar.b() - 1; b10 >= 0; b10--) {
            if (f10 == cVar.e().get(b10).f23130c) {
                return b10;
            }
        }
        return 0;
    }

    static d e(a aVar, c cVar) {
        return new d(cVar, k(cVar), l(aVar, cVar));
    }

    private static float[] j(float f10, List<c> list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            c cVar = list.get(i11);
            c cVar2 = list.get(i10);
            fArr[i10] = i10 == size + -1 ? 1.0f : fArr[i11] + ((z10 ? cVar2.c().f23128a - cVar.c().f23128a : cVar.h().f23128a - cVar2.h().f23128a) / f10);
            i10++;
        }
        return fArr;
    }

    private static List<c> k(c cVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar);
        int a10 = a(cVar);
        if (!m(cVar) && a10 != -1) {
            int b10 = (cVar.b() - 1) - a10;
            float f10 = cVar.c().f23129b - (cVar.c().f23131d / 2.0f);
            for (int i10 = 0; i10 <= b10; i10++) {
                c cVar2 = (c) arrayList.get(arrayList.size() - 1);
                int size = cVar.e().size() - 1;
                int i11 = (a10 + i10) - 1;
                if (i11 >= 0) {
                    size = b(cVar2, cVar.e().get(i11).f23130c) - 1;
                }
                arrayList.add(p(cVar2, a10, size, f10, (cVar.b() - i10) - 1, (cVar.g() - i10) - 1));
            }
        }
        return arrayList;
    }

    private static List<c> l(a aVar, c cVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar);
        int c10 = c(aVar, cVar);
        if (!n(aVar, cVar) && c10 != -1) {
            int g10 = c10 - cVar.g();
            float f10 = cVar.c().f23129b - (cVar.c().f23131d / 2.0f);
            for (int i10 = 0; i10 < g10; i10++) {
                c cVar2 = (c) arrayList.get(arrayList.size() - 1);
                int i11 = (c10 - i10) + 1;
                arrayList.add(p(cVar2, c10, i11 < cVar.e().size() ? d(cVar2, cVar.e().get(i11).f23130c) + 1 : 0, f10, cVar.b() + i10 + 1, cVar.g() + i10 + 1));
            }
        }
        return arrayList;
    }

    private static boolean m(c cVar) {
        return cVar.a().f23129b - (cVar.a().f23131d / 2.0f) <= 0.0f || cVar.a() == cVar.c();
    }

    private static boolean n(a aVar, c cVar) {
        return cVar.f().f23129b + (cVar.f().f23131d / 2.0f) >= ((float) aVar.a()) || cVar.f() == cVar.h();
    }

    private static c o(List<c> list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return c.i(list.get(i10 - 1), list.get(i10), b.b(0.0f, 1.0f, f11, f12, f10));
            }
            i10++;
            f11 = f12;
        }
        return list.get(0);
    }

    private static c p(c cVar, int i10, int i11, float f10, int i12, int i13) {
        ArrayList arrayList = new ArrayList(cVar.e());
        arrayList.add(i11, (c.C0257c) arrayList.remove(i10));
        c.b bVar = new c.b(cVar.d());
        int i14 = 0;
        while (i14 < arrayList.size()) {
            c.C0257c cVar2 = (c.C0257c) arrayList.get(i14);
            float f11 = cVar2.f23131d;
            bVar.b((f11 / 2.0f) + f10, cVar2.f23130c, f11, i14 >= i12 && i14 <= i13);
            f10 += cVar2.f23131d;
            i14++;
        }
        return bVar.e();
    }

    /* access modifiers changed from: package-private */
    public c f() {
        return this.f23133a;
    }

    /* access modifiers changed from: package-private */
    public c g() {
        List<c> list = this.f23134b;
        return list.get(list.size() - 1);
    }

    /* access modifiers changed from: package-private */
    public c h() {
        List<c> list = this.f23135c;
        return list.get(list.size() - 1);
    }

    public c i(float f10, float f11, float f12) {
        float f13 = this.f23138f + f11;
        float f14 = f12 - this.f23139g;
        if (f10 < f13) {
            return o(this.f23134b, b.b(1.0f, 0.0f, f11, f13, f10), this.f23136d);
        } else if (f10 <= f14) {
            return this.f23133a;
        } else {
            return o(this.f23135c, b.b(0.0f, 1.0f, f14, f12, f10), this.f23137e);
        }
    }
}
