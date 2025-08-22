package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.a;
import java.util.List;

public class j extends f<PointF> {

    /* renamed from: i  reason: collision with root package name */
    private final PointF f16758i = new PointF();

    public j(List<a<PointF>> list) {
        super(list);
    }

    /* renamed from: o */
    public PointF i(a<PointF> aVar, float f10) {
        T t10;
        T t11 = aVar.f17229b;
        if (t11 == null || (t10 = aVar.f17230c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t11;
        PointF pointF2 = (PointF) t10;
        com.airbnb.lottie.value.j<A> jVar = this.f16738e;
        if (jVar != null) {
            PointF pointF3 = (PointF) jVar.b(aVar.f17232e, aVar.f17233f.floatValue(), pointF, pointF2, f10, e(), f());
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = this.f16758i;
        float f11 = pointF.x;
        float f12 = pointF.y;
        pointF4.set(f11 + ((pointF2.x - f11) * f10), f12 + (f10 * (pointF2.y - f12)));
        return this.f16758i;
    }
}
