package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.f;
import com.airbnb.lottie.value.a;

public class h extends a<PointF> {
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private Path f16752q;

    /* renamed from: r  reason: collision with root package name */
    private final a<PointF> f16753r;

    public h(f fVar, a<PointF> aVar) {
        super(fVar, aVar.f17229b, aVar.f17230c, aVar.f17231d, aVar.f17232e, aVar.f17233f);
        this.f16753r = aVar;
        i();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r4.f17229b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i() {
        /*
            r4 = this;
            T r0 = r4.f17230c
            if (r0 == 0) goto L_0x001b
            T r1 = r4.f17229b
            if (r1 == 0) goto L_0x001b
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            r2 = r0
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            float r2 = r2.x
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            float r0 = r0.y
            boolean r0 = r1.equals(r2, r0)
            if (r0 == 0) goto L_0x001b
            r0 = 1
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            T r1 = r4.f17230c
            if (r1 == 0) goto L_0x0034
            if (r0 != 0) goto L_0x0034
            T r0 = r4.f17229b
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            com.airbnb.lottie.value.a<android.graphics.PointF> r2 = r4.f16753r
            android.graphics.PointF r3 = r2.f17240m
            android.graphics.PointF r2 = r2.f17241n
            android.graphics.Path r0 = com.airbnb.lottie.utils.j.d(r0, r1, r3, r2)
            r4.f16752q = r0
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.keyframe.h.i():void");
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Path j() {
        return this.f16752q;
    }
}
