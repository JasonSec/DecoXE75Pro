package com.tplink.apps.feature.smart.iot.client.widget;

import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.b;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class ColorTemperatureView$onMeasure$widthSize$1 extends FunctionReferenceImpl implements p<Integer, Integer, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final ColorTemperatureView$onMeasure$widthSize$1 f40078a = new ColorTemperatureView$onMeasure$widthSize$1();

    ColorTemperatureView$onMeasure$widthSize$1() {
        super(2, b.class, "min", "min(II)I", 1);
    }

    @NotNull
    public final Integer i(int i10, int i11) {
        return Integer.valueOf(Math.min(i10, i11));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return i(((Number) obj).intValue(), ((Number) obj2).intValue());
    }
}
