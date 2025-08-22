package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.h;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.c;
import com.airbnb.lottie.model.content.e;
import com.airbnb.lottie.value.j;

public class i extends a {

    /* renamed from: z  reason: collision with root package name */
    private static final int f16659z = 32;

    /* renamed from: o  reason: collision with root package name */
    private final String f16660o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f16661p;

    /* renamed from: q  reason: collision with root package name */
    private final h<LinearGradient> f16662q = new h<>();

    /* renamed from: r  reason: collision with root package name */
    private final h<RadialGradient> f16663r = new h<>();

    /* renamed from: s  reason: collision with root package name */
    private final RectF f16664s = new RectF();

    /* renamed from: t  reason: collision with root package name */
    private final GradientType f16665t;

    /* renamed from: u  reason: collision with root package name */
    private final int f16666u;

    /* renamed from: v  reason: collision with root package name */
    private final a<c, c> f16667v;

    /* renamed from: w  reason: collision with root package name */
    private final a<PointF, PointF> f16668w;

    /* renamed from: x  reason: collision with root package name */
    private final a<PointF, PointF> f16669x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private p f16670y;

    public i(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, e eVar) {
        super(lottieDrawable, aVar, eVar.b().toPaintCap(), eVar.g().toPaintJoin(), eVar.i(), eVar.k(), eVar.m(), eVar.h(), eVar.c());
        this.f16660o = eVar.j();
        this.f16665t = eVar.f();
        this.f16661p = eVar.n();
        this.f16666u = (int) (lottieDrawable.t().d() / 32.0f);
        a<c, c> a10 = eVar.e().a();
        this.f16667v = a10;
        a10.a(this);
        aVar.i(a10);
        a<PointF, PointF> a11 = eVar.l().a();
        this.f16668w = a11;
        a11.a(this);
        aVar.i(a11);
        a<PointF, PointF> a12 = eVar.d().a();
        this.f16669x = a12;
        a12.a(this);
        aVar.i(a12);
    }

    private int[] i(int[] iArr) {
        p pVar = this.f16670y;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    private int j() {
        int round = Math.round(this.f16668w.f() * ((float) this.f16666u));
        int round2 = Math.round(this.f16669x.f() * ((float) this.f16666u));
        int round3 = Math.round(this.f16667v.f() * ((float) this.f16666u));
        int i10 = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i10 = i10 * 31 * round2;
        }
        return round3 != 0 ? i10 * 31 * round3 : i10;
    }

    private LinearGradient k() {
        long j10 = (long) j();
        LinearGradient i10 = this.f16662q.i(j10);
        if (i10 != null) {
            return i10;
        }
        PointF h10 = this.f16668w.h();
        PointF h11 = this.f16669x.h();
        c h12 = this.f16667v.h();
        LinearGradient linearGradient = new LinearGradient(h10.x, h10.y, h11.x, h11.y, i(h12.a()), h12.b(), Shader.TileMode.CLAMP);
        this.f16662q.p(j10, linearGradient);
        return linearGradient;
    }

    private RadialGradient l() {
        long j10 = (long) j();
        RadialGradient i10 = this.f16663r.i(j10);
        if (i10 != null) {
            return i10;
        }
        PointF h10 = this.f16668w.h();
        PointF h11 = this.f16669x.h();
        c h12 = this.f16667v.h();
        int[] i11 = i(h12.a());
        float[] b10 = h12.b();
        float f10 = h10.x;
        float f11 = h10.y;
        RadialGradient radialGradient = new RadialGradient(f10, f11, (float) Math.hypot((double) (h11.x - f10), (double) (h11.y - f11)), i11, b10, Shader.TileMode.CLAMP);
        this.f16663r.p(j10, radialGradient);
        return radialGradient;
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        super.c(t10, jVar);
        if (t10 == l.D) {
            p pVar = this.f16670y;
            if (pVar != null) {
                this.f16598f.C(pVar);
            }
            if (jVar == null) {
                this.f16670y = null;
                return;
            }
            p pVar2 = new p(jVar);
            this.f16670y = pVar2;
            pVar2.a(this);
            this.f16598f.i(this.f16670y);
        }
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (!this.f16661p) {
            e(this.f16664s, matrix, false);
            Shader k10 = this.f16665t == GradientType.LINEAR ? k() : l();
            k10.setLocalMatrix(matrix);
            this.f16601i.setShader(k10);
            super.g(canvas, matrix, i10);
        }
    }

    public String getName() {
        return this.f16660o;
    }
}
