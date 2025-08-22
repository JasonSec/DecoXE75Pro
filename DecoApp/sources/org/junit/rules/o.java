package org.junit.rules;

import java.util.concurrent.TimeUnit;
import org.junit.internal.runners.statements.c;
import org.junit.runner.Description;
import org.junit.runners.model.h;

public class o implements l {

    /* renamed from: a  reason: collision with root package name */
    private final long f103387a;

    /* renamed from: b  reason: collision with root package name */
    private final TimeUnit f103388b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f103389c;

    class a extends h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Exception f103390a;

        a(Exception exc) {
            this.f103390a = exc;
        }

        public void a() throws Throwable {
            throw new RuntimeException("Invalid parameters for Timeout", this.f103390a);
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f103392a = false;

        /* renamed from: b  reason: collision with root package name */
        private long f103393b = 0;

        /* renamed from: c  reason: collision with root package name */
        private TimeUnit f103394c = TimeUnit.SECONDS;

        protected b() {
        }

        public o a() {
            return new o(this);
        }

        /* access modifiers changed from: protected */
        public boolean b() {
            return this.f103392a;
        }

        /* access modifiers changed from: protected */
        public TimeUnit c() {
            return this.f103394c;
        }

        /* access modifiers changed from: protected */
        public long d() {
            return this.f103393b;
        }

        public b e(boolean z10) {
            this.f103392a = z10;
            return this;
        }

        public b f(long j10, TimeUnit timeUnit) {
            this.f103393b = j10;
            this.f103394c = timeUnit;
            return this;
        }
    }

    @Deprecated
    public o(int i10) {
        this((long) i10, TimeUnit.MILLISECONDS);
    }

    public o(long j10, TimeUnit timeUnit) {
        this.f103387a = j10;
        this.f103388b = timeUnit;
        this.f103389c = false;
    }

    protected o(b bVar) {
        this.f103387a = bVar.d();
        this.f103388b = bVar.c();
        this.f103389c = bVar.b();
    }

    public static b b() {
        return new b();
    }

    public static o f(long j10) {
        return new o(j10, TimeUnit.MILLISECONDS);
    }

    public static o g(long j10) {
        return new o(j10, TimeUnit.SECONDS);
    }

    public h a(h hVar, Description description) {
        try {
            return c(hVar);
        } catch (Exception e10) {
            return new a(e10);
        }
    }

    /* access modifiers changed from: protected */
    public h c(h hVar) throws Exception {
        return c.c().f(this.f103387a, this.f103388b).e(this.f103389c).d(hVar);
    }

    /* access modifiers changed from: protected */
    public final boolean d() {
        return this.f103389c;
    }

    /* access modifiers changed from: protected */
    public final long e(TimeUnit timeUnit) {
        return timeUnit.convert(this.f103387a, this.f103388b);
    }
}
