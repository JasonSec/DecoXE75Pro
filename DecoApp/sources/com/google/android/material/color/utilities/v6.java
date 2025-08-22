package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class v6 {

    /* renamed from: a  reason: collision with root package name */
    Map<Integer, Integer> f23573a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    double f23574b;

    /* renamed from: c  reason: collision with root package name */
    double f23575c;

    private v6(double d10, double d11) {
        this.f23574b = d10;
        this.f23575c = d11;
    }

    public static final v6 a(b0 b0Var) {
        return b(b0Var.d(), b0Var.c());
    }

    public static final v6 b(double d10, double d11) {
        return new v6(d10, d11);
    }

    public static final v6 c(int i10) {
        return a(b0.b(i10));
    }

    public double d() {
        return this.f23575c;
    }

    public b0 e(double d10) {
        return b0.a(this.f23574b, this.f23575c, d10);
    }

    public double f() {
        return this.f23574b;
    }

    public int g(int i10) {
        Integer num = this.f23573a.get(Integer.valueOf(i10));
        if (num == null) {
            num = Integer.valueOf(b0.a(this.f23574b, this.f23575c, (double) i10).k());
            this.f23573a.put(Integer.valueOf(i10), num);
        }
        return num.intValue();
    }
}
