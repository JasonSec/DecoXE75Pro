package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

abstract class f<T> extends j<T> {

    /* renamed from: d  reason: collision with root package name */
    private final T f17250d;

    /* renamed from: e  reason: collision with root package name */
    private final T f17251e;

    /* renamed from: f  reason: collision with root package name */
    private final Interpolator f17252f;

    f(T t10, T t11) {
        this(t10, t11, new LinearInterpolator());
    }

    f(T t10, T t11, Interpolator interpolator) {
        this.f17250d = t10;
        this.f17251e = t11;
        this.f17252f = interpolator;
    }

    public T a(b<T> bVar) {
        return e(this.f17250d, this.f17251e, this.f17252f.getInterpolation(bVar.e()));
    }

    /* access modifiers changed from: package-private */
    public abstract T e(T t10, T t11, float f10);
}
