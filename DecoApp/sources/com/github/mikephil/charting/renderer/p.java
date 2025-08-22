package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.github.mikephil.charting.animation.a;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.s;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.renderer.c;
import com.github.mikephil.charting.renderer.scatter.e;
import com.github.mikephil.charting.utils.f;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;
import java.util.List;
import l2.h;
import m2.k;

public class p extends l {

    /* renamed from: i  reason: collision with root package name */
    protected h f20801i;

    /* renamed from: j  reason: collision with root package name */
    float[] f20802j = new float[2];

    public p(h hVar, a aVar, l lVar) {
        super(aVar, lVar);
        this.f20801i = hVar;
    }

    public void b(Canvas canvas) {
        for (k kVar : this.f20801i.getScatterData().q()) {
            if (kVar.isVisible()) {
                o(canvas, kVar);
            }
        }
    }

    public void c(Canvas canvas) {
    }

    public void d(Canvas canvas, d[] dVarArr) {
        s scatterData = this.f20801i.getScatterData();
        for (d dVar : dVarArr) {
            k kVar = (k) scatterData.k(dVar.d());
            if (kVar != null && kVar.i1()) {
                Entry n02 = kVar.n0(dVar.h(), dVar.j());
                if (l(n02, kVar)) {
                    f f10 = this.f20801i.a(kVar.U()).f(n02.o(), n02.d() * this.f20746b.i());
                    dVar.n((float) f10.f20843c, (float) f10.f20844d);
                    n(canvas, (float) f10.f20843c, (float) f10.f20844d, kVar);
                }
            }
        }
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f20750f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f20750f);
    }

    public void f(Canvas canvas) {
        k kVar;
        Entry entry;
        if (k(this.f20801i)) {
            List q10 = this.f20801i.getScatterData().q();
            for (int i10 = 0; i10 < this.f20801i.getScatterData().m(); i10++) {
                k kVar2 = (k) q10.get(i10);
                if (m(kVar2) && kVar2.f1() >= 1) {
                    a(kVar2);
                    this.f20727g.a(this.f20801i, kVar2);
                    i a10 = this.f20801i.a(kVar2.U());
                    float h10 = this.f20746b.h();
                    float i11 = this.f20746b.i();
                    c.a aVar = this.f20727g;
                    float[] d10 = a10.d(kVar2, h10, i11, aVar.f20728a, aVar.f20729b);
                    float e10 = com.github.mikephil.charting.utils.k.e(kVar2.C());
                    com.github.mikephil.charting.formatter.l u10 = kVar2.u();
                    g d11 = g.d(kVar2.g1());
                    d11.f20847c = com.github.mikephil.charting.utils.k.e(d11.f20847c);
                    d11.f20848d = com.github.mikephil.charting.utils.k.e(d11.f20848d);
                    int i12 = 0;
                    while (i12 < d10.length && this.f20800a.J(d10[i12])) {
                        if (this.f20800a.I(d10[i12])) {
                            int i13 = i12 + 1;
                            if (this.f20800a.M(d10[i13])) {
                                int i14 = i12 / 2;
                                Entry w10 = kVar2.w(this.f20727g.f20728a + i14);
                                if (kVar2.S()) {
                                    String j10 = u10.j(w10);
                                    float f10 = d10[i12];
                                    entry = w10;
                                    float f11 = d10[i13] - e10;
                                    kVar = kVar2;
                                    e(canvas, j10, f10, f11, kVar2.E(i14 + this.f20727g.f20728a));
                                } else {
                                    entry = w10;
                                    kVar = kVar2;
                                }
                                if (entry.c() != null && kVar.p0()) {
                                    Drawable c10 = entry.c();
                                    com.github.mikephil.charting.utils.k.k(canvas, c10, (int) (d10[i12] + d11.f20847c), (int) (d10[i13] + d11.f20848d), c10.getIntrinsicWidth(), c10.getIntrinsicHeight());
                                }
                                i12 += 2;
                                kVar2 = kVar;
                            }
                        }
                        kVar = kVar2;
                        i12 += 2;
                        kVar2 = kVar;
                    }
                    g.h(d11);
                }
            }
        }
    }

    public void j() {
    }

    /* access modifiers changed from: protected */
    public void o(Canvas canvas, k kVar) {
        int i10;
        k kVar2 = kVar;
        if (kVar.f1() >= 1) {
            l lVar = this.f20800a;
            i a10 = this.f20801i.a(kVar.U());
            float i11 = this.f20746b.i();
            e X0 = kVar.X0();
            if (X0 == null) {
                Log.i("MISSING", "There's no IShapeRenderer specified for ScatterDataSet");
                return;
            }
            int min = (int) Math.min(Math.ceil((double) (((float) kVar.f1()) * this.f20746b.h())), (double) ((float) kVar.f1()));
            int i12 = 0;
            while (i12 < min) {
                Entry w10 = kVar2.w(i12);
                this.f20802j[0] = w10.o();
                this.f20802j[1] = w10.d() * i11;
                a10.o(this.f20802j);
                if (lVar.J(this.f20802j[0])) {
                    if (!lVar.I(this.f20802j[0]) || !lVar.M(this.f20802j[1])) {
                        i10 = i12;
                    } else {
                        this.f20747c.setColor(kVar2.E0(i12 / 2));
                        l lVar2 = this.f20800a;
                        float[] fArr = this.f20802j;
                        i10 = i12;
                        X0.a(canvas, kVar, lVar2, fArr[0], fArr[1], this.f20747c);
                    }
                    i12 = i10 + 1;
                } else {
                    return;
                }
            }
        }
    }
}
