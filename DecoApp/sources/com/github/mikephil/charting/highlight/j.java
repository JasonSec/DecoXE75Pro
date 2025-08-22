package com.github.mikephil.charting.highlight;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public float f20654a;

    /* renamed from: b  reason: collision with root package name */
    public float f20655b;

    public j(float f10, float f11) {
        this.f20654a = f10;
        this.f20655b = f11;
    }

    public boolean a(float f10) {
        return f10 > this.f20654a && f10 <= this.f20655b;
    }

    public boolean b(float f10) {
        return f10 > this.f20655b;
    }

    public boolean c(float f10) {
        return f10 < this.f20654a;
    }
}
