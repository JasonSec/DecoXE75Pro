package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.f;
import java.util.ArrayList;
import java.util.List;
import l2.a;

public class e extends a {
    public e(a aVar) {
        super(aVar);
    }

    public d a(float f10, float f11) {
        com.github.mikephil.charting.data.a barData = ((a) this.f20639a).getBarData();
        f j10 = j(f11, f10);
        d f12 = f((float) j10.f20844d, f11, f10);
        if (f12 == null) {
            return null;
        }
        m2.a aVar = (m2.a) barData.k(f12.d());
        if (aVar.b1()) {
            return l(f12, aVar, (float) j10.f20844d, (float) j10.f20843c);
        }
        f.c(j10);
        return f12;
    }

    /* access modifiers changed from: protected */
    public List<d> b(m2.e eVar, int i10, float f10, DataSet.Rounding rounding) {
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
            f f11 = ((a) this.f20639a).a(eVar.U()).f(entry.d(), entry.o());
            arrayList.add(new d(entry.o(), entry.d(), (float) f11.f20843c, (float) f11.f20844d, i10, eVar.U()));
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public float e(float f10, float f11, float f12, float f13) {
        return Math.abs(f11 - f13);
    }
}
