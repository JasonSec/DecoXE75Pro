package androidx.core.content.res;

import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.q1;

class a {

    /* renamed from: j  reason: collision with root package name */
    private static final float f8777j = 0.2f;

    /* renamed from: k  reason: collision with root package name */
    private static final float f8778k = 1.0f;

    /* renamed from: l  reason: collision with root package name */
    private static final float f8779l = 0.4f;

    /* renamed from: m  reason: collision with root package name */
    private static final float f8780m = 0.01f;

    /* renamed from: a  reason: collision with root package name */
    private final float f8781a;

    /* renamed from: b  reason: collision with root package name */
    private final float f8782b;

    /* renamed from: c  reason: collision with root package name */
    private final float f8783c;

    /* renamed from: d  reason: collision with root package name */
    private final float f8784d;

    /* renamed from: e  reason: collision with root package name */
    private final float f8785e;

    /* renamed from: f  reason: collision with root package name */
    private final float f8786f;

    /* renamed from: g  reason: collision with root package name */
    private final float f8787g;

    /* renamed from: h  reason: collision with root package name */
    private final float f8788h;

    /* renamed from: i  reason: collision with root package name */
    private final float f8789i;

    a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f8781a = f10;
        this.f8782b = f11;
        this.f8783c = f12;
        this.f8784d = f13;
        this.f8785e = f14;
        this.f8786f = f15;
        this.f8787g = f16;
        this.f8788h = f17;
        this.f8789i = f18;
    }

    @Nullable
    private static a b(@FloatRange(from = 0.0d, to = 360.0d) float f10, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f11, @FloatRange(from = 0.0d, to = 100.0d) float f12) {
        float f13 = 100.0f;
        float f14 = 1000.0f;
        float f15 = 0.0f;
        a aVar = null;
        float f16 = 1000.0f;
        while (Math.abs(f15 - f13) > f8780m) {
            float f17 = ((f13 - f15) / 2.0f) + f15;
            int s10 = e(f17, f11, f10).s();
            float b10 = b.b(s10);
            float abs = Math.abs(f12 - b10);
            if (abs < 0.2f) {
                a c10 = c(s10);
                float a10 = c10.a(e(c10.k(), c10.i(), f10));
                if (a10 <= 1.0f) {
                    aVar = c10;
                    f14 = abs;
                    f16 = a10;
                }
            }
            if (f14 == 0.0f && f16 == 0.0f) {
                break;
            } else if (b10 < f12) {
                f15 = f17;
            } else {
                f13 = f17;
            }
        }
        return aVar;
    }

    @NonNull
    static a c(@ColorInt int i10) {
        return d(i10, r.f8824k);
    }

    @NonNull
    static a d(@ColorInt int i10, @NonNull r rVar) {
        float[] f10 = b.f(i10);
        float[][] fArr = b.f8790a;
        float f11 = f10[0];
        float[] fArr2 = fArr[0];
        float f12 = f10[1];
        float f13 = f10[2];
        float f14 = (fArr2[0] * f11) + (fArr2[1] * f12) + (fArr2[2] * f13);
        float[] fArr3 = fArr[1];
        float f15 = (fArr3[0] * f11) + (fArr3[1] * f12) + (fArr3[2] * f13);
        float[] fArr4 = fArr[2];
        float f16 = (f11 * fArr4[0]) + (f12 * fArr4[1]) + (f13 * fArr4[2]);
        float f17 = rVar.i()[0] * f14;
        float f18 = rVar.i()[1] * f15;
        float f19 = rVar.i()[2] * f16;
        float pow = (float) Math.pow(((double) (rVar.c() * Math.abs(f17))) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow(((double) (rVar.c() * Math.abs(f18))) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow(((double) (rVar.c() * Math.abs(f19))) / 100.0d, 0.42d);
        float signum = ((Math.signum(f17) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f18) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f19) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d10 = (double) signum3;
        float f20 = ((float) (((((double) signum) * 11.0d) + (((double) signum2) * -12.0d)) + d10)) / 11.0f;
        float f21 = ((float) (((double) (signum + signum2)) - (d10 * 2.0d))) / 9.0f;
        float f22 = signum2 * 20.0f;
        float f23 = (((signum * 20.0f) + f22) + (21.0f * signum3)) / 20.0f;
        float f24 = (((signum * 40.0f) + f22) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2((double) f21, (double) f20)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f25 = atan2;
        float f26 = (3.1415927f * f25) / 180.0f;
        float pow4 = ((float) Math.pow((double) ((f24 * rVar.f()) / rVar.a()), (double) (rVar.b() * rVar.j()))) * 100.0f;
        float d11 = rVar.d() * (4.0f / rVar.b()) * ((float) Math.sqrt((double) (pow4 / 100.0f))) * (rVar.a() + 4.0f);
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, (double) rVar.e()), 0.73d)) * ((float) Math.pow((double) ((((((((float) (Math.cos(((((double) (((double) f25) < 20.14d ? 360.0f + f25 : f25)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * rVar.g()) * rVar.h()) * ((float) Math.sqrt((double) ((f20 * f20) + (f21 * f21))))) / (f23 + 0.305f)), 0.9d));
        float sqrt = pow5 * ((float) Math.sqrt(((double) pow4) / 100.0d));
        float d12 = sqrt * rVar.d();
        float sqrt2 = ((float) Math.sqrt((double) ((pow5 * rVar.b()) / (rVar.a() + 4.0f)))) * 50.0f;
        float f27 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((double) ((0.0228f * d12) + 1.0f))) * 43.85965f;
        double d13 = (double) f26;
        return new a(f25, sqrt, pow4, d11, d12, sqrt2, f27, log * ((float) Math.cos(d13)), log * ((float) Math.sin(d13)));
    }

    @NonNull
    private static a e(@FloatRange(from = 0.0d, to = 100.0d) float f10, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f11, @FloatRange(from = 0.0d, to = 360.0d) float f12) {
        return f(f10, f11, f12, r.f8824k);
    }

    @NonNull
    private static a f(@FloatRange(from = 0.0d, to = 100.0d) float f10, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f11, @FloatRange(from = 0.0d, to = 360.0d) float f12, r rVar) {
        float f13 = f10;
        double d10 = ((double) f13) / 100.0d;
        float b10 = (4.0f / rVar.b()) * ((float) Math.sqrt(d10)) * (rVar.a() + 4.0f) * rVar.d();
        float d11 = f11 * rVar.d();
        float sqrt = ((float) Math.sqrt((double) (((f11 / ((float) Math.sqrt(d10))) * rVar.b()) / (rVar.a() + 4.0f)))) * 50.0f;
        float f14 = (1.7f * f13) / ((0.007f * f13) + 1.0f);
        float log = ((float) Math.log((((double) d11) * 0.0228d) + 1.0d)) * 43.85965f;
        double d12 = (double) ((3.1415927f * f12) / 180.0f);
        return new a(f12, f11, f13, b10, d11, sqrt, f14, log * ((float) Math.cos(d12)), log * ((float) Math.sin(d12)));
    }

    static int p(@FloatRange(from = 0.0d, to = 360.0d) float f10, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f11, @FloatRange(from = 0.0d, to = 100.0d) float f12) {
        return q(f10, f11, f12, r.f8824k);
    }

    @ColorInt
    static int q(@FloatRange(from = 0.0d, to = 360.0d) float f10, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f11, @FloatRange(from = 0.0d, to = 100.0d) float f12, @NonNull r rVar) {
        if (((double) f11) < 1.0d || ((double) Math.round(f12)) <= 0.0d || ((double) Math.round(f12)) >= 100.0d) {
            return b.a(f12);
        }
        float min = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
        a aVar = null;
        boolean z10 = true;
        float f13 = 0.0f;
        float f14 = f11;
        while (Math.abs(f13 - f11) >= 0.4f) {
            a b10 = b(min, f14, f12);
            if (!z10) {
                if (b10 == null) {
                    f11 = f14;
                } else {
                    f13 = f14;
                    aVar = b10;
                }
                f14 = ((f11 - f13) / 2.0f) + f13;
            } else if (b10 != null) {
                return b10.r(rVar);
            } else {
                f14 = ((f11 - f13) / 2.0f) + f13;
                z10 = false;
            }
        }
        return aVar == null ? b.a(f12) : aVar.r(rVar);
    }

    /* access modifiers changed from: package-private */
    public float a(@NonNull a aVar) {
        float l10 = l() - aVar.l();
        float g10 = g() - aVar.g();
        float h10 = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((double) ((l10 * l10) + (g10 * g10) + (h10 * h10))), 0.63d) * 1.41d);
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = Double.NEGATIVE_INFINITY, fromInclusive = false, to = Double.POSITIVE_INFINITY, toInclusive = false)
    public float g() {
        return this.f8788h;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = Double.NEGATIVE_INFINITY, fromInclusive = false, to = Double.POSITIVE_INFINITY, toInclusive = false)
    public float h() {
        return this.f8789i;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false)
    public float i() {
        return this.f8782b;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = 360.0d, toInclusive = false)
    public float j() {
        return this.f8781a;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = 100.0d)
    public float k() {
        return this.f8783c;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = 100.0d)
    public float l() {
        return this.f8787g;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false)
    public float m() {
        return this.f8785e;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false)
    public float n() {
        return this.f8784d;
    }

    /* access modifiers changed from: package-private */
    @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false)
    public float o() {
        return this.f8786f;
    }

    /* access modifiers changed from: package-private */
    @ColorInt
    public int r(@NonNull r rVar) {
        float pow = (float) Math.pow(((double) ((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(((double) k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, (double) rVar.e()), 0.73d), 1.1111111111111112d);
        double j10 = (double) ((j() * 3.1415927f) / 180.0f);
        float a10 = rVar.a() * ((float) Math.pow(((double) k()) / 100.0d, (1.0d / ((double) rVar.b())) / ((double) rVar.j())));
        float cos = ((float) (Math.cos(2.0d + j10) + 3.8d)) * 0.25f * 3846.1538f * rVar.g() * rVar.h();
        float f10 = a10 / rVar.f();
        float sin = (float) Math.sin(j10);
        float cos2 = (float) Math.cos(j10);
        float f11 = (((0.305f + f10) * 23.0f) * pow) / (((cos * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f12 = cos2 * f11;
        float f13 = f11 * sin;
        float f14 = f10 * 460.0f;
        float f15 = (((451.0f * f12) + f14) + (288.0f * f13)) / 1403.0f;
        float f16 = ((f14 - (891.0f * f12)) - (261.0f * f13)) / 1403.0f;
        float f17 = ((f14 - (f12 * 220.0f)) - (f13 * 6300.0f)) / 1403.0f;
        float signum = Math.signum(f15) * (100.0f / rVar.c()) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f15)) * 27.13d) / (400.0d - ((double) Math.abs(f15))))), 2.380952380952381d));
        float signum2 = Math.signum(f16) * (100.0f / rVar.c()) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f16)) * 27.13d) / (400.0d - ((double) Math.abs(f16))))), 2.380952380952381d));
        float signum3 = Math.signum(f17) * (100.0f / rVar.c()) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f17)) * 27.13d) / (400.0d - ((double) Math.abs(f17))))), 2.380952380952381d));
        float f18 = signum / rVar.i()[0];
        float f19 = signum2 / rVar.i()[1];
        float f20 = signum3 / rVar.i()[2];
        float[][] fArr = b.f8791b;
        float[] fArr2 = fArr[0];
        float f21 = (fArr2[0] * f18) + (fArr2[1] * f19) + (fArr2[2] * f20);
        float[] fArr3 = fArr[1];
        float[] fArr4 = fArr[2];
        return q1.g((double) f21, (double) ((fArr3[0] * f18) + (fArr3[1] * f19) + (fArr3[2] * f20)), (double) ((f18 * fArr4[0]) + (f19 * fArr4[1]) + (f20 * fArr4[2])));
    }

    /* access modifiers changed from: package-private */
    @ColorInt
    public int s() {
        return r(r.f8824k);
    }
}
