package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class a {
    private a() {
    }

    public static int a(int i10, int i11, double d10) {
        b b10 = b.b(i10);
        b b11 = b.b(i11);
        double n10 = b10.n();
        double i12 = b10.i();
        double j10 = b10.j();
        return b.f(n10 + ((b11.n() - n10) * d10), i12 + ((b11.i() - i12) * d10), j10 + ((b11.j() - j10) * d10)).r();
    }

    public static int b(int i10, int i11) {
        b0 b10 = b0.b(i10);
        b0 b11 = b0.b(i11);
        return b0.a(b6.g(b10.d() + (Math.min(b6.c(b10.d(), b11.d()) * 0.5d, 15.0d) * b6.f(b10.d(), b11.d()))), b10.c(), b10.e()).k();
    }

    public static int c(int i10, int i11, double d10) {
        return b0.a(b.b(a(i10, i11, d10)).l(), b.b(i10).k(), c.o(i10)).k();
    }
}
