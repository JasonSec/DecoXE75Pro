package com.airbnb.lottie.animation.keyframe;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.model.animatable.l;
import com.airbnb.lottie.model.layer.a;
import com.airbnb.lottie.value.j;
import com.airbnb.lottie.value.k;
import java.util.Collections;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private final Matrix f16765a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    private final Matrix f16766b;

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f16767c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f16768d;

    /* renamed from: e  reason: collision with root package name */
    private final float[] f16769e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private a<PointF, PointF> f16770f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private a<?, PointF> f16771g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private a<k, k> f16772h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private a<Float, Float> f16773i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private a<Integer, Integer> f16774j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private c f16775k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private c f16776l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private a<?, Float> f16777m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private a<?, Float> f16778n;

    public o(l lVar) {
        this.f16770f = lVar.c() == null ? null : lVar.c().a();
        this.f16771g = lVar.f() == null ? null : lVar.f().a();
        this.f16772h = lVar.h() == null ? null : lVar.h().a();
        this.f16773i = lVar.g() == null ? null : lVar.g().a();
        c cVar = lVar.i() == null ? null : (c) lVar.i().a();
        this.f16775k = cVar;
        if (cVar != null) {
            this.f16766b = new Matrix();
            this.f16767c = new Matrix();
            this.f16768d = new Matrix();
            this.f16769e = new float[9];
        } else {
            this.f16766b = null;
            this.f16767c = null;
            this.f16768d = null;
            this.f16769e = null;
        }
        this.f16776l = lVar.j() == null ? null : (c) lVar.j().a();
        if (lVar.e() != null) {
            this.f16774j = lVar.e().a();
        }
        if (lVar.k() != null) {
            this.f16777m = lVar.k().a();
        } else {
            this.f16777m = null;
        }
        if (lVar.d() != null) {
            this.f16778n = lVar.d().a();
        } else {
            this.f16778n = null;
        }
    }

    private void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f16769e[i10] = 0.0f;
        }
    }

    public void a(a aVar) {
        aVar.i(this.f16774j);
        aVar.i(this.f16777m);
        aVar.i(this.f16778n);
        aVar.i(this.f16770f);
        aVar.i(this.f16771g);
        aVar.i(this.f16772h);
        aVar.i(this.f16773i);
        aVar.i(this.f16775k);
        aVar.i(this.f16776l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.f16774j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f16777m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f16778n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f16770f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f16771g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<k, k> aVar6 = this.f16772h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f16773i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        c cVar = this.f16775k;
        if (cVar != null) {
            cVar.a(bVar);
        }
        c cVar2 = this.f16776l;
        if (cVar2 != null) {
            cVar2.a(bVar);
        }
    }

    public <T> boolean c(T t10, @Nullable j<T> jVar) {
        c cVar;
        a aVar;
        c cVar2;
        a<?, Float> aVar2;
        if (t10 == com.airbnb.lottie.l.f16839e) {
            aVar = this.f16770f;
            if (aVar == null) {
                this.f16770f = new p(jVar, new PointF());
                return true;
            }
        } else if (t10 == com.airbnb.lottie.l.f16840f) {
            aVar = this.f16771g;
            if (aVar == null) {
                this.f16771g = new p(jVar, new PointF());
                return true;
            }
        } else if (t10 == com.airbnb.lottie.l.f16845k) {
            aVar = this.f16772h;
            if (aVar == null) {
                this.f16772h = new p(jVar, new k());
                return true;
            }
        } else if (t10 == com.airbnb.lottie.l.f16846l) {
            aVar = this.f16773i;
            if (aVar == null) {
                this.f16773i = new p(jVar, Float.valueOf(0.0f));
                return true;
            }
        } else if (t10 == com.airbnb.lottie.l.f16837c) {
            aVar = this.f16774j;
            if (aVar == null) {
                this.f16774j = new p(jVar, 100);
                return true;
            }
        } else {
            if (t10 != com.airbnb.lottie.l.f16859y || (aVar2 = this.f16777m) == null) {
                if (t10 != com.airbnb.lottie.l.f16860z || (aVar2 = this.f16778n) == null) {
                    if (t10 == com.airbnb.lottie.l.f16847m && (cVar2 = this.f16775k) != null) {
                        if (cVar2 == null) {
                            this.f16775k = new c(Collections.singletonList(new com.airbnb.lottie.value.a(Float.valueOf(0.0f))));
                        }
                        aVar = this.f16775k;
                    } else if (t10 != com.airbnb.lottie.l.f16848n || (cVar = this.f16776l) == null) {
                        return false;
                    } else {
                        if (cVar == null) {
                            this.f16776l = new c(Collections.singletonList(new com.airbnb.lottie.value.a(Float.valueOf(0.0f))));
                        }
                        aVar = this.f16776l;
                    }
                } else if (aVar2 == null) {
                    this.f16778n = new p(jVar, 100);
                    return true;
                }
            } else if (aVar2 == null) {
                this.f16777m = new p(jVar, 100);
                return true;
            }
            aVar2.m(jVar);
            return true;
        }
        aVar.m(jVar);
        return true;
    }

    @Nullable
    public a<?, Float> e() {
        return this.f16778n;
    }

    public Matrix f() {
        this.f16765a.reset();
        a<?, PointF> aVar = this.f16771g;
        if (aVar != null) {
            PointF h10 = aVar.h();
            float f10 = h10.x;
            if (!(f10 == 0.0f && h10.y == 0.0f)) {
                this.f16765a.preTranslate(f10, h10.y);
            }
        }
        a<Float, Float> aVar2 = this.f16773i;
        if (aVar2 != null) {
            float floatValue = aVar2 instanceof p ? aVar2.h().floatValue() : ((c) aVar2).o();
            if (floatValue != 0.0f) {
                this.f16765a.preRotate(floatValue);
            }
        }
        if (this.f16775k != null) {
            c cVar = this.f16776l;
            float cos = cVar == null ? 0.0f : (float) Math.cos(Math.toRadians((double) ((-cVar.o()) + 90.0f)));
            c cVar2 = this.f16776l;
            float sin = cVar2 == null ? 1.0f : (float) Math.sin(Math.toRadians((double) ((-cVar2.o()) + 90.0f)));
            d();
            float[] fArr = this.f16769e;
            fArr[0] = cos;
            fArr[1] = sin;
            float f11 = -sin;
            fArr[3] = f11;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.f16766b.setValues(fArr);
            d();
            float[] fArr2 = this.f16769e;
            fArr2[0] = 1.0f;
            fArr2[3] = (float) Math.tan(Math.toRadians((double) this.f16775k.o()));
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f16767c.setValues(fArr2);
            d();
            float[] fArr3 = this.f16769e;
            fArr3[0] = cos;
            fArr3[1] = f11;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.f16768d.setValues(fArr3);
            this.f16767c.preConcat(this.f16766b);
            this.f16768d.preConcat(this.f16767c);
            this.f16765a.preConcat(this.f16768d);
        }
        a<k, k> aVar3 = this.f16772h;
        if (aVar3 != null) {
            k h11 = aVar3.h();
            if (!(h11.b() == 1.0f && h11.c() == 1.0f)) {
                this.f16765a.preScale(h11.b(), h11.c());
            }
        }
        a<PointF, PointF> aVar4 = this.f16770f;
        if (aVar4 != null) {
            PointF h12 = aVar4.h();
            float f12 = h12.x;
            if (!(f12 == 0.0f && h12.y == 0.0f)) {
                this.f16765a.preTranslate(-f12, -h12.y);
            }
        }
        return this.f16765a;
    }

    public Matrix g(float f10) {
        a<?, PointF> aVar = this.f16771g;
        PointF pointF = null;
        PointF h10 = aVar == null ? null : aVar.h();
        a<k, k> aVar2 = this.f16772h;
        k h11 = aVar2 == null ? null : aVar2.h();
        this.f16765a.reset();
        if (h10 != null) {
            this.f16765a.preTranslate(h10.x * f10, h10.y * f10);
        }
        if (h11 != null) {
            double d10 = (double) f10;
            this.f16765a.preScale((float) Math.pow((double) h11.b(), d10), (float) Math.pow((double) h11.c(), d10));
        }
        a<Float, Float> aVar3 = this.f16773i;
        if (aVar3 != null) {
            float floatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f16770f;
            if (aVar4 != null) {
                pointF = aVar4.h();
            }
            Matrix matrix = this.f16765a;
            float f11 = floatValue * f10;
            float f12 = 0.0f;
            float f13 = pointF == null ? 0.0f : pointF.x;
            if (pointF != null) {
                f12 = pointF.y;
            }
            matrix.preRotate(f11, f13, f12);
        }
        return this.f16765a;
    }

    @Nullable
    public a<?, Integer> h() {
        return this.f16774j;
    }

    @Nullable
    public a<?, Float> i() {
        return this.f16777m;
    }

    public void j(float f10) {
        a<Integer, Integer> aVar = this.f16774j;
        if (aVar != null) {
            aVar.l(f10);
        }
        a<?, Float> aVar2 = this.f16777m;
        if (aVar2 != null) {
            aVar2.l(f10);
        }
        a<?, Float> aVar3 = this.f16778n;
        if (aVar3 != null) {
            aVar3.l(f10);
        }
        a<PointF, PointF> aVar4 = this.f16770f;
        if (aVar4 != null) {
            aVar4.l(f10);
        }
        a<?, PointF> aVar5 = this.f16771g;
        if (aVar5 != null) {
            aVar5.l(f10);
        }
        a<k, k> aVar6 = this.f16772h;
        if (aVar6 != null) {
            aVar6.l(f10);
        }
        a<Float, Float> aVar7 = this.f16773i;
        if (aVar7 != null) {
            aVar7.l(f10);
        }
        c cVar = this.f16775k;
        if (cVar != null) {
            cVar.l(f10);
        }
        c cVar2 = this.f16776l;
        if (cVar2 != null) {
            cVar2.l(f10);
        }
    }
}
