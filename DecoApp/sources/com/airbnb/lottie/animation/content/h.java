package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.e;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.c;
import com.airbnb.lottie.model.content.d;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.j;
import java.util.ArrayList;
import java.util.List;

public class h implements e, a.b, k {

    /* renamed from: s  reason: collision with root package name */
    private static final int f16640s = 32;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f16641a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f16642b;

    /* renamed from: c  reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.a f16643c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.collection.h<LinearGradient> f16644d = new androidx.collection.h<>();

    /* renamed from: e  reason: collision with root package name */
    private final androidx.collection.h<RadialGradient> f16645e = new androidx.collection.h<>();

    /* renamed from: f  reason: collision with root package name */
    private final Path f16646f;

    /* renamed from: g  reason: collision with root package name */
    private final Paint f16647g;

    /* renamed from: h  reason: collision with root package name */
    private final RectF f16648h;

    /* renamed from: i  reason: collision with root package name */
    private final List<n> f16649i;

    /* renamed from: j  reason: collision with root package name */
    private final GradientType f16650j;

    /* renamed from: k  reason: collision with root package name */
    private final a<c, c> f16651k;

    /* renamed from: l  reason: collision with root package name */
    private final a<Integer, Integer> f16652l;

    /* renamed from: m  reason: collision with root package name */
    private final a<PointF, PointF> f16653m;

    /* renamed from: n  reason: collision with root package name */
    private final a<PointF, PointF> f16654n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f16655o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private p f16656p;

    /* renamed from: q  reason: collision with root package name */
    private final LottieDrawable f16657q;

    /* renamed from: r  reason: collision with root package name */
    private final int f16658r;

    public h(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, d dVar) {
        Path path = new Path();
        this.f16646f = path;
        this.f16647g = new com.airbnb.lottie.animation.a(1);
        this.f16648h = new RectF();
        this.f16649i = new ArrayList();
        this.f16643c = aVar;
        this.f16641a = dVar.h();
        this.f16642b = dVar.k();
        this.f16657q = lottieDrawable;
        this.f16650j = dVar.e();
        path.setFillType(dVar.c());
        this.f16658r = (int) (lottieDrawable.t().d() / 32.0f);
        a<c, c> a10 = dVar.d().a();
        this.f16651k = a10;
        a10.a(this);
        aVar.i(a10);
        a<Integer, Integer> a11 = dVar.i().a();
        this.f16652l = a11;
        a11.a(this);
        aVar.i(a11);
        a<PointF, PointF> a12 = dVar.j().a();
        this.f16653m = a12;
        a12.a(this);
        aVar.i(a12);
        a<PointF, PointF> a13 = dVar.b().a();
        this.f16654n = a13;
        a13.a(this);
        aVar.i(a13);
    }

    private int[] f(int[] iArr) {
        p pVar = this.f16656p;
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

    private int h() {
        int round = Math.round(this.f16653m.f() * ((float) this.f16658r));
        int round2 = Math.round(this.f16654n.f() * ((float) this.f16658r));
        int round3 = Math.round(this.f16651k.f() * ((float) this.f16658r));
        int i10 = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i10 = i10 * 31 * round2;
        }
        return round3 != 0 ? i10 * 31 * round3 : i10;
    }

    private LinearGradient i() {
        long h10 = (long) h();
        LinearGradient i10 = this.f16644d.i(h10);
        if (i10 != null) {
            return i10;
        }
        PointF h11 = this.f16653m.h();
        PointF h12 = this.f16654n.h();
        c h13 = this.f16651k.h();
        LinearGradient linearGradient = new LinearGradient(h11.x, h11.y, h12.x, h12.y, f(h13.a()), h13.b(), Shader.TileMode.CLAMP);
        this.f16644d.p(h10, linearGradient);
        return linearGradient;
    }

    private RadialGradient j() {
        long h10 = (long) h();
        RadialGradient i10 = this.f16645e.i(h10);
        if (i10 != null) {
            return i10;
        }
        PointF h11 = this.f16653m.h();
        PointF h12 = this.f16654n.h();
        c h13 = this.f16651k.h();
        int[] f10 = f(h13.a());
        float[] b10 = h13.b();
        float f11 = h11.x;
        float f12 = h11.y;
        float hypot = (float) Math.hypot((double) (h12.x - f11), (double) (h12.y - f12));
        if (hypot <= 0.0f) {
            hypot = 0.001f;
        }
        RadialGradient radialGradient = new RadialGradient(f11, f12, hypot, f10, b10, Shader.TileMode.CLAMP);
        this.f16645e.p(h10, radialGradient);
        return radialGradient;
    }

    public void a() {
        this.f16657q.invalidateSelf();
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof n) {
                this.f16649i.add((n) cVar);
            }
        }
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        com.airbnb.lottie.model.layer.a aVar;
        a aVar2;
        if (t10 == l.f16838d) {
            this.f16652l.m(jVar);
            return;
        }
        if (t10 == l.C) {
            a<ColorFilter, ColorFilter> aVar3 = this.f16655o;
            if (aVar3 != null) {
                this.f16643c.C(aVar3);
            }
            if (jVar == null) {
                this.f16655o = null;
                return;
            }
            p pVar = new p(jVar);
            this.f16655o = pVar;
            pVar.a(this);
            aVar = this.f16643c;
            aVar2 = this.f16655o;
        } else if (t10 == l.D) {
            p pVar2 = this.f16656p;
            if (pVar2 != null) {
                this.f16643c.C(pVar2);
            }
            if (jVar == null) {
                this.f16656p = null;
                return;
            }
            p pVar3 = new p(jVar);
            this.f16656p = pVar3;
            pVar3.a(this);
            aVar = this.f16643c;
            aVar2 = this.f16656p;
        } else {
            return;
        }
        aVar.i(aVar2);
    }

    public void d(com.airbnb.lottie.model.d dVar, int i10, List<com.airbnb.lottie.model.d> list, com.airbnb.lottie.model.d dVar2) {
        i.l(dVar, i10, list, dVar2, this);
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f16646f.reset();
        for (int i10 = 0; i10 < this.f16649i.size(); i10++) {
            this.f16646f.addPath(this.f16649i.get(i10).getPath(), matrix);
        }
        this.f16646f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (!this.f16642b) {
            e.a("GradientFillContent#draw");
            this.f16646f.reset();
            for (int i11 = 0; i11 < this.f16649i.size(); i11++) {
                this.f16646f.addPath(this.f16649i.get(i11).getPath(), matrix);
            }
            this.f16646f.computeBounds(this.f16648h, false);
            Shader i12 = this.f16650j == GradientType.LINEAR ? i() : j();
            i12.setLocalMatrix(matrix);
            this.f16647g.setShader(i12);
            a<ColorFilter, ColorFilter> aVar = this.f16655o;
            if (aVar != null) {
                this.f16647g.setColorFilter(aVar.h());
            }
            this.f16647g.setAlpha(i.c((int) ((((((float) i10) / 255.0f) * ((float) this.f16652l.h().intValue())) / 100.0f) * 255.0f), 0, 255));
            canvas.drawPath(this.f16646f, this.f16647g);
            e.b("GradientFillContent#draw");
        }
    }

    public String getName() {
        return this.f16641a;
    }
}
