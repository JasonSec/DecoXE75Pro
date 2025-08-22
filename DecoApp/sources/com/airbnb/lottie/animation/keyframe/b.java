package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.d;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.a;
import com.airbnb.lottie.value.j;
import java.util.List;

public class b extends f<Integer> {
    public b(List<a<Integer>> list) {
        super(list);
    }

    public int o() {
        return p(b(), d());
    }

    public int p(a<Integer> aVar, float f10) {
        T t10 = aVar.f17229b;
        if (t10 == null || aVar.f17230c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int intValue = ((Integer) t10).intValue();
        int intValue2 = ((Integer) aVar.f17230c).intValue();
        j<A> jVar = this.f16738e;
        if (jVar != null) {
            Integer num = (Integer) jVar.b(aVar.f17232e, aVar.f17233f.floatValue(), Integer.valueOf(intValue), Integer.valueOf(intValue2), f10, e(), f());
            if (num != null) {
                return num.intValue();
            }
        }
        return d.c(i.b(f10, 0.0f, 1.0f), intValue, intValue2);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: q */
    public Integer i(a<Integer> aVar, float f10) {
        return Integer.valueOf(p(aVar, f10));
    }
}
