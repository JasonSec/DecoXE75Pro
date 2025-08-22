package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    private double f23476a;

    /* renamed from: b  reason: collision with root package name */
    private double f23477b;

    /* renamed from: c  reason: collision with root package name */
    private double f23478c;

    /* renamed from: d  reason: collision with root package name */
    private int f23479d;

    private b0(int i10) {
        i(i10);
    }

    public static b0 a(double d10, double d11, double d12) {
        return new b0(c0.r(d10, d11, d12));
    }

    public static b0 b(int i10) {
        return new b0(i10);
    }

    private void i(int i10) {
        this.f23479d = i10;
        b b10 = b.b(i10);
        this.f23476a = b10.l();
        this.f23477b = b10.k();
        this.f23478c = c.o(i10);
    }

    public double c() {
        return this.f23477b;
    }

    public double d() {
        return this.f23476a;
    }

    public double e() {
        return this.f23478c;
    }

    public b0 f(x6 x6Var) {
        double[] t10 = b.b(k()).t(x6Var, (double[]) null);
        b h10 = b.h(t10[0], t10[1], t10[2], x6.f23581k);
        return a(h10.l(), h10.k(), c.p(t10[1]));
    }

    public void g(double d10) {
        i(c0.r(this.f23476a, d10, this.f23478c));
    }

    public void h(double d10) {
        i(c0.r(d10, this.f23477b, this.f23478c));
    }

    public void j(double d10) {
        i(c0.r(this.f23476a, this.f23477b, d10));
    }

    public int k() {
        return this.f23479d;
    }
}
