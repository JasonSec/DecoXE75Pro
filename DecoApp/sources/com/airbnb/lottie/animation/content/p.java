package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.c;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.content.f;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.j;
import java.util.List;

public class p implements a.b, k, n {

    /* renamed from: a  reason: collision with root package name */
    private final Path f16695a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final RectF f16696b = new RectF();

    /* renamed from: c  reason: collision with root package name */
    private final String f16697c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f16698d;

    /* renamed from: e  reason: collision with root package name */
    private final LottieDrawable f16699e;

    /* renamed from: f  reason: collision with root package name */
    private final a<?, PointF> f16700f;

    /* renamed from: g  reason: collision with root package name */
    private final a<?, PointF> f16701g;

    /* renamed from: h  reason: collision with root package name */
    private final a<?, Float> f16702h;

    /* renamed from: i  reason: collision with root package name */
    private b f16703i = new b();

    /* renamed from: j  reason: collision with root package name */
    private boolean f16704j;

    public p(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, f fVar) {
        this.f16697c = fVar.c();
        this.f16698d = fVar.f();
        this.f16699e = lottieDrawable;
        a<PointF, PointF> a10 = fVar.d().a();
        this.f16700f = a10;
        a<PointF, PointF> a11 = fVar.e().a();
        this.f16701g = a11;
        a<Float, Float> a12 = fVar.b().a();
        this.f16702h = a12;
        aVar.i(a10);
        aVar.i(a11);
        aVar.i(a12);
        a10.a(this);
        a11.a(this);
        a12.a(this);
    }

    private void f() {
        this.f16704j = false;
        this.f16699e.invalidateSelf();
    }

    public void a() {
        f();
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof t) {
                t tVar = (t) cVar;
                if (tVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f16703i.a(tVar);
                    tVar.c(this);
                }
            }
        }
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        a aVar;
        if (t10 == l.f16842h) {
            aVar = this.f16701g;
        } else if (t10 == l.f16844j) {
            aVar = this.f16700f;
        } else if (t10 == l.f16843i) {
            aVar = this.f16702h;
        } else {
            return;
        }
        aVar.m(jVar);
    }

    public void d(d dVar, int i10, List<d> list, d dVar2) {
        i.l(dVar, i10, list, dVar2, this);
    }

    public String getName() {
        return this.f16697c;
    }

    public Path getPath() {
        if (this.f16704j) {
            return this.f16695a;
        }
        this.f16695a.reset();
        if (!this.f16698d) {
            PointF h10 = this.f16701g.h();
            float f10 = h10.x / 2.0f;
            float f11 = h10.y / 2.0f;
            a<?, Float> aVar = this.f16702h;
            float o10 = aVar == null ? 0.0f : ((c) aVar).o();
            float min = Math.min(f10, f11);
            if (o10 > min) {
                o10 = min;
            }
            PointF h11 = this.f16700f.h();
            this.f16695a.moveTo(h11.x + f10, (h11.y - f11) + o10);
            this.f16695a.lineTo(h11.x + f10, (h11.y + f11) - o10);
            int i10 = (o10 > 0.0f ? 1 : (o10 == 0.0f ? 0 : -1));
            if (i10 > 0) {
                RectF rectF = this.f16696b;
                float f12 = h11.x;
                float f13 = o10 * 2.0f;
                float f14 = h11.y;
                rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
                this.f16695a.arcTo(this.f16696b, 0.0f, 90.0f, false);
            }
            this.f16695a.lineTo((h11.x - f10) + o10, h11.y + f11);
            if (i10 > 0) {
                RectF rectF2 = this.f16696b;
                float f15 = h11.x;
                float f16 = h11.y;
                float f17 = o10 * 2.0f;
                rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
                this.f16695a.arcTo(this.f16696b, 90.0f, 90.0f, false);
            }
            this.f16695a.lineTo(h11.x - f10, (h11.y - f11) + o10);
            if (i10 > 0) {
                RectF rectF3 = this.f16696b;
                float f18 = h11.x;
                float f19 = h11.y;
                float f20 = o10 * 2.0f;
                rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
                this.f16695a.arcTo(this.f16696b, 180.0f, 90.0f, false);
            }
            this.f16695a.lineTo((h11.x + f10) - o10, h11.y - f11);
            if (i10 > 0) {
                RectF rectF4 = this.f16696b;
                float f21 = h11.x;
                float f22 = o10 * 2.0f;
                float f23 = h11.y;
                rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
                this.f16695a.arcTo(this.f16696b, 270.0f, 90.0f, false);
            }
            this.f16695a.close();
            this.f16703i.b(this.f16695a);
        }
        this.f16704j = true;
        return this.f16695a;
    }
}
