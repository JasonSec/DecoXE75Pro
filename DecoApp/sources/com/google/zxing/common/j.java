package com.google.zxing.common;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final float f27024a;

    /* renamed from: b  reason: collision with root package name */
    private final float f27025b;

    /* renamed from: c  reason: collision with root package name */
    private final float f27026c;

    /* renamed from: d  reason: collision with root package name */
    private final float f27027d;

    /* renamed from: e  reason: collision with root package name */
    private final float f27028e;

    /* renamed from: f  reason: collision with root package name */
    private final float f27029f;

    /* renamed from: g  reason: collision with root package name */
    private final float f27030g;

    /* renamed from: h  reason: collision with root package name */
    private final float f27031h;

    /* renamed from: i  reason: collision with root package name */
    private final float f27032i;

    private j(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f27024a = f10;
        this.f27025b = f13;
        this.f27026c = f16;
        this.f27027d = f11;
        this.f27028e = f14;
        this.f27029f = f17;
        this.f27030g = f12;
        this.f27031h = f15;
        this.f27032i = f18;
    }

    public static j b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) {
        return d(f18, f19, f20, f21, f22, f23, f24, f25).e(c(f10, f11, f12, f13, f14, f15, f16, f17));
    }

    public static j c(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return d(f10, f11, f12, f13, f14, f15, f16, f17).a();
    }

    public static j d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = ((f10 - f12) + f14) - f16;
        float f19 = ((f11 - f13) + f15) - f17;
        if (f18 == 0.0f && f19 == 0.0f) {
            return new j(f12 - f10, f14 - f12, f10, f13 - f11, f15 - f13, f11, 0.0f, 0.0f, 1.0f);
        }
        float f20 = f12 - f14;
        float f21 = f16 - f14;
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = (f20 * f23) - (f21 * f22);
        float f25 = ((f23 * f18) - (f21 * f19)) / f24;
        float f26 = ((f20 * f19) - (f18 * f22)) / f24;
        return new j((f25 * f12) + (f12 - f10), (f26 * f16) + (f16 - f10), f10, (f13 - f11) + (f25 * f13), (f17 - f11) + (f26 * f17), f11, f25, f26, 1.0f);
    }

    /* access modifiers changed from: package-private */
    public j a() {
        float f10 = this.f27028e;
        float f11 = this.f27032i;
        float f12 = this.f27029f;
        float f13 = this.f27031h;
        float f14 = (f10 * f11) - (f12 * f13);
        float f15 = this.f27030g;
        float f16 = this.f27027d;
        float f17 = (f12 * f15) - (f16 * f11);
        float f18 = (f16 * f13) - (f10 * f15);
        float f19 = this.f27026c;
        float f20 = this.f27025b;
        float f21 = (f19 * f13) - (f20 * f11);
        float f22 = this.f27024a;
        return new j(f14, f17, f18, f21, (f11 * f22) - (f19 * f15), (f15 * f20) - (f13 * f22), (f20 * f12) - (f19 * f10), (f19 * f16) - (f12 * f22), (f22 * f10) - (f20 * f16));
    }

    /* access modifiers changed from: package-private */
    public j e(j jVar) {
        j jVar2 = jVar;
        float f10 = this.f27024a;
        float f11 = jVar2.f27024a;
        float f12 = this.f27027d;
        float f13 = jVar2.f27025b;
        float f14 = this.f27030g;
        float f15 = jVar2.f27026c;
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = jVar2.f27027d;
        float f18 = jVar2.f27028e;
        float f19 = jVar2.f27029f;
        float f20 = (f10 * f17) + (f12 * f18) + (f14 * f19);
        float f21 = jVar2.f27030g;
        float f22 = jVar2.f27031h;
        float f23 = jVar2.f27032i;
        float f24 = (f10 * f21) + (f12 * f22) + (f14 * f23);
        float f25 = this.f27025b;
        float f26 = f24;
        float f27 = this.f27028e;
        float f28 = f20;
        float f29 = this.f27031h;
        float f30 = (f25 * f11) + (f27 * f13) + (f29 * f15);
        float f31 = (f29 * f23) + (f25 * f21) + (f27 * f22);
        float f32 = this.f27026c;
        float f33 = this.f27029f;
        float f34 = (f11 * f32) + (f13 * f33);
        float f35 = this.f27032i;
        float f36 = (f32 * f21) + (f33 * f22) + (f35 * f23);
        return new j(f16, f28, f26, f30, (f25 * f17) + (f27 * f18) + (f29 * f19), f31, (f15 * f35) + f34, (f17 * f32) + (f18 * f33) + (f19 * f35), f36);
    }

    public void f(float[] fArr) {
        float[] fArr2 = fArr;
        int length = fArr2.length;
        float f10 = this.f27024a;
        float f11 = this.f27025b;
        float f12 = this.f27026c;
        float f13 = this.f27027d;
        float f14 = this.f27028e;
        float f15 = this.f27029f;
        float f16 = this.f27030g;
        float f17 = this.f27031h;
        float f18 = this.f27032i;
        for (int i10 = 0; i10 < length; i10 += 2) {
            float f19 = fArr2[i10];
            int i11 = i10 + 1;
            float f20 = fArr2[i11];
            float f21 = (f12 * f19) + (f15 * f20) + f18;
            fArr2[i10] = (((f10 * f19) + (f13 * f20)) + f16) / f21;
            fArr2[i11] = (((f19 * f11) + (f20 * f14)) + f17) / f21;
        }
    }

    public void g(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            float f10 = fArr[i10];
            float f11 = fArr2[i10];
            float f12 = (this.f27026c * f10) + (this.f27029f * f11) + this.f27032i;
            fArr[i10] = (((this.f27024a * f10) + (this.f27027d * f11)) + this.f27030g) / f12;
            fArr2[i10] = (((this.f27025b * f10) + (this.f27028e * f11)) + this.f27031h) / f12;
        }
    }
}
