package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.i;
import com.airbnb.lottie.animation.keyframe.j;
import com.airbnb.lottie.value.a;
import java.util.Collections;
import java.util.List;

public class e implements m<PointF, PointF> {

    /* renamed from: a  reason: collision with root package name */
    private final List<a<PointF>> f16888a;

    public e() {
        this.f16888a = Collections.singletonList(new a(new PointF(0.0f, 0.0f)));
    }

    public e(List<a<PointF>> list) {
        this.f16888a = list;
    }

    public com.airbnb.lottie.animation.keyframe.a<PointF, PointF> a() {
        return this.f16888a.get(0).h() ? new j(this.f16888a) : new i(this.f16888a);
    }

    public List<a<PointF>> b() {
        return this.f16888a;
    }

    public boolean c() {
        return this.f16888a.size() == 1 && this.f16888a.get(0).h();
    }
}
