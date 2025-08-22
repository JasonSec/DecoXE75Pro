package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class x6 {

    /* renamed from: k  reason: collision with root package name */
    public static final x6 f23581k = a(50.0d);

    /* renamed from: a  reason: collision with root package name */
    private final double f23582a;

    /* renamed from: b  reason: collision with root package name */
    private final double f23583b;

    /* renamed from: c  reason: collision with root package name */
    private final double f23584c;

    /* renamed from: d  reason: collision with root package name */
    private final double f23585d;

    /* renamed from: e  reason: collision with root package name */
    private final double f23586e;

    /* renamed from: f  reason: collision with root package name */
    private final double f23587f;

    /* renamed from: g  reason: collision with root package name */
    private final double[] f23588g;

    /* renamed from: h  reason: collision with root package name */
    private final double f23589h;

    /* renamed from: i  reason: collision with root package name */
    private final double f23590i;

    /* renamed from: j  reason: collision with root package name */
    private final double f23591j;

    private x6(double d10, double d11, double d12, double d13, double d14, double d15, double[] dArr, double d16, double d17, double d18) {
        this.f23587f = d10;
        this.f23582a = d11;
        this.f23583b = d12;
        this.f23584c = d13;
        this.f23585d = d14;
        this.f23586e = d15;
        this.f23588g = dArr;
        this.f23589h = d16;
        this.f23590i = d17;
        this.f23591j = d18;
    }

    public static x6 a(double d10) {
        return l(c.r(), (c.t(50.0d) * 63.66197723675813d) / 100.0d, d10, 2.0d, false);
    }

    public static x6 l(double[] dArr, double d10, double d11, double d12, boolean z10) {
        double d13 = d10;
        double max = Math.max(0.1d, d11);
        double[][] dArr2 = b.f23464k;
        double d14 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d15 = dArr[1];
        double d16 = dArr[2];
        double d17 = (dArr3[0] * d14) + (dArr3[1] * d15) + (dArr3[2] * d16);
        double[] dArr4 = dArr2[1];
        double d18 = (dArr4[0] * d14) + (dArr4[1] * d15) + (dArr4[2] * d16);
        double[] dArr5 = dArr2[2];
        double d19 = (d14 * dArr5[0]) + (d15 * dArr5[1]) + (d16 * dArr5[2]);
        double d20 = (d12 / 10.0d) + 0.8d;
        double d21 = d20 >= 0.9d ? b6.d(0.59d, 0.69d, (d20 - 0.9d) * 10.0d) : b6.d(0.525d, 0.59d, (d20 - 0.8d) * 10.0d);
        double a10 = b6.a(0.0d, 1.0d, z10 ? 1.0d : (1.0d - (Math.exp(((-d13) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d20);
        double[] dArr6 = {(((100.0d / d17) * a10) + 1.0d) - a10, (((100.0d / d18) * a10) + 1.0d) - a10, (((100.0d / d19) * a10) + 1.0d) - a10};
        double d22 = 5.0d * d13;
        double d23 = 1.0d / (d22 + 1.0d);
        double d24 = d23 * d23 * d23 * d23;
        double d25 = 1.0d - d24;
        double cbrt = (d24 * d13) + (0.1d * d25 * d25 * Math.cbrt(d22));
        double t10 = c.t(max) / dArr[1];
        double d26 = t10;
        double sqrt = Math.sqrt(t10) + 1.48d;
        double pow = 0.725d / Math.pow(t10, 0.2d);
        double d27 = pow;
        double d28 = pow;
        double pow2 = Math.pow(((dArr6[2] * cbrt) * d19) / 100.0d, 0.42d);
        double[] dArr7 = {Math.pow(((dArr6[0] * cbrt) * d17) / 100.0d, 0.42d), Math.pow(((dArr6[1] * cbrt) * d18) / 100.0d, 0.42d), pow2};
        double d29 = dArr7[0];
        double d30 = (d29 * 400.0d) / (d29 + 27.13d);
        double d31 = dArr7[1];
        return new x6(d26, ((d30 * 2.0d) + ((d31 * 400.0d) / (d31 + 27.13d)) + (((400.0d * pow2) / (pow2 + 27.13d)) * 0.05d)) * pow, d27, d28, d21, d20, dArr6, cbrt, Math.pow(cbrt, 0.25d), sqrt);
    }

    public double b() {
        return this.f23582a;
    }

    /* access modifiers changed from: package-private */
    public double c() {
        return this.f23585d;
    }

    /* access modifiers changed from: package-private */
    public double d() {
        return this.f23589h;
    }

    public double e() {
        return this.f23590i;
    }

    public double f() {
        return this.f23587f;
    }

    public double g() {
        return this.f23583b;
    }

    /* access modifiers changed from: package-private */
    public double h() {
        return this.f23586e;
    }

    /* access modifiers changed from: package-private */
    public double i() {
        return this.f23584c;
    }

    public double[] j() {
        return this.f23588g;
    }

    /* access modifiers changed from: package-private */
    public double k() {
        return this.f23591j;
    }
}
