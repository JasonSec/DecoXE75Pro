package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.c;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.e;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.animatable.d;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.utils.j;
import java.util.ArrayList;
import java.util.List;

public abstract class a implements a.b, k, e {

    /* renamed from: a  reason: collision with root package name */
    private final PathMeasure f16593a = new PathMeasure();

    /* renamed from: b  reason: collision with root package name */
    private final Path f16594b = new Path();

    /* renamed from: c  reason: collision with root package name */
    private final Path f16595c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final RectF f16596d = new RectF();

    /* renamed from: e  reason: collision with root package name */
    private final LottieDrawable f16597e;

    /* renamed from: f  reason: collision with root package name */
    protected final com.airbnb.lottie.model.layer.a f16598f;

    /* renamed from: g  reason: collision with root package name */
    private final List<b> f16599g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final float[] f16600h;

    /* renamed from: i  reason: collision with root package name */
    final Paint f16601i;

    /* renamed from: j  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f16602j;

    /* renamed from: k  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Integer> f16603k;

    /* renamed from: l  reason: collision with root package name */
    private final List<com.airbnb.lottie.animation.keyframe.a<?, Float>> f16604l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f16605m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> f16606n;

    private static final class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final List<n> f16607a;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final t f16608b;

        private b(@Nullable t tVar) {
            this.f16607a = new ArrayList();
            this.f16608b = tVar;
        }
    }

    a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, Paint.Cap cap, Paint.Join join, float f10, d dVar, com.airbnb.lottie.model.animatable.b bVar, List<com.airbnb.lottie.model.animatable.b> list, com.airbnb.lottie.model.animatable.b bVar2) {
        com.airbnb.lottie.animation.a aVar2 = new com.airbnb.lottie.animation.a(1);
        this.f16601i = aVar2;
        this.f16597e = lottieDrawable;
        this.f16598f = aVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f10);
        this.f16603k = dVar.a();
        this.f16602j = bVar.a();
        this.f16605m = bVar2 == null ? null : bVar2.a();
        this.f16604l = new ArrayList(list.size());
        this.f16600h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f16604l.add(list.get(i10).a());
        }
        aVar.i(this.f16603k);
        aVar.i(this.f16602j);
        for (int i11 = 0; i11 < this.f16604l.size(); i11++) {
            aVar.i(this.f16604l.get(i11));
        }
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar3 = this.f16605m;
        if (aVar3 != null) {
            aVar.i(aVar3);
        }
        this.f16603k.a(this);
        this.f16602j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f16604l.get(i12).a(this);
        }
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar4 = this.f16605m;
        if (aVar4 != null) {
            aVar4.a(this);
        }
    }

    private void f(Matrix matrix) {
        e.a("StrokeContent#applyDashPattern");
        if (this.f16604l.isEmpty()) {
            e.b("StrokeContent#applyDashPattern");
            return;
        }
        float g10 = j.g(matrix);
        for (int i10 = 0; i10 < this.f16604l.size(); i10++) {
            this.f16600h[i10] = ((Float) this.f16604l.get(i10).h()).floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f16600h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f16600h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
            float[] fArr3 = this.f16600h;
            fArr3[i10] = fArr3[i10] * g10;
        }
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar = this.f16605m;
        this.f16601i.setPathEffect(new DashPathEffect(this.f16600h, aVar == null ? 0.0f : g10 * aVar.h().floatValue()));
        e.b("StrokeContent#applyDashPattern");
    }

    private void h(Canvas canvas, b bVar, Matrix matrix) {
        e.a("StrokeContent#applyTrimPath");
        if (bVar.f16608b == null) {
            e.b("StrokeContent#applyTrimPath");
            return;
        }
        this.f16594b.reset();
        for (int size = bVar.f16607a.size() - 1; size >= 0; size--) {
            this.f16594b.addPath(((n) bVar.f16607a.get(size)).getPath(), matrix);
        }
        this.f16593a.setPath(this.f16594b, false);
        float length = this.f16593a.getLength();
        while (this.f16593a.nextContour()) {
            length += this.f16593a.getLength();
        }
        float floatValue = (bVar.f16608b.f().h().floatValue() * length) / 360.0f;
        float floatValue2 = ((bVar.f16608b.h().h().floatValue() * length) / 100.0f) + floatValue;
        float floatValue3 = ((bVar.f16608b.d().h().floatValue() * length) / 100.0f) + floatValue;
        float f10 = 0.0f;
        for (int size2 = bVar.f16607a.size() - 1; size2 >= 0; size2--) {
            this.f16595c.set(((n) bVar.f16607a.get(size2)).getPath());
            this.f16595c.transform(matrix);
            this.f16593a.setPath(this.f16595c, false);
            float length2 = this.f16593a.getLength();
            float f11 = 1.0f;
            if (floatValue3 > length) {
                float f12 = floatValue3 - length;
                if (f12 < f10 + length2 && f10 < f12) {
                    j.a(this.f16595c, floatValue2 > length ? (floatValue2 - length) / length2 : 0.0f, Math.min(f12 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f16595c, this.f16601i);
                    f10 += length2;
                }
            }
            float f13 = f10 + length2;
            if (f13 >= floatValue2 && f10 <= floatValue3) {
                if (f13 > floatValue3 || floatValue2 >= f10) {
                    float f14 = floatValue2 < f10 ? 0.0f : (floatValue2 - f10) / length2;
                    if (floatValue3 <= f13) {
                        f11 = (floatValue3 - f10) / length2;
                    }
                    j.a(this.f16595c, f14, f11, 0.0f);
                }
                canvas.drawPath(this.f16595c, this.f16601i);
            }
            f10 += length2;
        }
        e.b("StrokeContent#applyTrimPath");
    }

    public void a() {
        this.f16597e.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        t tVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof t) {
                t tVar2 = (t) cVar;
                if (tVar2.i() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    tVar = tVar2;
                }
            }
        }
        if (tVar != null) {
            tVar.c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            c cVar2 = list2.get(size2);
            if (cVar2 instanceof t) {
                t tVar3 = (t) cVar2;
                if (tVar3.i() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f16599g.add(bVar);
                    }
                    bVar = new b(tVar3);
                    tVar3.c(this);
                }
            }
            if (cVar2 instanceof n) {
                if (bVar == null) {
                    bVar = new b(tVar);
                }
                bVar.f16607a.add((n) cVar2);
            }
        }
        if (bVar != null) {
            this.f16599g.add(bVar);
        }
    }

    @CallSuper
    public <T> void c(T t10, @Nullable com.airbnb.lottie.value.j<T> jVar) {
        com.airbnb.lottie.animation.keyframe.a aVar;
        if (t10 == l.f16838d) {
            aVar = this.f16603k;
        } else if (t10 == l.f16849o) {
            aVar = this.f16602j;
        } else if (t10 == l.C) {
            com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar2 = this.f16606n;
            if (aVar2 != null) {
                this.f16598f.C(aVar2);
            }
            if (jVar == null) {
                this.f16606n = null;
                return;
            }
            p pVar = new p(jVar);
            this.f16606n = pVar;
            pVar.a(this);
            this.f16598f.i(this.f16606n);
            return;
        } else {
            return;
        }
        aVar.m(jVar);
    }

    public void d(com.airbnb.lottie.model.d dVar, int i10, List<com.airbnb.lottie.model.d> list, com.airbnb.lottie.model.d dVar2) {
        i.l(dVar, i10, list, dVar2, this);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        e.a("StrokeContent#getBounds");
        this.f16594b.reset();
        for (int i10 = 0; i10 < this.f16599g.size(); i10++) {
            b bVar = this.f16599g.get(i10);
            for (int i11 = 0; i11 < bVar.f16607a.size(); i11++) {
                this.f16594b.addPath(((n) bVar.f16607a.get(i11)).getPath(), matrix);
            }
        }
        this.f16594b.computeBounds(this.f16596d, false);
        float o10 = ((c) this.f16602j).o();
        RectF rectF2 = this.f16596d;
        float f10 = o10 / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f16596d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        e.b("StrokeContent#getBounds");
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        e.a("StrokeContent#draw");
        if (j.h(matrix)) {
            e.b("StrokeContent#draw");
            return;
        }
        this.f16601i.setAlpha(i.c((int) ((((((float) i10) / 255.0f) * ((float) ((com.airbnb.lottie.animation.keyframe.e) this.f16603k).o())) / 100.0f) * 255.0f), 0, 255));
        this.f16601i.setStrokeWidth(((c) this.f16602j).o() * j.g(matrix));
        if (this.f16601i.getStrokeWidth() <= 0.0f) {
            e.b("StrokeContent#draw");
            return;
        }
        f(matrix);
        com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f16606n;
        if (aVar != null) {
            this.f16601i.setColorFilter(aVar.h());
        }
        for (int i11 = 0; i11 < this.f16599g.size(); i11++) {
            b bVar = this.f16599g.get(i11);
            if (bVar.f16608b != null) {
                h(canvas, bVar, matrix);
            } else {
                e.a("StrokeContent#buildPath");
                this.f16594b.reset();
                for (int size = bVar.f16607a.size() - 1; size >= 0; size--) {
                    this.f16594b.addPath(((n) bVar.f16607a.get(size)).getPath(), matrix);
                }
                e.b("StrokeContent#buildPath");
                e.a("StrokeContent#drawPath");
                canvas.drawPath(this.f16594b, this.f16601i);
                e.b("StrokeContent#drawPath");
            }
        }
        e.b("StrokeContent#draw");
    }
}
