package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public v6 f23494a;

    /* renamed from: b  reason: collision with root package name */
    public v6 f23495b;

    /* renamed from: c  reason: collision with root package name */
    public v6 f23496c;

    /* renamed from: d  reason: collision with root package name */
    public v6 f23497d;

    /* renamed from: e  reason: collision with root package name */
    public v6 f23498e;

    /* renamed from: f  reason: collision with root package name */
    public v6 f23499f;

    private e(int i10, boolean z10) {
        v6 v6Var;
        b0 b10 = b0.b(i10);
        double d10 = b10.d();
        double c10 = b10.c();
        if (z10) {
            this.f23494a = v6.b(d10, c10);
            this.f23495b = v6.b(d10, c10 / 3.0d);
            this.f23496c = v6.b(60.0d + d10, c10 / 2.0d);
            this.f23497d = v6.b(d10, Math.min(c10 / 12.0d, 4.0d));
            v6Var = v6.b(d10, Math.min(c10 / 6.0d, 8.0d));
        } else {
            this.f23494a = v6.b(d10, Math.max(48.0d, c10));
            this.f23495b = v6.b(d10, 16.0d);
            this.f23496c = v6.b(60.0d + d10, 24.0d);
            this.f23497d = v6.b(d10, 4.0d);
            v6Var = v6.b(d10, 8.0d);
        }
        this.f23498e = v6Var;
        this.f23499f = v6.b(25.0d, 84.0d);
    }

    public static e a(int i10) {
        return new e(i10, true);
    }

    public static e b(int i10) {
        return new e(i10, false);
    }
}
