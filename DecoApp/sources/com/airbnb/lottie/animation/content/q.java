package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.o;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.content.g;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.j;
import java.util.List;

public class q implements e, n, j, a.b, k {

    /* renamed from: a  reason: collision with root package name */
    private final Matrix f16705a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    private final Path f16706b = new Path();

    /* renamed from: c  reason: collision with root package name */
    private final LottieDrawable f16707c;

    /* renamed from: d  reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.a f16708d;

    /* renamed from: e  reason: collision with root package name */
    private final String f16709e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f16710f;

    /* renamed from: g  reason: collision with root package name */
    private final a<Float, Float> f16711g;

    /* renamed from: h  reason: collision with root package name */
    private final a<Float, Float> f16712h;

    /* renamed from: i  reason: collision with root package name */
    private final o f16713i;

    /* renamed from: j  reason: collision with root package name */
    private d f16714j;

    public q(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, g gVar) {
        this.f16707c = lottieDrawable;
        this.f16708d = aVar;
        this.f16709e = gVar.c();
        this.f16710f = gVar.f();
        a<Float, Float> a10 = gVar.b().a();
        this.f16711g = a10;
        aVar.i(a10);
        a10.a(this);
        a<Float, Float> a11 = gVar.d().a();
        this.f16712h = a11;
        aVar.i(a11);
        a11.a(this);
        o b10 = gVar.e().b();
        this.f16713i = b10;
        b10.a(aVar);
        b10.b(this);
    }

    public void a() {
        this.f16707c.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        this.f16714j.b(list, list2);
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        a<Float, Float> aVar;
        if (!this.f16713i.c(t10, jVar)) {
            if (t10 == l.f16851q) {
                aVar = this.f16711g;
            } else if (t10 == l.f16852r) {
                aVar = this.f16712h;
            } else {
                return;
            }
            aVar.m(jVar);
        }
    }

    public void d(d dVar, int i10, List<d> list, d dVar2) {
        i.l(dVar, i10, list, dVar2, this);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f16714j.e(rectF, matrix, z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0005 A[LOOP:0: B:3:0x0005->B:6:0x000f, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(java.util.ListIterator<com.airbnb.lottie.animation.content.c> r9) {
        /*
            r8 = this;
            com.airbnb.lottie.animation.content.d r0 = r8.f16714j
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x0012
            java.lang.Object r0 = r9.previous()
            if (r0 == r8) goto L_0x0012
            goto L_0x0005
        L_0x0012:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0017:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x0028
            java.lang.Object r0 = r9.previous()
            r6.add(r0)
            r9.remove()
            goto L_0x0017
        L_0x0028:
            java.util.Collections.reverse(r6)
            com.airbnb.lottie.animation.content.d r9 = new com.airbnb.lottie.animation.content.d
            com.airbnb.lottie.LottieDrawable r2 = r8.f16707c
            com.airbnb.lottie.model.layer.a r3 = r8.f16708d
            java.lang.String r4 = "Repeater"
            boolean r5 = r8.f16710f
            r7 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.f16714j = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.content.q.f(java.util.ListIterator):void");
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        float floatValue = this.f16711g.h().floatValue();
        float floatValue2 = this.f16712h.h().floatValue();
        float floatValue3 = this.f16713i.i().h().floatValue() / 100.0f;
        float floatValue4 = this.f16713i.e().h().floatValue() / 100.0f;
        for (int i11 = ((int) floatValue) - 1; i11 >= 0; i11--) {
            this.f16705a.set(matrix);
            float f10 = (float) i11;
            this.f16705a.preConcat(this.f16713i.g(f10 + floatValue2));
            this.f16714j.g(canvas, this.f16705a, (int) (((float) i10) * i.j(floatValue3, floatValue4, f10 / floatValue)));
        }
    }

    public String getName() {
        return this.f16709e;
    }

    public Path getPath() {
        Path path = this.f16714j.getPath();
        this.f16706b.reset();
        float floatValue = this.f16711g.h().floatValue();
        float floatValue2 = this.f16712h.h().floatValue();
        for (int i10 = ((int) floatValue) - 1; i10 >= 0; i10--) {
            this.f16705a.set(this.f16713i.g(((float) i10) + floatValue2));
            this.f16706b.addPath(path, this.f16705a);
        }
        return this.f16706b;
    }
}
