package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.a;
import com.airbnb.lottie.value.j;
import java.util.List;

public class c extends f<Float> {
    public c(List<a<Float>> list) {
        super(list);
    }

    public float o() {
        return p(b(), d());
    }

    /* access modifiers changed from: package-private */
    public float p(a<Float> aVar, float f10) {
        if (aVar.f17229b == null || aVar.f17230c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        j<A> jVar = this.f16738e;
        if (jVar != null) {
            Float f11 = (Float) jVar.b(aVar.f17232e, aVar.f17233f.floatValue(), aVar.f17229b, aVar.f17230c, f10, e(), f());
            if (f11 != null) {
                return f11.floatValue();
            }
        }
        return i.j(aVar.f(), aVar.c(), f10);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: q */
    public Float i(a<Float> aVar, float f10) {
        return Float.valueOf(p(aVar, f10));
    }
}
