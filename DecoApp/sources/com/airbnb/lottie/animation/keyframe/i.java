package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.a;
import com.airbnb.lottie.value.j;
import java.util.List;

public class i extends f<PointF> {

    /* renamed from: i  reason: collision with root package name */
    private final PointF f16754i = new PointF();

    /* renamed from: j  reason: collision with root package name */
    private final float[] f16755j = new float[2];

    /* renamed from: k  reason: collision with root package name */
    private h f16756k;

    /* renamed from: l  reason: collision with root package name */
    private PathMeasure f16757l = new PathMeasure();

    public i(List<? extends a<PointF>> list) {
        super(list);
    }

    /* renamed from: o */
    public PointF i(a<PointF> aVar, float f10) {
        h hVar = (h) aVar;
        Path j10 = hVar.j();
        if (j10 == null) {
            return (PointF) aVar.f17229b;
        }
        j<A> jVar = this.f16738e;
        if (jVar != null) {
            PointF pointF = (PointF) jVar.b(hVar.f17232e, hVar.f17233f.floatValue(), hVar.f17229b, hVar.f17230c, e(), f10, f());
            if (pointF != null) {
                return pointF;
            }
        }
        if (this.f16756k != hVar) {
            this.f16757l.setPath(j10, false);
            this.f16756k = hVar;
        }
        PathMeasure pathMeasure = this.f16757l;
        pathMeasure.getPosTan(f10 * pathMeasure.getLength(), this.f16755j, (float[]) null);
        PointF pointF2 = this.f16754i;
        float[] fArr = this.f16755j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f16754i;
    }
}
