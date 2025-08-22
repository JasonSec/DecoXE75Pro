package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {

    /* renamed from: k  reason: collision with root package name */
    static final double[][] f23464k = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};

    /* renamed from: l  reason: collision with root package name */
    static final double[][] f23465l = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};

    /* renamed from: a  reason: collision with root package name */
    private final double f23466a;

    /* renamed from: b  reason: collision with root package name */
    private final double f23467b;

    /* renamed from: c  reason: collision with root package name */
    private final double f23468c;

    /* renamed from: d  reason: collision with root package name */
    private final double f23469d;

    /* renamed from: e  reason: collision with root package name */
    private final double f23470e;

    /* renamed from: f  reason: collision with root package name */
    private final double f23471f;

    /* renamed from: g  reason: collision with root package name */
    private final double f23472g;

    /* renamed from: h  reason: collision with root package name */
    private final double f23473h;

    /* renamed from: i  reason: collision with root package name */
    private final double f23474i;

    /* renamed from: j  reason: collision with root package name */
    private final double[] f23475j = {0.0d, 0.0d, 0.0d};

    private b(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
        this.f23466a = d10;
        this.f23467b = d11;
        this.f23468c = d12;
        this.f23469d = d13;
        this.f23470e = d14;
        this.f23471f = d15;
        this.f23472g = d16;
        this.f23473h = d17;
        this.f23474i = d18;
    }

    public static b b(int i10) {
        return c(i10, x6.f23581k);
    }

    static b c(int i10, x6 x6Var) {
        int i11 = i10;
        double n10 = c.n((16711680 & i11) >> 16);
        double n11 = c.n((65280 & i11) >> 8);
        double n12 = c.n(i11 & 255);
        return h((0.41233895d * n10) + (0.35762064d * n11) + (0.18051042d * n12), (0.2126d * n10) + (0.7152d * n11) + (0.0722d * n12), (n10 * 0.01932141d) + (n11 * 0.11916382d) + (n12 * 0.95034478d), x6Var);
    }

    static b d(double d10, double d11, double d12) {
        return e(d10, d11, d12, x6.f23581k);
    }

    private static b e(double d10, double d11, double d12, x6 x6Var) {
        double d13 = d11;
        double d14 = d12;
        double d15 = d10 / 100.0d;
        double c10 = (4.0d / x6Var.c()) * Math.sqrt(d15) * (x6Var.b() + 4.0d) * x6Var.e();
        double e10 = d11 * x6Var.e();
        double radians = Math.toRadians(d12);
        double d16 = (1.7000000000000002d * d10) / ((0.007d * d10) + 1.0d);
        double log1p = 43.859649122807014d * Math.log1p(e10 * 0.0228d);
        return new b(d14, d13, d10, c10, e10, Math.sqrt(((d11 / Math.sqrt(d15)) * x6Var.c()) / (x6Var.b() + 4.0d)) * 50.0d, d16, Math.cos(radians) * log1p, Math.sin(radians) * log1p);
    }

    public static b f(double d10, double d11, double d12) {
        return g(d10, d11, d12, x6.f23581k);
    }

    public static b g(double d10, double d11, double d12, x6 x6Var) {
        double expm1 = (Math.expm1(Math.hypot(d11, d12) * 0.0228d) / 0.0228d) / x6Var.e();
        double d13 = d11;
        double atan2 = Math.atan2(d12, d11) * 57.29577951308232d;
        if (atan2 < 0.0d) {
            atan2 += 360.0d;
        }
        return e(d10 / (1.0d - ((d10 - 100.0d) * 0.007d)), expm1, atan2, x6Var);
    }

    static b h(double d10, double d11, double d12, x6 x6Var) {
        double[][] dArr = f23464k;
        double[] dArr2 = dArr[0];
        double d13 = (dArr2[0] * d10) + (dArr2[1] * d11) + (dArr2[2] * d12);
        double[] dArr3 = dArr[1];
        double d14 = (dArr3[0] * d10) + (dArr3[1] * d11) + (dArr3[2] * d12);
        double[] dArr4 = dArr[2];
        double d15 = x6Var.j()[0] * d13;
        double d16 = x6Var.j()[1] * d14;
        double d17 = x6Var.j()[2] * ((dArr4[0] * d10) + (dArr4[1] * d11) + (dArr4[2] * d12));
        double pow = Math.pow((x6Var.d() * Math.abs(d15)) / 100.0d, 0.42d);
        double pow2 = Math.pow((x6Var.d() * Math.abs(d16)) / 100.0d, 0.42d);
        double d18 = d17;
        double pow3 = Math.pow((x6Var.d() * Math.abs(d17)) / 100.0d, 0.42d);
        double signum = ((Math.signum(d15) * 400.0d) * pow) / (pow + 27.13d);
        double signum2 = ((Math.signum(d16) * 400.0d) * pow2) / (pow2 + 27.13d);
        double signum3 = ((Math.signum(d18) * 400.0d) * pow3) / (pow3 + 27.13d);
        double d19 = (((signum * 11.0d) + (-12.0d * signum2)) + signum3) / 11.0d;
        double d20 = ((signum + signum2) - (signum3 * 2.0d)) / 9.0d;
        double d21 = signum2 * 20.0d;
        double d22 = (((signum * 20.0d) + d21) + (21.0d * signum3)) / 20.0d;
        double d23 = (((signum * 40.0d) + d21) + signum3) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(d20, d19));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d24 = degrees;
        double radians = Math.toRadians(d24);
        double pow4 = Math.pow((d23 * x6Var.g()) / x6Var.b(), x6Var.c() * x6Var.k()) * 100.0d;
        double d25 = pow4 / 100.0d;
        double c10 = (4.0d / x6Var.c()) * Math.sqrt(d25) * (x6Var.b() + 4.0d) * x6Var.e();
        double pow5 = Math.pow(1.64d - Math.pow(0.29d, x6Var.f()), 0.73d) * Math.pow(((((((Math.cos(Math.toRadians(d24 < 20.14d ? d24 + 360.0d : d24) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * x6Var.h()) * x6Var.i()) * Math.hypot(d19, d20)) / (d22 + 0.305d), 0.9d);
        double sqrt = Math.sqrt(d25) * pow5;
        double d26 = sqrt;
        double e10 = sqrt * x6Var.e();
        double log1p = Math.log1p(e10 * 0.0228d) * 43.859649122807014d;
        return new b(d24, d26, pow4, c10, e10, Math.sqrt((pow5 * x6Var.c()) / (x6Var.b() + 4.0d)) * 50.0d, (1.7000000000000002d * pow4) / ((0.007d * pow4) + 1.0d), log1p * Math.cos(radians), log1p * Math.sin(radians));
    }

    /* access modifiers changed from: package-private */
    public double a(b bVar) {
        double n10 = n() - bVar.n();
        double i10 = i() - bVar.i();
        double j10 = j() - bVar.j();
        return Math.pow(Math.sqrt((n10 * n10) + (i10 * i10) + (j10 * j10)), 0.63d) * 1.41d;
    }

    public double i() {
        return this.f23473h;
    }

    public double j() {
        return this.f23474i;
    }

    public double k() {
        return this.f23467b;
    }

    public double l() {
        return this.f23466a;
    }

    public double m() {
        return this.f23468c;
    }

    public double n() {
        return this.f23472g;
    }

    public double o() {
        return this.f23470e;
    }

    public double p() {
        return this.f23469d;
    }

    public double q() {
        return this.f23471f;
    }

    public int r() {
        return s(x6.f23581k);
    }

    /* access modifiers changed from: package-private */
    public int s(x6 x6Var) {
        double[] t10 = t(x6Var, this.f23475j);
        return c.f(t10[0], t10[1], t10[2]);
    }

    /* access modifiers changed from: package-private */
    public double[] t(x6 x6Var, double[] dArr) {
        double pow = Math.pow(((k() == 0.0d || m() == 0.0d) ? 0.0d : k() / Math.sqrt(m() / 100.0d)) / Math.pow(1.64d - Math.pow(0.29d, x6Var.f()), 0.73d), 1.1111111111111112d);
        double radians = Math.toRadians(l());
        double b10 = x6Var.b() * Math.pow(m() / 100.0d, (1.0d / x6Var.c()) / x6Var.k());
        double cos = (Math.cos(2.0d + radians) + 3.8d) * 0.25d * 3846.153846153846d * x6Var.h() * x6Var.i();
        double g10 = b10 / x6Var.g();
        double sin = Math.sin(radians);
        double cos2 = Math.cos(radians);
        double d10 = (((0.305d + g10) * 23.0d) * pow) / (((cos * 23.0d) + ((11.0d * pow) * cos2)) + ((pow * 108.0d) * sin));
        double d11 = cos2 * d10;
        double d12 = d10 * sin;
        double d13 = g10 * 460.0d;
        double d14 = (((451.0d * d11) + d13) + (288.0d * d12)) / 1403.0d;
        double d15 = ((d13 - (891.0d * d11)) - (261.0d * d12)) / 1403.0d;
        double d16 = ((d13 - (d11 * 220.0d)) - (d12 * 6300.0d)) / 1403.0d;
        double signum = Math.signum(d14) * (100.0d / x6Var.d()) * Math.pow(Math.max(0.0d, (Math.abs(d14) * 27.13d) / (400.0d - Math.abs(d14))), 2.380952380952381d);
        double signum2 = Math.signum(d15) * (100.0d / x6Var.d()) * Math.pow(Math.max(0.0d, (Math.abs(d15) * 27.13d) / (400.0d - Math.abs(d15))), 2.380952380952381d);
        double signum3 = Math.signum(d16) * (100.0d / x6Var.d()) * Math.pow(Math.max(0.0d, (Math.abs(d16) * 27.13d) / (400.0d - Math.abs(d16))), 2.380952380952381d);
        double d17 = signum / x6Var.j()[0];
        double d18 = signum2 / x6Var.j()[1];
        double d19 = signum3 / x6Var.j()[2];
        double[][] dArr2 = f23465l;
        double[] dArr3 = dArr2[0];
        double d20 = (dArr3[0] * d17) + (dArr3[1] * d18) + (dArr3[2] * d19);
        double[] dArr4 = dArr2[1];
        double d21 = (dArr4[0] * d17) + (dArr4[1] * d18) + (dArr4[2] * d19);
        double[] dArr5 = dArr2[2];
        double d22 = (d17 * dArr5[0]) + (d18 * dArr5[1]) + (d19 * dArr5[2]);
        if (dArr != null) {
            dArr[0] = d20;
            dArr[1] = d21;
            dArr[2] = d22;
            return dArr;
        }
        return new double[]{d20, d21, d22};
    }
}
