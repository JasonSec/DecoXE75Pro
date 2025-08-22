package com.github.mikephil.charting.data;

import android.graphics.drawable.Drawable;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    private float f20594a;

    /* renamed from: b  reason: collision with root package name */
    private Object f20595b;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f20596c;

    public f() {
        this.f20594a = 0.0f;
        this.f20595b = null;
        this.f20596c = null;
    }

    public f(float f10) {
        this.f20595b = null;
        this.f20596c = null;
        this.f20594a = f10;
    }

    public f(float f10, Drawable drawable) {
        this(f10);
        this.f20596c = drawable;
    }

    public f(float f10, Drawable drawable, Object obj) {
        this(f10);
        this.f20596c = drawable;
        this.f20595b = obj;
    }

    public f(float f10, Object obj) {
        this(f10);
        this.f20595b = obj;
    }

    public Object b() {
        return this.f20595b;
    }

    public Drawable c() {
        return this.f20596c;
    }

    public float d() {
        return this.f20594a;
    }

    public void f(Object obj) {
        this.f20595b = obj;
    }

    public void i(Drawable drawable) {
        this.f20596c = drawable;
    }

    public void k(float f10) {
        this.f20594a = f10;
    }
}
