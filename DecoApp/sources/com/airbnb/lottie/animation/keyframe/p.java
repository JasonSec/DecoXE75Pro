package com.airbnb.lottie.animation.keyframe;

import androidx.annotation.Nullable;
import com.airbnb.lottie.value.a;
import com.airbnb.lottie.value.b;
import com.airbnb.lottie.value.j;
import java.util.Collections;

public class p<K, A> extends a<K, A> {

    /* renamed from: i  reason: collision with root package name */
    private final b<A> f16779i;

    /* renamed from: j  reason: collision with root package name */
    private final A f16780j;

    public p(j<A> jVar) {
        this(jVar, (Object) null);
    }

    public p(j<A> jVar, @Nullable A a10) {
        super(Collections.emptyList());
        this.f16779i = new b<>();
        m(jVar);
        this.f16780j = a10;
    }

    /* access modifiers changed from: package-private */
    public float c() {
        return 1.0f;
    }

    public A h() {
        j<A> jVar = this.f16738e;
        A a10 = this.f16780j;
        return jVar.b(0.0f, 0.0f, a10, a10, f(), f(), f());
    }

    /* access modifiers changed from: package-private */
    public A i(a<K> aVar, float f10) {
        return h();
    }

    public void j() {
        if (this.f16738e != null) {
            super.j();
        }
    }

    public void l(float f10) {
        this.f16737d = f10;
    }
}
