package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.k;
import java.util.List;
import l2.a;
import l2.f;
import m2.e;

public class c extends b<f> implements f {

    /* renamed from: c  reason: collision with root package name */
    protected a f20641c;

    public c(f fVar, a aVar) {
        super(fVar);
        this.f20641c = aVar.getBarData() == null ? null : new a(aVar);
    }

    /* access modifiers changed from: protected */
    public List<d> h(float f10, float f11, float f12) {
        this.f20640b.clear();
        List<com.github.mikephil.charting.data.c> Q = ((f) this.f20639a).getCombinedData().Q();
        for (int i10 = 0; i10 < Q.size(); i10++) {
            k kVar = Q.get(i10);
            a aVar = this.f20641c;
            if (aVar == null || !(kVar instanceof com.github.mikephil.charting.data.a)) {
                int m10 = kVar.m();
                for (int i11 = 0; i11 < m10; i11++) {
                    e k10 = Q.get(i10).k(i11);
                    if (k10.i1()) {
                        for (d next : b(k10, i11, f10, DataSet.Rounding.CLOSEST)) {
                            next.m(i10);
                            this.f20640b.add(next);
                        }
                    }
                }
            } else {
                d a10 = aVar.a(f11, f12);
                if (a10 != null) {
                    a10.m(i10);
                    this.f20640b.add(a10);
                }
            }
        }
        return this.f20640b;
    }
}
