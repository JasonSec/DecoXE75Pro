package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.a;
import com.airbnb.lottie.value.j;
import java.util.List;

public class k extends f<com.airbnb.lottie.value.k> {

    /* renamed from: i  reason: collision with root package name */
    private final com.airbnb.lottie.value.k f16759i = new com.airbnb.lottie.value.k();

    public k(List<a<com.airbnb.lottie.value.k>> list) {
        super(list);
    }

    /* renamed from: o */
    public com.airbnb.lottie.value.k i(a<com.airbnb.lottie.value.k> aVar, float f10) {
        T t10;
        T t11 = aVar.f17229b;
        if (t11 == null || (t10 = aVar.f17230c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.airbnb.lottie.value.k kVar = (com.airbnb.lottie.value.k) t11;
        com.airbnb.lottie.value.k kVar2 = (com.airbnb.lottie.value.k) t10;
        j<A> jVar = this.f16738e;
        if (jVar != null) {
            com.airbnb.lottie.value.k kVar3 = (com.airbnb.lottie.value.k) jVar.b(aVar.f17232e, aVar.f17233f.floatValue(), kVar, kVar2, f10, e(), f());
            if (kVar3 != null) {
                return kVar3;
            }
        }
        this.f16759i.d(i.j(kVar.b(), kVar2.b(), f10), i.j(kVar.c(), kVar2.c(), f10));
        return this.f16759i;
    }
}
