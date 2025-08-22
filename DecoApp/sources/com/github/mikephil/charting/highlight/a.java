package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.c;
import com.github.mikephil.charting.utils.f;

public class a extends b<l2.a> {
    public a(l2.a aVar) {
        super(aVar);
    }

    public d a(float f10, float f11) {
        d a10 = super.a(f10, f11);
        if (a10 == null) {
            return null;
        }
        f j10 = j(f10, f11);
        m2.a aVar = (m2.a) ((l2.a) this.f20639a).getBarData().k(a10.d());
        if (aVar.b1()) {
            return l(a10, aVar, (float) j10.f20843c, (float) j10.f20844d);
        }
        f.c(j10);
        return a10;
    }

    /* access modifiers changed from: protected */
    public c d() {
        return ((l2.a) this.f20639a).getBarData();
    }

    /* access modifiers changed from: protected */
    public float e(float f10, float f11, float f12, float f13) {
        return Math.abs(f10 - f12);
    }

    /* access modifiers changed from: protected */
    public int k(j[] jVarArr, float f10) {
        if (jVarArr == null || jVarArr.length == 0) {
            return 0;
        }
        int i10 = 0;
        for (j a10 : jVarArr) {
            if (a10.a(f10)) {
                return i10;
            }
            i10++;
        }
        int max = Math.max(jVarArr.length - 1, 0);
        if (f10 > jVarArr[max].f20655b) {
            return max;
        }
        return 0;
    }

    public d l(d dVar, m2.a aVar, float f10, float f11) {
        BarEntry barEntry = (BarEntry) aVar.n0(f10, f11);
        if (barEntry == null) {
            return null;
        }
        if (barEntry.K() == null) {
            return dVar;
        }
        j[] H = barEntry.H();
        if (H.length <= 0) {
            return null;
        }
        int k10 = k(H, f11);
        f f12 = ((l2.a) this.f20639a).a(aVar.U()).f(dVar.h(), H[k10].f20655b);
        d dVar2 = new d(barEntry.o(), barEntry.d(), (float) f12.f20843c, (float) f12.f20844d, dVar.d(), k10, dVar.b());
        f.c(f12);
        return dVar2;
    }
}
