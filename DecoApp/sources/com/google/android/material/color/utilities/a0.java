package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f23424a;

    /* renamed from: b  reason: collision with root package name */
    public final b0 f23425b;

    /* renamed from: c  reason: collision with root package name */
    public final Variant f23426c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f23427d;

    /* renamed from: e  reason: collision with root package name */
    public final double f23428e;

    /* renamed from: f  reason: collision with root package name */
    public final v6 f23429f;

    /* renamed from: g  reason: collision with root package name */
    public final v6 f23430g;

    /* renamed from: h  reason: collision with root package name */
    public final v6 f23431h;

    /* renamed from: i  reason: collision with root package name */
    public final v6 f23432i;

    /* renamed from: j  reason: collision with root package name */
    public final v6 f23433j;

    /* renamed from: k  reason: collision with root package name */
    public final v6 f23434k = v6.b(25.0d, 84.0d);

    public a0(b0 b0Var, Variant variant, boolean z10, double d10, v6 v6Var, v6 v6Var2, v6 v6Var3, v6 v6Var4, v6 v6Var5) {
        this.f23424a = b0Var.k();
        this.f23425b = b0Var;
        this.f23426c = variant;
        this.f23427d = z10;
        this.f23428e = d10;
        this.f23429f = v6Var;
        this.f23430g = v6Var2;
        this.f23431h = v6Var3;
        this.f23432i = v6Var4;
        this.f23433j = v6Var5;
    }

    public static double a(b0 b0Var, double[] dArr, double[] dArr2) {
        double d10;
        double d11 = b0Var.d();
        int i10 = 0;
        if (dArr2.length == 1) {
            d10 = dArr2[0];
        } else {
            int length = dArr.length;
            while (i10 <= length - 2) {
                double d12 = dArr[i10];
                int i11 = i10 + 1;
                double d13 = dArr[i11];
                if (d12 >= d11 || d11 >= d13) {
                    i10 = i11;
                } else {
                    d10 = dArr2[i10];
                }
            }
            return d11;
        }
        return b6.g(d11 + d10);
    }
}
