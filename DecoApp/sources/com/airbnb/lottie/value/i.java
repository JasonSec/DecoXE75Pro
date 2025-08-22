package com.airbnb.lottie.value;

import android.graphics.PointF;
import androidx.annotation.NonNull;

public class i extends j<PointF> {

    /* renamed from: d  reason: collision with root package name */
    private final PointF f17253d = new PointF();

    public i() {
    }

    public i(@NonNull PointF pointF) {
        super(pointF);
    }

    public PointF e(b<PointF> bVar) {
        T t10 = this.f17256c;
        if (t10 != null) {
            return (PointF) t10;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    /* renamed from: f */
    public final PointF a(b<PointF> bVar) {
        this.f17253d.set(com.airbnb.lottie.utils.i.j(bVar.g().x, bVar.b().x, bVar.c()), com.airbnb.lottie.utils.i.j(bVar.g().y, bVar.b().y, bVar.c()));
        PointF e10 = e(bVar);
        this.f17253d.offset(e10.x, e10.y);
        return this.f17253d;
    }
}
