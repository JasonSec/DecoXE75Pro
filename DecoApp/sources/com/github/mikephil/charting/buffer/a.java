package com.github.mikephil.charting.buffer;

public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    protected int f20382a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final float[] f20383b;

    /* renamed from: c  reason: collision with root package name */
    protected float f20384c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    protected float f20385d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    protected int f20386e = 0;

    /* renamed from: f  reason: collision with root package name */
    protected int f20387f = 0;

    public a(int i10) {
        this.f20383b = new float[i10];
    }

    public abstract void a(T t10);

    public void b(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f20386e = i10;
    }

    public void c(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f20387f = i10;
    }

    public void d() {
        this.f20382a = 0;
    }

    public void e(float f10, float f11) {
        this.f20384c = f10;
        this.f20385d = f11;
    }

    public int f() {
        return this.f20383b.length;
    }
}
