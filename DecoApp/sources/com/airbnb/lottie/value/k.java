package com.airbnb.lottie.value;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private float f17257a;

    /* renamed from: b  reason: collision with root package name */
    private float f17258b;

    public k() {
        this(1.0f, 1.0f);
    }

    public k(float f10, float f11) {
        this.f17257a = f10;
        this.f17258b = f11;
    }

    public boolean a(float f10, float f11) {
        return this.f17257a == f10 && this.f17258b == f11;
    }

    public float b() {
        return this.f17257a;
    }

    public float c() {
        return this.f17258b;
    }

    public void d(float f10, float f11) {
        this.f17257a = f10;
        this.f17258b = f11;
    }

    public String toString() {
        return b() + "x" + c();
    }
}
