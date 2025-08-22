package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

@RequiresApi(21)
class b {

    /* renamed from: a  reason: collision with root package name */
    private static final a f25695a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final a f25696b = new C0270b();

    /* renamed from: c  reason: collision with root package name */
    private static final a f25697c = new c();

    /* renamed from: d  reason: collision with root package name */
    private static final a f25698d = new d();

    class a implements a {
        a() {
        }

        public c a(float f10, float f11, float f12, float f13) {
            return c.a(255, t.p(0, 255, f11, f12, f10));
        }
    }

    /* renamed from: com.google.android.material.transition.platform.b$b  reason: collision with other inner class name */
    class C0270b implements a {
        C0270b() {
        }

        public c a(float f10, float f11, float f12, float f13) {
            return c.b(t.p(255, 0, f11, f12, f10), 255);
        }
    }

    class c implements a {
        c() {
        }

        public c a(float f10, float f11, float f12, float f13) {
            return c.b(t.p(255, 0, f11, f12, f10), t.p(0, 255, f11, f12, f10));
        }
    }

    class d implements a {
        d() {
        }

        public c a(float f10, float f11, float f12, float f13) {
            float f14 = ((f12 - f11) * f13) + f11;
            return c.b(t.p(255, 0, f11, f14, f10), t.p(0, 255, f14, f12, f10));
        }
    }

    private b() {
    }

    static a a(int i10, boolean z10) {
        if (i10 == 0) {
            return z10 ? f25695a : f25696b;
        }
        if (i10 == 1) {
            return z10 ? f25696b : f25695a;
        }
        if (i10 == 2) {
            return f25697c;
        }
        if (i10 == 3) {
            return f25698d;
        }
        throw new IllegalArgumentException("Invalid fade mode: " + i10);
    }
}
