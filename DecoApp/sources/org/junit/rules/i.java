package org.junit.rules;

import java.util.concurrent.TimeUnit;
import org.junit.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runners.model.h;

public abstract class i implements l {

    /* renamed from: a  reason: collision with root package name */
    private final b f103374a;

    /* renamed from: b  reason: collision with root package name */
    private volatile long f103375b;

    /* renamed from: c  reason: collision with root package name */
    private volatile long f103376c;

    static class b {
        b() {
        }

        public long a() {
            return System.nanoTime();
        }
    }

    private class c extends m {
        private c() {
        }

        /* access modifiers changed from: protected */
        public void g(Throwable th2, Description description) {
            i.this.k();
            i iVar = i.this;
            iVar.e(iVar.g(), th2, description);
        }

        /* access modifiers changed from: protected */
        public void i(Description description) {
            i iVar = i.this;
            iVar.f(iVar.g(), description);
        }

        /* access modifiers changed from: protected */
        public void k(AssumptionViolatedException assumptionViolatedException, Description description) {
            i.this.k();
            i iVar = i.this;
            iVar.i(iVar.g(), assumptionViolatedException, description);
        }

        /* access modifiers changed from: protected */
        public void n(Description description) {
            i.this.j();
        }

        /* access modifiers changed from: protected */
        public void p(Description description) {
            i.this.k();
            i iVar = i.this;
            iVar.l(iVar.g(), description);
        }
    }

    public i() {
        this(new b());
    }

    i(b bVar) {
        this.f103374a = bVar;
    }

    /* access modifiers changed from: private */
    public long g() {
        if (this.f103375b != 0) {
            long j10 = this.f103376c;
            if (j10 == 0) {
                j10 = this.f103374a.a();
            }
            return j10 - this.f103375b;
        }
        throw new IllegalStateException("Test has not started");
    }

    /* access modifiers changed from: private */
    public void j() {
        this.f103375b = this.f103374a.a();
        this.f103376c = 0;
    }

    /* access modifiers changed from: private */
    public void k() {
        this.f103376c = this.f103374a.a();
    }

    public final h a(h hVar, Description description) {
        return new c().a(hVar, description);
    }

    /* access modifiers changed from: protected */
    public void e(long j10, Throwable th2, Description description) {
    }

    /* access modifiers changed from: protected */
    public void f(long j10, Description description) {
    }

    public long h(TimeUnit timeUnit) {
        return timeUnit.convert(g(), TimeUnit.NANOSECONDS);
    }

    /* access modifiers changed from: protected */
    public void i(long j10, AssumptionViolatedException assumptionViolatedException, Description description) {
    }

    /* access modifiers changed from: protected */
    public void l(long j10, Description description) {
    }
}
