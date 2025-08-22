package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.a;
import com.airbnb.lottie.value.j;
import java.util.List;

public class e extends f<Integer> {
    public e(List<a<Integer>> list) {
        super(list);
    }

    public int o() {
        return p(b(), d());
    }

    /* access modifiers changed from: package-private */
    public int p(a<Integer> aVar, float f10) {
        if (aVar.f17229b == null || aVar.f17230c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        j<A> jVar = this.f16738e;
        if (jVar != null) {
            Integer num = (Integer) jVar.b(aVar.f17232e, aVar.f17233f.floatValue(), aVar.f17229b, aVar.f17230c, f10, e(), f());
            if (num != null) {
                return num.intValue();
            }
        }
        return i.k(aVar.g(), aVar.d(), f10);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: q */
    public Integer i(a<Integer> aVar, float f10) {
        return Integer.valueOf(p(aVar, f10));
    }
}
