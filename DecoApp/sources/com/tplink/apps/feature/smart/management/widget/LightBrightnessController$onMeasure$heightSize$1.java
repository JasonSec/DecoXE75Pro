package com.tplink.apps.feature.smart.management.widget;

import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.b;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class LightBrightnessController$onMeasure$heightSize$1 extends FunctionReferenceImpl implements p<Integer, Integer, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final LightBrightnessController$onMeasure$heightSize$1 f40798a = new LightBrightnessController$onMeasure$heightSize$1();

    LightBrightnessController$onMeasure$heightSize$1() {
        super(2, b.class, "max", "max(II)I", 1);
    }

    @NotNull
    public final Integer i(int i10, int i11) {
        return Integer.valueOf(Math.max(i10, i11));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return i(((Number) obj).intValue(), ((Number) obj2).intValue());
    }
}
