package com.github.mikephil.charting.data;

import com.github.mikephil.charting.utils.a;
import java.util.ArrayList;
import java.util.List;
import m2.j;

public class r extends n<RadarEntry> implements j {
    protected boolean H = false;
    protected int I = -1;
    protected int J = a.f20830a;
    protected int K = 76;
    protected float L = 3.0f;
    protected float M = 4.0f;
    protected float N = 2.0f;

    public r(List<RadarEntry> list, String str) {
        super(list, str);
    }

    public DataSet<RadarEntry> L1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f20562s.size(); i10++) {
            arrayList.add(((RadarEntry) this.f20562s.get(i10)).m());
        }
        r rVar = new r(arrayList, o());
        f2(rVar);
        return rVar;
    }

    public void S0(boolean z10) {
        this.H = z10;
    }

    public float a0() {
        return this.N;
    }

    public int c() {
        return this.I;
    }

    /* access modifiers changed from: protected */
    public void f2(r rVar) {
        super.a2(rVar);
        rVar.H = this.H;
        rVar.I = this.I;
        rVar.L = this.L;
        rVar.K = this.K;
        rVar.J = this.J;
        rVar.N = this.N;
    }

    public float g0() {
        return this.L;
    }

    public void g2(int i10) {
        this.I = i10;
    }

    public int h() {
        return this.J;
    }

    public int h0() {
        return this.K;
    }

    public void h2(float f10) {
        this.L = f10;
    }

    public void i2(float f10) {
        this.M = f10;
    }

    public void j2(int i10) {
        this.K = i10;
    }

    public void k2(int i10) {
        this.J = i10;
    }

    public void l2(float f10) {
        this.N = f10;
    }

    public boolean o0() {
        return this.H;
    }

    public float q() {
        return this.M;
    }
}
