package t3;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class b implements c {

    /* renamed from: b  reason: collision with root package name */
    private static final int f34956b = 100;

    /* renamed from: c  reason: collision with root package name */
    private static final int f34957c = 4;

    /* renamed from: a  reason: collision with root package name */
    private final j f34958a;

    public b(j jVar) {
        this.f34958a = jVar;
    }

    private void a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map, List<k> list, int i10, int i11, int i12) {
        boolean z10;
        int i13;
        int i14;
        float f10;
        float f11;
        int i15;
        int i16;
        com.google.zxing.b bVar2 = bVar;
        int i17 = i10;
        int i18 = i11;
        int i19 = i12;
        if (i19 <= 4) {
            try {
                k a10 = this.f34958a.a(bVar2, map);
                Iterator<k> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().g().equals(a10.g())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    list.add(c(a10, i17, i18));
                } else {
                    List<k> list2 = list;
                }
                l[] f12 = a10.f();
                if (f12 != null && f12.length != 0) {
                    int e10 = bVar.e();
                    int d10 = bVar.d();
                    float f13 = (float) e10;
                    float f14 = 0.0f;
                    float f15 = (float) d10;
                    float f16 = 0.0f;
                    for (l lVar : f12) {
                        if (lVar != null) {
                            float c10 = lVar.c();
                            float d11 = lVar.d();
                            if (c10 < f13) {
                                f13 = c10;
                            }
                            if (d11 < f15) {
                                f15 = d11;
                            }
                            if (c10 > f16) {
                                f16 = c10;
                            }
                            if (d11 > f14) {
                                f14 = d11;
                            }
                        }
                    }
                    if (f13 > 100.0f) {
                        f10 = f16;
                        f11 = f15;
                        i14 = d10;
                        i13 = e10;
                        a(bVar2.a(0, 0, (int) f13, d10), map, list, i10, i11, i19 + 1);
                    } else {
                        f10 = f16;
                        f11 = f15;
                        i14 = d10;
                        i13 = e10;
                    }
                    if (f11 > 100.0f) {
                        int i20 = (int) f11;
                        i15 = i13;
                        a(bVar2.a(0, 0, i15, i20), map, list, i10, i11, i19 + 1);
                    } else {
                        i15 = i13;
                    }
                    float f17 = f10;
                    if (f17 < ((float) (i15 - 100))) {
                        int i21 = (int) f17;
                        i16 = i14;
                        a(bVar2.a(i21, 0, i15 - i21, i16), map, list, i17 + i21, i11, i19 + 1);
                    } else {
                        i16 = i14;
                    }
                    if (f14 < ((float) (i16 - 100))) {
                        int i22 = (int) f14;
                        a(bVar2.a(0, i22, i15, i16 - i22), map, list, i10, i18 + i22, i19 + 1);
                    }
                }
            } catch (ReaderException unused) {
            }
        }
    }

    private static k c(k kVar, int i10, int i11) {
        l[] f10 = kVar.f();
        if (f10 == null) {
            return kVar;
        }
        l[] lVarArr = new l[f10.length];
        for (int i12 = 0; i12 < f10.length; i12++) {
            l lVar = f10[i12];
            if (lVar != null) {
                lVarArr[i12] = new l(lVar.c() + ((float) i10), lVar.d() + ((float) i11));
            }
        }
        k kVar2 = new k(kVar.g(), kVar.d(), kVar.c(), lVarArr, kVar.b(), kVar.h());
        kVar2.i(kVar.e());
        return kVar2;
    }

    public k[] b(com.google.zxing.b bVar) throws NotFoundException {
        return d(bVar, (Map<DecodeHintType, ?>) null);
    }

    public k[] d(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        a(bVar, map, arrayList, 0, 0, 0);
        if (!arrayList.isEmpty()) {
            return (k[]) arrayList.toArray(new k[arrayList.size()]);
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
