package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.i;

public class c extends f<Float> {
    public c(Float f10, Float f11) {
        super(f10, f11);
    }

    public c(Float f10, Float f11, Interpolator interpolator) {
        super(f10, f11, interpolator);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: f */
    public Float e(Float f10, Float f11, float f12) {
        return Float.valueOf(i.j(f10.floatValue(), f11.floatValue(), f12));
    }
}
