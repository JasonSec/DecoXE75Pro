package com.github.mikephil.charting.utils;

import com.github.mikephil.charting.utils.h;
import java.util.List;

public class f extends h.a {

    /* renamed from: e  reason: collision with root package name */
    private static h<f> f20842e;

    /* renamed from: c  reason: collision with root package name */
    public double f20843c;

    /* renamed from: d  reason: collision with root package name */
    public double f20844d;

    static {
        h<f> a10 = h.a(64, new f(0.0d, 0.0d));
        f20842e = a10;
        a10.l(0.5f);
    }

    private f(double d10, double d11) {
        this.f20843c = d10;
        this.f20844d = d11;
    }

    public static f b(double d10, double d11) {
        f b10 = f20842e.b();
        b10.f20843c = d10;
        b10.f20844d = d11;
        return b10;
    }

    public static void c(f fVar) {
        f20842e.g(fVar);
    }

    public static void d(List<f> list) {
        f20842e.h(list);
    }

    /* access modifiers changed from: protected */
    public h.a a() {
        return new f(0.0d, 0.0d);
    }

    public String toString() {
        return "MPPointD, x: " + this.f20843c + ", y: " + this.f20844d;
    }
}
