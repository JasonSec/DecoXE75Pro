package com.airbnb.lottie.value;

import androidx.annotation.NonNull;
import com.airbnb.lottie.utils.i;

public class g extends j<Float> {
    public g() {
    }

    public g(@NonNull Float f10) {
        super(f10);
    }

    public Float e(b<Float> bVar) {
        T t10 = this.f17256c;
        if (t10 != null) {
            return (Float) t10;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    /* renamed from: f */
    public Float a(b<Float> bVar) {
        return Float.valueOf(i.j(bVar.g().floatValue(), bVar.b().floatValue(), bVar.c()) + e(bVar).floatValue());
    }
}
