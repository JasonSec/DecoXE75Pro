package org.junit.rules;

import org.hamcrest.d;
import org.hamcrest.j;
import org.hamcrest.m;
import org.junit.internal.matchers.b;
import org.junit.runner.Description;
import org.junit.runners.model.h;

public class c implements l {

    /* renamed from: a  reason: collision with root package name */
    private final d f103364a = new d();

    /* renamed from: b  reason: collision with root package name */
    private String f103365b = "Expected test to throw %s";

    private class a extends h {

        /* renamed from: a  reason: collision with root package name */
        private final h f103366a;

        public a(h hVar) {
            this.f103366a = hVar;
        }

        public void a() throws Throwable {
            try {
                this.f103366a.a();
                if (c.this.n()) {
                    c.this.j();
                }
            } catch (Throwable th2) {
                c.this.m(th2);
            }
        }
    }

    private c() {
    }

    /* access modifiers changed from: private */
    public void j() throws AssertionError {
        org.junit.a.d0(o());
    }

    /* access modifiers changed from: private */
    public void m(Throwable th2) throws Throwable {
        if (n()) {
            org.junit.a.W(th2, this.f103364a.c());
            return;
        }
        throw th2;
    }

    /* access modifiers changed from: private */
    public boolean n() {
        return this.f103364a.f();
    }

    private String o() {
        String o10 = m.o(this.f103364a.c());
        return String.format(this.f103365b, new Object[]{o10});
    }

    public static c p() {
        return new c();
    }

    public h a(h hVar, Description description) {
        return new a(hVar);
    }

    public void e(Class<? extends Throwable> cls) {
        f(d.C(cls));
    }

    public void f(j<?> jVar) {
        this.f103364a.a(jVar);
    }

    public void g(j<? extends Throwable> jVar) {
        f(b.g(jVar));
    }

    public void h(String str) {
        i(d.s(str));
    }

    public void i(j<String> jVar) {
        f(org.junit.internal.matchers.c.g(jVar));
    }

    @Deprecated
    public c k() {
        return this;
    }

    @Deprecated
    public c l() {
        return this;
    }

    public c q(String str) {
        this.f103365b = str;
        return this;
    }
}
