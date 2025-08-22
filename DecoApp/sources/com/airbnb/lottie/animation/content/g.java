package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.b;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.e;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.content.i;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.value.j;
import java.util.ArrayList;
import java.util.List;

public class g implements e, a.b, k {

    /* renamed from: a  reason: collision with root package name */
    private final Path f16630a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f16631b = new com.airbnb.lottie.animation.a(1);

    /* renamed from: c  reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.a f16632c;

    /* renamed from: d  reason: collision with root package name */
    private final String f16633d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f16634e;

    /* renamed from: f  reason: collision with root package name */
    private final List<n> f16635f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final a<Integer, Integer> f16636g;

    /* renamed from: h  reason: collision with root package name */
    private final a<Integer, Integer> f16637h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f16638i;

    /* renamed from: j  reason: collision with root package name */
    private final LottieDrawable f16639j;

    public g(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, i iVar) {
        Path path = new Path();
        this.f16630a = path;
        this.f16632c = aVar;
        this.f16633d = iVar.d();
        this.f16634e = iVar.f();
        this.f16639j = lottieDrawable;
        if (iVar.b() == null || iVar.e() == null) {
            this.f16636g = null;
            this.f16637h = null;
            return;
        }
        path.setFillType(iVar.c());
        a<Integer, Integer> a10 = iVar.b().a();
        this.f16636g = a10;
        a10.a(this);
        aVar.i(a10);
        a<Integer, Integer> a11 = iVar.e().a();
        this.f16637h = a11;
        a11.a(this);
        aVar.i(a11);
    }

    public void a() {
        this.f16639j.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof n) {
                this.f16635f.add((n) cVar);
            }
        }
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        a<Integer, Integer> aVar;
        if (t10 == l.f16835a) {
            aVar = this.f16636g;
        } else if (t10 == l.f16838d) {
            aVar = this.f16637h;
        } else if (t10 == l.C) {
            a<ColorFilter, ColorFilter> aVar2 = this.f16638i;
            if (aVar2 != null) {
                this.f16632c.C(aVar2);
            }
            if (jVar == null) {
                this.f16638i = null;
                return;
            }
            p pVar = new p(jVar);
            this.f16638i = pVar;
            pVar.a(this);
            this.f16632c.i(this.f16638i);
            return;
        } else {
            return;
        }
        aVar.m(jVar);
    }

    public void d(d dVar, int i10, List<d> list, d dVar2) {
        com.airbnb.lottie.utils.i.l(dVar, i10, list, dVar2, this);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f16630a.reset();
        for (int i10 = 0; i10 < this.f16635f.size(); i10++) {
            this.f16630a.addPath(this.f16635f.get(i10).getPath(), matrix);
        }
        this.f16630a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (!this.f16634e) {
            e.a("FillContent#draw");
            this.f16631b.setColor(((b) this.f16636g).o());
            this.f16631b.setAlpha(com.airbnb.lottie.utils.i.c((int) ((((((float) i10) / 255.0f) * ((float) this.f16637h.h().intValue())) / 100.0f) * 255.0f), 0, 255));
            a<ColorFilter, ColorFilter> aVar = this.f16638i;
            if (aVar != null) {
                this.f16631b.setColorFilter(aVar.h());
            }
            this.f16630a.reset();
            for (int i11 = 0; i11 < this.f16635f.size(); i11++) {
                this.f16630a.addPath(this.f16635f.get(i11).getPath(), matrix);
            }
            canvas.drawPath(this.f16630a, this.f16631b);
            e.b("FillContent#draw");
        }
    }

    public String getName() {
        return this.f16633d;
    }
}
