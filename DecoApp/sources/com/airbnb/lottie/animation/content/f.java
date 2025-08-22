package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.j;
import java.util.List;

public class f implements n, a.b, k {

    /* renamed from: i  reason: collision with root package name */
    private static final float f16621i = 0.55228f;

    /* renamed from: a  reason: collision with root package name */
    private final Path f16622a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final String f16623b;

    /* renamed from: c  reason: collision with root package name */
    private final LottieDrawable f16624c;

    /* renamed from: d  reason: collision with root package name */
    private final a<?, PointF> f16625d;

    /* renamed from: e  reason: collision with root package name */
    private final a<?, PointF> f16626e;

    /* renamed from: f  reason: collision with root package name */
    private final com.airbnb.lottie.model.content.a f16627f;

    /* renamed from: g  reason: collision with root package name */
    private b f16628g = new b();

    /* renamed from: h  reason: collision with root package name */
    private boolean f16629h;

    public f(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.a aVar2) {
        this.f16623b = aVar2.b();
        this.f16624c = lottieDrawable;
        a<PointF, PointF> a10 = aVar2.d().a();
        this.f16625d = a10;
        a<PointF, PointF> a11 = aVar2.c().a();
        this.f16626e = a11;
        this.f16627f = aVar2;
        aVar.i(a10);
        aVar.i(a11);
        a10.a(this);
        a11.a(this);
    }

    private void f() {
        this.f16629h = false;
        this.f16624c.invalidateSelf();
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
                    this.f16628g.a(tVar);
                    tVar.c(this);
                }
            }
        }
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        a<?, PointF> aVar;
        if (t10 == l.f16841g) {
            aVar = this.f16625d;
        } else if (t10 == l.f16844j) {
            aVar = this.f16626e;
        } else {
            return;
        }
        aVar.m(jVar);
    }

    public void d(d dVar, int i10, List<d> list, d dVar2) {
        i.l(dVar, i10, list, dVar2, this);
    }

    public String getName() {
        return this.f16623b;
    }

    public Path getPath() {
        if (this.f16629h) {
            return this.f16622a;
        }
        this.f16622a.reset();
        if (!this.f16627f.e()) {
            PointF h10 = this.f16625d.h();
            float f10 = h10.x / 2.0f;
            float f11 = h10.y / 2.0f;
            float f12 = f10 * f16621i;
            float f13 = f16621i * f11;
            this.f16622a.reset();
            if (this.f16627f.f()) {
                float f14 = -f11;
                this.f16622a.moveTo(0.0f, f14);
                float f15 = 0.0f - f12;
                float f16 = -f10;
                float f17 = 0.0f - f13;
                this.f16622a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
                float f18 = f13 + 0.0f;
                float f19 = f14;
                this.f16622a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
                float f20 = f12 + 0.0f;
                this.f16622a.cubicTo(f20, f11, f10, f18, f10, 0.0f);
                this.f16622a.cubicTo(f10, f17, f20, f19, 0.0f, f19);
            } else {
                float f21 = -f11;
                this.f16622a.moveTo(0.0f, f21);
                float f22 = f12 + 0.0f;
                float f23 = 0.0f - f13;
                this.f16622a.cubicTo(f22, f21, f10, f23, f10, 0.0f);
                float f24 = f13 + 0.0f;
                this.f16622a.cubicTo(f10, f24, f22, f11, 0.0f, f11);
                float f25 = 0.0f - f12;
                float f26 = -f10;
                this.f16622a.cubicTo(f25, f11, f26, f24, f26, 0.0f);
                float f27 = f21;
                this.f16622a.cubicTo(f26, f23, f25, f27, 0.0f, f27);
            }
            PointF h11 = this.f16626e.h();
            this.f16622a.offset(h11.x, h11.y);
            this.f16622a.close();
            this.f16628g.b(this.f16622a);
        }
        this.f16629h = true;
        return this.f16622a;
    }
}
