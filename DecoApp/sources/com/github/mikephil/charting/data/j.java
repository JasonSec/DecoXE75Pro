package com.github.mikephil.charting.data;

import android.graphics.Paint;
import com.github.mikephil.charting.utils.a;
import com.github.mikephil.charting.utils.k;
import java.util.ArrayList;
import java.util.List;
import m2.d;

public class j extends o<CandleEntry> implements d {
    private float C = 3.0f;
    private boolean D = true;
    private float E = 0.1f;
    private boolean F = false;
    protected Paint.Style G = Paint.Style.STROKE;
    protected Paint.Style H = Paint.Style.FILL;
    protected int I = a.f20831b;
    protected int J = a.f20831b;
    protected int K = a.f20831b;
    protected int L = a.f20831b;

    public j(List<CandleEntry> list, String str) {
        super(list, str);
    }

    public boolean G() {
        return this.F;
    }

    public Paint.Style H0() {
        return this.G;
    }

    public DataSet<CandleEntry> L1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f20562s.size(); i10++) {
            arrayList.add(((CandleEntry) this.f20562s.get(i10)).m());
        }
        j jVar = new j(arrayList, o());
        c2(jVar);
        return jVar;
    }

    public int T() {
        return this.J;
    }

    public boolean X() {
        return this.D;
    }

    public int Y0() {
        return this.L;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a2 */
    public void I1(CandleEntry candleEntry) {
        if (candleEntry.w() < this.f20564u) {
            this.f20564u = candleEntry.w();
        }
        if (candleEntry.v() > this.f20563t) {
            this.f20563t = candleEntry.v();
        }
        J1(candleEntry);
    }

    public int b0() {
        return this.I;
    }

    /* access modifiers changed from: protected */
    /* renamed from: b2 */
    public void K1(CandleEntry candleEntry) {
        if (candleEntry.v() < this.f20564u) {
            this.f20564u = candleEntry.v();
        }
        if (candleEntry.v() > this.f20563t) {
            this.f20563t = candleEntry.v();
        }
        if (candleEntry.w() < this.f20564u) {
            this.f20564u = candleEntry.w();
        }
        if (candleEntry.w() > this.f20563t) {
            this.f20563t = candleEntry.w();
        }
    }

    /* access modifiers changed from: protected */
    public void c2(j jVar) {
        super.S1(jVar);
        jVar.C = this.C;
        jVar.D = this.D;
        jVar.E = this.E;
        jVar.F = this.F;
        jVar.f20575x = this.f20575x;
        jVar.G = this.G;
        jVar.H = this.H;
        jVar.I = this.I;
        jVar.J = this.J;
        jVar.K = this.K;
        jVar.L = this.L;
    }

    public void d2(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 0.45f) {
            f10 = 0.45f;
        }
        this.E = f10;
    }

    public void e2(int i10) {
        this.K = i10;
    }

    public void f2(Paint.Style style) {
        this.H = style;
    }

    public void g2(int i10) {
        this.J = i10;
    }

    public void h2(Paint.Style style) {
        this.G = style;
    }

    public void i2(int i10) {
        this.I = i10;
    }

    public void j2(int i10) {
        this.L = i10;
    }

    public void k2(boolean z10) {
        this.F = z10;
    }

    public float l0() {
        return this.C;
    }

    public void l2(float f10) {
        this.C = k.e(f10);
    }

    public void m2(boolean z10) {
        this.D = z10;
    }

    public int o1() {
        return this.K;
    }

    public Paint.Style x0() {
        return this.H;
    }

    public float z0() {
        return this.E;
    }
}
