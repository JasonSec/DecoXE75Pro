package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.m;
import java.util.List;

public class i implements m<PointF, PointF> {

    /* renamed from: a  reason: collision with root package name */
    private final b f16889a;

    /* renamed from: b  reason: collision with root package name */
    private final b f16890b;

    public i(b bVar, b bVar2) {
        this.f16889a = bVar;
        this.f16890b = bVar2;
    }

    public a<PointF, PointF> a() {
        return new m(this.f16889a.a(), this.f16890b.a());
    }

    public List<com.airbnb.lottie.value.a<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    public boolean c() {
        return this.f16889a.c() && this.f16890b.c();
    }
}
