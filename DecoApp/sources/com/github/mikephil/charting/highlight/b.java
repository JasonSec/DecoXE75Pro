package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.c;
import com.github.mikephil.charting.utils.f;
import java.util.ArrayList;
import java.util.List;
import l2.b;
import m2.e;

public class b<T extends l2.b> implements f {

    /* renamed from: a  reason: collision with root package name */
    protected T f20639a;

    /* renamed from: b  reason: collision with root package name */
    protected List<d> f20640b = new ArrayList();

    public b(T t10) {
        this.f20639a = t10;
    }

    public d a(float f10, float f11) {
        f j10 = j(f10, f11);
        f.c(j10);
        return f((float) j10.f20843c, f10, f11);
    }

    /* access modifiers changed from: protected */
    public List<d> b(e eVar, int i10, float f10, DataSet.Rounding rounding) {
        Entry O0;
        ArrayList arrayList = new ArrayList();
        List<Entry> N = eVar.N(f10);
        if (N.size() == 0 && (O0 = eVar.O0(f10, Float.NaN, rounding)) != null) {
            N = eVar.N(O0.o());
        }
        if (N.size() == 0) {
            return arrayList;
        }
        for (Entry entry : N) {
            f f11 = this.f20639a.a(eVar.U()).f(entry.o(), entry.d());
            arrayList.add(new d(entry.o(), entry.d(), (float) f11.f20843c, (float) f11.f20844d, i10, eVar.U()));
        }
        return arrayList;
    }

    public d c(List<d> list, float f10, float f11, YAxis.AxisDependency axisDependency, float f12) {
        d dVar = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar2 = list.get(i10);
            if (axisDependency == null || dVar2.b() == axisDependency) {
                float e10 = e(f10, f11, dVar2.i(), dVar2.k());
                if (e10 < f12) {
                    dVar = dVar2;
                    f12 = e10;
                }
            }
        }
        return dVar;
    }

    /* access modifiers changed from: protected */
    public c d() {
        return this.f20639a.getData();
    }

    /* access modifiers changed from: protected */
    public float e(float f10, float f11, float f12, float f13) {
        return (float) Math.hypot((double) (f10 - f12), (double) (f11 - f13));
    }

    /* access modifiers changed from: protected */
    public d f(float f10, float f11, float f12) {
        List<d> h10 = h(f10, f11, f12);
        if (h10.isEmpty()) {
            return null;
        }
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        float i10 = i(h10, f12, axisDependency);
        YAxis.AxisDependency axisDependency2 = YAxis.AxisDependency.RIGHT;
        return c(h10, f11, f12, i10 < i(h10, f12, axisDependency2) ? axisDependency : axisDependency2, this.f20639a.getMaxHighlightDistance());
    }

    /* access modifiers changed from: protected */
    public float g(d dVar) {
        return dVar.k();
    }

    /* access modifiers changed from: protected */
    public List<d> h(float f10, float f11, float f12) {
        this.f20640b.clear();
        c d10 = d();
        if (d10 == null) {
            return this.f20640b;
        }
        int m10 = d10.m();
        for (int i10 = 0; i10 < m10; i10++) {
            e k10 = d10.k(i10);
            if (k10.i1()) {
                this.f20640b.addAll(b(k10, i10, f10, DataSet.Rounding.CLOSEST));
            }
        }
        return this.f20640b;
    }

    /* access modifiers changed from: protected */
    public float i(List<d> list, float f10, YAxis.AxisDependency axisDependency) {
        float f11 = Float.MAX_VALUE;
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = list.get(i10);
            if (dVar.b() == axisDependency) {
                float abs = Math.abs(g(dVar) - f10);
                if (abs < f11) {
                    f11 = abs;
                }
            }
        }
        return f11;
    }

    /* access modifiers changed from: protected */
    public f j(float f10, float f11) {
        return this.f20639a.a(YAxis.AxisDependency.LEFT).j(f10, f11);
    }
}
