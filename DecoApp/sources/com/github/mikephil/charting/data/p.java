package com.github.mikephil.charting.data;

import com.github.mikephil.charting.highlight.d;
import m2.i;

public class p extends k<i> {
    public p() {
    }

    public p(i iVar) {
        super((T[]) new i[]{iVar});
    }

    public i Q() {
        return (i) this.f20614i.get(0);
    }

    /* renamed from: R */
    public i k(int i10) {
        if (i10 == 0) {
            return Q();
        }
        return null;
    }

    /* renamed from: S */
    public i l(String str, boolean z10) {
        if (z10) {
            if (!str.equalsIgnoreCase(((i) this.f20614i.get(0)).o())) {
                return null;
            }
        } else if (!str.equals(((i) this.f20614i.get(0)).o())) {
            return null;
        }
        return (i) this.f20614i.get(0);
    }

    public float T() {
        float f10 = 0.0f;
        for (int i10 = 0; i10 < Q().f1(); i10++) {
            f10 += ((PieEntry) Q().w(i10)).d();
        }
        return f10;
    }

    public void U(i iVar) {
        this.f20614i.clear();
        this.f20614i.add(iVar);
        E();
    }

    public Entry s(d dVar) {
        return Q().w((int) dVar.h());
    }
}
