package com.github.mikephil.charting.data;

import android.graphics.DashPathEffect;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.k;
import java.util.List;
import m2.h;

public abstract class o<T extends Entry> extends d<T> implements h<T> {
    protected float A;
    protected DashPathEffect B;

    /* renamed from: y  reason: collision with root package name */
    protected boolean f20620y;

    /* renamed from: z  reason: collision with root package name */
    protected boolean f20621z;

    public o(List<T> list, String str) {
        super(list, str);
        this.f20620y = true;
        this.f20621z = true;
        this.A = 0.5f;
        this.B = null;
        this.A = k.e(0.5f);
    }

    public DashPathEffect P0() {
        return this.B;
    }

    /* access modifiers changed from: protected */
    public void S1(o oVar) {
        super.Q1(oVar);
        oVar.f20621z = this.f20621z;
        oVar.f20620y = this.f20620y;
        oVar.A = this.A;
        oVar.B = this.B;
    }

    public void T1() {
        this.B = null;
    }

    public void U1(float f10, float f11, float f12) {
        this.B = new DashPathEffect(new float[]{f10, f11}, f12);
    }

    public boolean V1() {
        return this.B != null;
    }

    public void W1(boolean z10) {
        Y1(z10);
        X1(z10);
    }

    public void X1(boolean z10) {
        this.f20621z = z10;
    }

    public boolean Y() {
        return this.f20620y;
    }

    public void Y1(boolean z10) {
        this.f20620y = z10;
    }

    public void Z1(float f10) {
        this.A = k.e(f10);
    }

    public boolean m1() {
        return this.f20621z;
    }

    public float t0() {
        return this.A;
    }
}
