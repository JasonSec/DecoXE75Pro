package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.i;

public class d extends f<Integer> {
    public d(Integer num, Integer num2) {
        super(num, num2);
    }

    public d(Integer num, Integer num2, Interpolator interpolator) {
        super(num, num2, interpolator);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: f */
    public Integer e(Integer num, Integer num2, float f10) {
        return Integer.valueOf(i.k(num.intValue(), num2.intValue(), f10));
    }
}
