package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.d;
import com.airbnb.lottie.utils.i;
import com.airbnb.lottie.value.j;
import java.util.List;

public class o implements n, a.b, k {

    /* renamed from: o  reason: collision with root package name */
    private static final float f16678o = 0.47829f;

    /* renamed from: p  reason: collision with root package name */
    private static final float f16679p = 0.25f;

    /* renamed from: a  reason: collision with root package name */
    private final Path f16680a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final String f16681b;

    /* renamed from: c  reason: collision with root package name */
    private final LottieDrawable f16682c;

    /* renamed from: d  reason: collision with root package name */
    private final PolystarShape.Type f16683d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f16684e;

    /* renamed from: f  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f16685f;

    /* renamed from: g  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, PointF> f16686g;

    /* renamed from: h  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f16687h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f16688i;

    /* renamed from: j  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f16689j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f16690k;

    /* renamed from: l  reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f16691l;

    /* renamed from: m  reason: collision with root package name */
    private b f16692m = new b();

    /* renamed from: n  reason: collision with root package name */
    private boolean f16693n;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16694a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.airbnb.lottie.model.content.PolystarShape$Type[] r0 = com.airbnb.lottie.model.content.PolystarShape.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f16694a = r0
                com.airbnb.lottie.model.content.PolystarShape$Type r1 = com.airbnb.lottie.model.content.PolystarShape.Type.STAR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f16694a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.airbnb.lottie.model.content.PolystarShape$Type r1 = com.airbnb.lottie.model.content.PolystarShape.Type.POLYGON     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.content.o.a.<clinit>():void");
        }
    }

    public o(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, PolystarShape polystarShape) {
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2;
        this.f16682c = lottieDrawable;
        this.f16681b = polystarShape.d();
        PolystarShape.Type j10 = polystarShape.j();
        this.f16683d = j10;
        this.f16684e = polystarShape.k();
        com.airbnb.lottie.animation.keyframe.a<Float, Float> a10 = polystarShape.g().a();
        this.f16685f = a10;
        com.airbnb.lottie.animation.keyframe.a<PointF, PointF> a11 = polystarShape.h().a();
        this.f16686g = a11;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> a12 = polystarShape.i().a();
        this.f16687h = a12;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> a13 = polystarShape.e().a();
        this.f16689j = a13;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> a14 = polystarShape.f().a();
        this.f16691l = a14;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (j10 == type) {
            this.f16688i = polystarShape.b().a();
            aVar2 = polystarShape.c().a();
        } else {
            aVar2 = null;
            this.f16688i = null;
        }
        this.f16690k = aVar2;
        aVar.i(a10);
        aVar.i(a11);
        aVar.i(a12);
        aVar.i(a13);
        aVar.i(a14);
        if (j10 == type) {
            aVar.i(this.f16688i);
            aVar.i(this.f16690k);
        }
        a10.a(this);
        a11.a(this);
        a12.a(this);
        a13.a(this);
        a14.a(this);
        if (j10 == type) {
            this.f16688i.a(this);
            this.f16690k.a(this);
        }
    }

    private void f() {
        double d10;
        double d11;
        double d12;
        int i10;
        int floor = (int) Math.floor((double) this.f16685f.h().floatValue());
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar = this.f16687h;
        double radians = Math.toRadians((aVar == null ? 0.0d : (double) aVar.h().floatValue()) - 90.0d);
        double d13 = (double) floor;
        float floatValue = this.f16691l.h().floatValue() / 100.0f;
        float floatValue2 = this.f16689j.h().floatValue();
        double d14 = (double) floatValue2;
        float cos = (float) (Math.cos(radians) * d14);
        float sin = (float) (Math.sin(radians) * d14);
        this.f16680a.moveTo(cos, sin);
        double d15 = (double) ((float) (6.283185307179586d / d13));
        double d16 = radians + d15;
        double ceil = Math.ceil(d13);
        int i11 = 0;
        while (((double) i11) < ceil) {
            float cos2 = (float) (Math.cos(d16) * d14);
            double d17 = ceil;
            float sin2 = (float) (d14 * Math.sin(d16));
            if (floatValue != 0.0f) {
                d12 = d14;
                i10 = i11;
                d11 = d16;
                double atan2 = (double) ((float) (Math.atan2((double) sin, (double) cos) - 1.5707963267948966d));
                float cos3 = (float) Math.cos(atan2);
                d10 = d15;
                double atan22 = (double) ((float) (Math.atan2((double) sin2, (double) cos2) - 1.5707963267948966d));
                float f10 = floatValue2 * floatValue * 0.25f;
                this.f16680a.cubicTo(cos - (cos3 * f10), sin - (((float) Math.sin(atan2)) * f10), cos2 + (((float) Math.cos(atan22)) * f10), sin2 + (f10 * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                i10 = i11;
                d11 = d16;
                d12 = d14;
                d10 = d15;
                this.f16680a.lineTo(cos2, sin2);
            }
            d16 = d11 + d10;
            i11 = i10 + 1;
            sin = sin2;
            cos = cos2;
            ceil = d17;
            d14 = d12;
            d15 = d10;
        }
        PointF h10 = this.f16686g.h();
        this.f16680a.offset(h10.x, h10.y);
        this.f16680a.close();
    }

    private void h() {
        int i10;
        float f10;
        float f11;
        float f12;
        float f13;
        double d10;
        float f14;
        float f15;
        double d11;
        float f16;
        double d12;
        float f17;
        float f18;
        float floatValue = this.f16685f.h().floatValue();
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar = this.f16687h;
        double radians = Math.toRadians((aVar == null ? 0.0d : (double) aVar.h().floatValue()) - 90.0d);
        double d13 = (double) floatValue;
        float f19 = (float) (6.283185307179586d / d13);
        float f20 = f19 / 2.0f;
        float f21 = floatValue - ((float) ((int) floatValue));
        int i11 = (f21 > 0.0f ? 1 : (f21 == 0.0f ? 0 : -1));
        if (i11 != 0) {
            radians += (double) ((1.0f - f21) * f20);
        }
        float floatValue2 = this.f16689j.h().floatValue();
        float floatValue3 = this.f16688i.h().floatValue();
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar2 = this.f16690k;
        float floatValue4 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar3 = this.f16691l;
        float floatValue5 = aVar3 != null ? aVar3.h().floatValue() / 100.0f : 0.0f;
        if (i11 != 0) {
            f10 = ((floatValue2 - floatValue3) * f21) + floatValue3;
            i10 = i11;
            double d14 = (double) f10;
            float f22 = f20;
            float cos = (float) (d14 * Math.cos(radians));
            f12 = (float) (d14 * Math.sin(radians));
            this.f16680a.moveTo(cos, f12);
            d10 = radians + ((double) ((f19 * f21) / 2.0f));
            f11 = cos;
            f13 = f22;
        } else {
            float f23 = f20;
            i10 = i11;
            double d15 = (double) floatValue2;
            float cos2 = (float) (Math.cos(radians) * d15);
            float sin = (float) (d15 * Math.sin(radians));
            this.f16680a.moveTo(cos2, sin);
            f11 = cos2;
            f13 = f23;
            d10 = radians + ((double) f13);
            f12 = sin;
            f10 = 0.0f;
        }
        double ceil = Math.ceil(d13) * 2.0d;
        int i12 = 0;
        float f24 = f13;
        float f25 = f11;
        float f26 = floatValue2;
        float f27 = floatValue3;
        boolean z10 = false;
        while (true) {
            double d16 = (double) i12;
            if (d16 < ceil) {
                float f28 = z10 ? f26 : f27;
                int i13 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
                if (i13 == 0 || d16 != ceil - 2.0d) {
                    f14 = f19;
                    f15 = f24;
                } else {
                    f14 = f19;
                    f15 = (f19 * f21) / 2.0f;
                }
                if (i13 == 0 || d16 != ceil - 1.0d) {
                    d11 = d16;
                    f16 = f10;
                    f10 = f28;
                } else {
                    d11 = d16;
                    f16 = f10;
                }
                double d17 = (double) f10;
                double d18 = ceil;
                float cos3 = (float) (d17 * Math.cos(d10));
                float sin2 = (float) (d17 * Math.sin(d10));
                if (floatValue4 == 0.0f && floatValue5 == 0.0f) {
                    this.f16680a.lineTo(cos3, sin2);
                    d12 = d10;
                    f17 = floatValue4;
                    f18 = floatValue5;
                } else {
                    f17 = floatValue4;
                    double atan2 = (double) ((float) (Math.atan2((double) f12, (double) f25) - 1.5707963267948966d));
                    float cos4 = (float) Math.cos(atan2);
                    float sin3 = (float) Math.sin(atan2);
                    f18 = floatValue5;
                    d12 = d10;
                    double atan22 = (double) ((float) (Math.atan2((double) sin2, (double) cos3) - 1.5707963267948966d));
                    float cos5 = (float) Math.cos(atan22);
                    float sin4 = (float) Math.sin(atan22);
                    float f29 = z10 ? f17 : f18;
                    float f30 = z10 ? f18 : f17;
                    float f31 = z10 ? f27 : f26;
                    float f32 = z10 ? f26 : f27;
                    float f33 = f31 * f29 * f16678o;
                    float f34 = cos4 * f33;
                    float f35 = f33 * sin3;
                    float f36 = f32 * f30 * f16678o;
                    float f37 = cos5 * f36;
                    float f38 = f36 * sin4;
                    if (i10 != 0) {
                        if (i12 == 0) {
                            f34 *= f21;
                            f35 *= f21;
                        } else if (d11 == d18 - 1.0d) {
                            f37 *= f21;
                            f38 *= f21;
                        }
                    }
                    this.f16680a.cubicTo(f25 - f34, f12 - f35, cos3 + f37, sin2 + f38, cos3, sin2);
                }
                d10 = d12 + ((double) f15);
                z10 = !z10;
                i12++;
                f25 = cos3;
                f12 = sin2;
                floatValue5 = f18;
                floatValue4 = f17;
                f10 = f16;
                f19 = f14;
                ceil = d18;
            } else {
                PointF h10 = this.f16686g.h();
                this.f16680a.offset(h10.x, h10.y);
                this.f16680a.close();
                return;
            }
        }
    }

    private void i() {
        this.f16693n = false;
        this.f16682c.invalidateSelf();
    }

    public void a() {
        i();
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof t) {
                t tVar = (t) cVar;
                if (tVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f16692m.a(tVar);
                    tVar.c(this);
                }
            }
        }
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        com.airbnb.lottie.animation.keyframe.a aVar;
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar2;
        if (t10 == l.f16853s) {
            aVar = this.f16685f;
        } else if (t10 == l.f16854t) {
            aVar = this.f16687h;
        } else if (t10 == l.f16844j) {
            aVar = this.f16686g;
        } else {
            if (t10 != l.f16855u || (aVar2 = this.f16688i) == null) {
                if (t10 == l.f16856v) {
                    aVar = this.f16689j;
                } else if (t10 != l.f16857w || (aVar2 = this.f16690k) == null) {
                    if (t10 == l.f16858x) {
                        aVar = this.f16691l;
                    } else {
                        return;
                    }
                }
            }
            aVar2.m(jVar);
            return;
        }
        aVar.m(jVar);
    }

    public void d(d dVar, int i10, List<d> list, d dVar2) {
        i.l(dVar, i10, list, dVar2, this);
    }

    public String getName() {
        return this.f16681b;
    }

    public Path getPath() {
        if (this.f16693n) {
            return this.f16680a;
        }
        this.f16680a.reset();
        if (!this.f16684e) {
            int i10 = a.f16694a[this.f16683d.ordinal()];
            if (i10 == 1) {
                h();
            } else if (i10 == 2) {
                f();
            }
            this.f16680a.close();
            this.f16692m.b(this.f16680a);
        }
        this.f16693n = true;
        return this.f16680a;
    }
}
