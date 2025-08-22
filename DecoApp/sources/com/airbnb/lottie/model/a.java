package com.airbnb.lottie.model;

import android.graphics.PointF;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final PointF f16885a;

    /* renamed from: b  reason: collision with root package name */
    private final PointF f16886b;

    /* renamed from: c  reason: collision with root package name */
    private final PointF f16887c;

    public a() {
        this.f16885a = new PointF();
        this.f16886b = new PointF();
        this.f16887c = new PointF();
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f16885a = pointF;
        this.f16886b = pointF2;
        this.f16887c = pointF3;
    }

    public PointF a() {
        return this.f16885a;
    }

    public PointF b() {
        return this.f16886b;
    }

    public PointF c() {
        return this.f16887c;
    }

    public void d(float f10, float f11) {
        this.f16885a.set(f10, f11);
    }

    public void e(float f10, float f11) {
        this.f16886b.set(f10, f11);
    }

    public void f(float f10, float f11) {
        this.f16887c.set(f10, f11);
    }
}
