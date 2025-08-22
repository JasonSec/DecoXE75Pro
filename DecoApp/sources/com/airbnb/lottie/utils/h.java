package com.airbnb.lottie.utils;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private float f17216a;

    /* renamed from: b  reason: collision with root package name */
    private int f17217b;

    public void a(float f10) {
        float f11 = this.f17216a + f10;
        this.f17216a = f11;
        int i10 = this.f17217b + 1;
        this.f17217b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f17216a = f11 / 2.0f;
            this.f17217b = i10 / 2;
        }
    }

    public float b() {
        int i10 = this.f17217b;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f17216a / ((float) i10);
    }
}
