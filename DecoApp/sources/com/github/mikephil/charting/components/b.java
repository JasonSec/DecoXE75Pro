package com.github.mikephil.charting.components;

import android.graphics.Typeface;
import com.github.mikephil.charting.utils.k;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f20531a = true;

    /* renamed from: b  reason: collision with root package name */
    protected float f20532b = 5.0f;

    /* renamed from: c  reason: collision with root package name */
    protected float f20533c = 5.0f;

    /* renamed from: d  reason: collision with root package name */
    protected Typeface f20534d = null;

    /* renamed from: e  reason: collision with root package name */
    protected float f20535e = k.e(10.0f);

    /* renamed from: f  reason: collision with root package name */
    protected int f20536f = -16777216;

    public int a() {
        return this.f20536f;
    }

    public float b() {
        return this.f20535e;
    }

    public Typeface c() {
        return this.f20534d;
    }

    public float d() {
        return this.f20532b;
    }

    public float e() {
        return this.f20533c;
    }

    public boolean f() {
        return this.f20531a;
    }

    public void g(boolean z10) {
        this.f20531a = z10;
    }

    public void h(int i10) {
        this.f20536f = i10;
    }

    public void i(float f10) {
        if (f10 > 24.0f) {
            f10 = 24.0f;
        }
        if (f10 < 6.0f) {
            f10 = 6.0f;
        }
        this.f20535e = k.e(f10);
    }

    public void j(Typeface typeface) {
        this.f20534d = typeface;
    }

    public void k(float f10) {
        this.f20532b = k.e(f10);
    }

    public void l(float f10) {
        this.f20533c = k.e(f10);
    }
}
