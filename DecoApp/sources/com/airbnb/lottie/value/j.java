package com.airbnb.lottie.value;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.animation.keyframe.a;

public class j<T> {

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f17254a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a<?, ?> f17255b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    protected T f17256c;

    public j() {
        this.f17254a = new b<>();
        this.f17256c = null;
    }

    public j(@Nullable T t10) {
        this.f17254a = new b<>();
        this.f17256c = t10;
    }

    @Nullable
    public T a(b<T> bVar) {
        return this.f17256c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final T b(float f10, float f11, T t10, T t11, float f12, float f13, float f14) {
        return a(this.f17254a.h(f10, f11, t10, t11, f12, f13, f14));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void c(@Nullable a<?, ?> aVar) {
        this.f17255b = aVar;
    }

    public final void d(@Nullable T t10) {
        this.f17256c = t10;
        a<?, ?> aVar = this.f17255b;
        if (aVar != null) {
            aVar.j();
        }
    }
}
