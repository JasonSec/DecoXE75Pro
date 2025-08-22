package com.github.mikephil.charting.utils;

import com.github.mikephil.charting.utils.h;
import java.util.List;

public final class c extends h.a {

    /* renamed from: e  reason: collision with root package name */
    private static h<c> f20838e;

    /* renamed from: c  reason: collision with root package name */
    public float f20839c;

    /* renamed from: d  reason: collision with root package name */
    public float f20840d;

    static {
        h<c> a10 = h.a(256, new c(0.0f, 0.0f));
        f20838e = a10;
        a10.l(0.5f);
    }

    public c() {
    }

    public c(float f10, float f11) {
        this.f20839c = f10;
        this.f20840d = f11;
    }

    public static c b(float f10, float f11) {
        c b10 = f20838e.b();
        b10.f20839c = f10;
        b10.f20840d = f11;
        return b10;
    }

    public static void c(c cVar) {
        f20838e.g(cVar);
    }

    public static void d(List<c> list) {
        f20838e.h(list);
    }

    /* access modifiers changed from: protected */
    public h.a a() {
        return new c(0.0f, 0.0f);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f20839c == cVar.f20839c && this.f20840d == cVar.f20840d;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f20839c) ^ Float.floatToIntBits(this.f20840d);
    }

    public String toString() {
        return this.f20839c + "x" + this.f20840d;
    }
}
