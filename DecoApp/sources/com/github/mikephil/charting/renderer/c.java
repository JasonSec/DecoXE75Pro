package com.github.mikephil.charting.renderer;

import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.l;
import l2.b;
import m2.e;

public abstract class c extends g {

    /* renamed from: g  reason: collision with root package name */
    protected a f20727g = new a();

    protected class a {

        /* renamed from: a  reason: collision with root package name */
        public int f20728a;

        /* renamed from: b  reason: collision with root package name */
        public int f20729b;

        /* renamed from: c  reason: collision with root package name */
        public int f20730c;

        protected a() {
        }

        public void a(b bVar, m2.b bVar2) {
            float max = Math.max(0.0f, Math.min(1.0f, c.this.f20746b.h()));
            float lowestVisibleX = bVar.getLowestVisibleX();
            float highestVisibleX = bVar.getHighestVisibleX();
            Entry O0 = bVar2.O0(lowestVisibleX, Float.NaN, DataSet.Rounding.DOWN);
            Entry O02 = bVar2.O0(highestVisibleX, Float.NaN, DataSet.Rounding.UP);
            int i10 = 0;
            this.f20728a = O0 == null ? 0 : bVar2.g(O0);
            if (O02 != null) {
                i10 = bVar2.g(O02);
            }
            this.f20729b = i10;
            this.f20730c = (int) (((float) (i10 - this.f20728a)) * max);
        }
    }

    public c(com.github.mikephil.charting.animation.a aVar, l lVar) {
        super(aVar, lVar);
    }

    /* access modifiers changed from: protected */
    public boolean l(Entry entry, m2.b bVar) {
        return entry != null && ((float) bVar.g(entry)) < ((float) bVar.f1()) * this.f20746b.h();
    }

    /* access modifiers changed from: protected */
    public boolean m(e eVar) {
        return eVar.isVisible() && (eVar.S() || eVar.p0());
    }
}
