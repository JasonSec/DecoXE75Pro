package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.a;
import java.util.Collections;

public class m extends a<PointF, PointF> {

    /* renamed from: i  reason: collision with root package name */
    private final PointF f16762i = new PointF();

    /* renamed from: j  reason: collision with root package name */
    private final a<Float, Float> f16763j;

    /* renamed from: k  reason: collision with root package name */
    private final a<Float, Float> f16764k;

    public m(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.emptyList());
        this.f16763j = aVar;
        this.f16764k = aVar2;
        l(f());
    }

    public void l(float f10) {
        this.f16763j.l(f10);
        this.f16764k.l(f10);
        this.f16762i.set(this.f16763j.h().floatValue(), this.f16764k.h().floatValue());
        for (int i10 = 0; i10 < this.f16734a.size(); i10++) {
            this.f16734a.get(i10).a();
        }
    }

    /* renamed from: o */
    public PointF h() {
        return i((a<PointF>) null, 0.0f);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: p */
    public PointF i(a<PointF> aVar, float f10) {
        return this.f16762i;
    }
}
