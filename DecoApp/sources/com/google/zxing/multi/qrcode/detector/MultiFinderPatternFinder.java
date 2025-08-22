package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.l;
import com.google.zxing.m;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import com.google.zxing.qrcode.detector.d;
import com.google.zxing.qrcode.detector.e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

final class MultiFinderPatternFinder extends FinderPatternFinder {

    /* renamed from: i  reason: collision with root package name */
    private static final e[] f27188i = new e[0];

    /* renamed from: j  reason: collision with root package name */
    private static final float f27189j = 180.0f;

    /* renamed from: k  reason: collision with root package name */
    private static final float f27190k = 9.0f;

    /* renamed from: l  reason: collision with root package name */
    private static final float f27191l = 0.05f;

    /* renamed from: m  reason: collision with root package name */
    private static final float f27192m = 0.5f;

    private static final class ModuleSizeComparator implements Serializable, Comparator<d> {
        private ModuleSizeComparator() {
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            double i10 = (double) (dVar2.i() - dVar.i());
            if (i10 < 0.0d) {
                return -1;
            }
            return i10 > 0.0d ? 1 : 0;
        }
    }

    MultiFinderPatternFinder(b bVar) {
        super(bVar);
    }

    MultiFinderPatternFinder(b bVar, m mVar) {
        super(bVar, mVar);
    }

    private d[][] s() throws NotFoundException {
        char c10;
        char c11;
        List<d> l10 = l();
        int size = l10.size();
        int i10 = 3;
        if (size >= 3) {
            char c12 = 2;
            char c13 = 0;
            if (size == 3) {
                return new d[][]{new d[]{l10.get(0), l10.get(1), l10.get(2)}};
            }
            Collections.sort(l10, new ModuleSizeComparator());
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 < size - 2) {
                d dVar = l10.get(i11);
                if (dVar != null) {
                    int i12 = i11 + 1;
                    while (i12 < size - 1) {
                        d dVar2 = l10.get(i12);
                        if (dVar2 != null) {
                            float i13 = (dVar.i() - dVar2.i()) / Math.min(dVar.i(), dVar2.i());
                            float f10 = 0.5f;
                            float f11 = 0.05f;
                            if (Math.abs(dVar.i() - dVar2.i()) > 0.5f && i13 >= 0.05f) {
                                break;
                            }
                            int i14 = i12 + 1;
                            while (true) {
                                if (i14 >= size) {
                                    break;
                                }
                                d dVar3 = l10.get(i14);
                                if (dVar3 != null) {
                                    float i15 = (dVar2.i() - dVar3.i()) / Math.min(dVar2.i(), dVar3.i());
                                    if (Math.abs(dVar2.i() - dVar3.i()) > f10 && i15 >= f11) {
                                        c10 = 2;
                                        break;
                                    }
                                    d[] dVarArr = new d[i10];
                                    dVarArr[c13] = dVar;
                                    dVarArr[1] = dVar2;
                                    c11 = 2;
                                    dVarArr[2] = dVar3;
                                    l.e(dVarArr);
                                    e eVar = new e(dVarArr);
                                    float b10 = l.b(eVar.b(), eVar.a());
                                    float b11 = l.b(eVar.c(), eVar.a());
                                    float b12 = l.b(eVar.b(), eVar.c());
                                    float i16 = (b10 + b12) / (dVar.i() * 2.0f);
                                    if (i16 <= 180.0f && i16 >= 9.0f && Math.abs((b10 - b12) / Math.min(b10, b12)) < 0.1f) {
                                        float sqrt = (float) Math.sqrt((double) ((b10 * b10) + (b12 * b12)));
                                        if (Math.abs((b11 - sqrt) / Math.min(b11, sqrt)) < 0.1f) {
                                            arrayList.add(dVarArr);
                                        }
                                    }
                                } else {
                                    c11 = c12;
                                }
                                i14++;
                                c12 = c11;
                                i10 = 3;
                                c13 = 0;
                                f10 = 0.5f;
                                f11 = 0.05f;
                            }
                            i12++;
                            c12 = c10;
                            i10 = 3;
                            c13 = 0;
                        }
                        c10 = c12;
                        i12++;
                        c12 = c10;
                        i10 = 3;
                        c13 = 0;
                    }
                }
                i11++;
                c12 = c12;
                i10 = 3;
                c13 = 0;
            }
            if (!arrayList.isEmpty()) {
                return (d[][]) arrayList.toArray(new d[arrayList.size()][]);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public e[] r(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z10 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        b k10 = k();
        int i10 = k10.i();
        int n10 = k10.n();
        int i11 = (i10 * 3) / 388;
        if (i11 < 3 || z10) {
            i11 = 3;
        }
        int[] iArr = new int[5];
        for (int i12 = i11 - 1; i12 < i10; i12 += i11) {
            b(iArr);
            int i13 = 0;
            for (int i14 = 0; i14 < n10; i14++) {
                if (k10.f(i14, i12)) {
                    if ((i13 & 1) == 1) {
                        i13++;
                    }
                    iArr[i13] = iArr[i13] + 1;
                } else if ((i13 & 1) != 0) {
                    iArr[i13] = iArr[i13] + 1;
                } else if (i13 != 4) {
                    i13++;
                    iArr[i13] = iArr[i13] + 1;
                } else if (!FinderPatternFinder.h(iArr) || !m(iArr, i12, i14)) {
                    q(iArr);
                    i13 = 3;
                } else {
                    b(iArr);
                    i13 = 0;
                }
            }
            if (FinderPatternFinder.h(iArr)) {
                m(iArr, i12, n10);
            }
        }
        d[][] s10 = s();
        ArrayList arrayList = new ArrayList();
        for (d[] dVarArr : s10) {
            l.e(dVarArr);
            arrayList.add(new e(dVarArr));
        }
        return arrayList.isEmpty() ? f27188i : (e[]) arrayList.toArray(new e[arrayList.size()]);
    }
}
