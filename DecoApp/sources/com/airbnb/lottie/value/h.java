package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.i;

public class h extends j<Integer> {
    public Integer e(b<Integer> bVar) {
        T t10 = this.f17256c;
        if (t10 != null) {
            return (Integer) t10;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    /* renamed from: f */
    public Integer a(b<Integer> bVar) {
        return Integer.valueOf(i.k(bVar.g().intValue(), bVar.b().intValue(), bVar.c()) + e(bVar).intValue());
    }
}
