package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.i;

public class e extends f<PointF> {

    /* renamed from: g  reason: collision with root package name */
    private final PointF f17249g = new PointF();

    public e(PointF pointF, PointF pointF2) {
        super(pointF, pointF2);
    }

    public e(PointF pointF, PointF pointF2, Interpolator interpolator) {
        super(pointF, pointF2, interpolator);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: f */
    public PointF e(PointF pointF, PointF pointF2, float f10) {
        this.f17249g.set(i.j(pointF.x, pointF2.x, f10), i.j(pointF.y, pointF2.y, f10));
        return this.f17249g;
    }
}
