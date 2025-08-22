package org.junit.experimental;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.junit.runners.d;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.f;
import org.junit.runners.model.g;

public class a extends org.junit.runner.a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f103240a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f103241b;

    /* renamed from: org.junit.experimental.a$a  reason: collision with other inner class name */
    static class C0712a implements g {

        /* renamed from: a  reason: collision with root package name */
        private final ExecutorService f103242a = Executors.newCachedThreadPool();

        C0712a() {
        }

        public void a(Runnable runnable) {
            this.f103242a.submit(runnable);
        }

        public void b() {
            try {
                this.f103242a.shutdown();
                this.f103242a.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
            } catch (InterruptedException e10) {
                e10.printStackTrace(System.err);
            }
        }
    }

    public a(boolean z10, boolean z11) {
        this.f103240a = z10;
        this.f103241b = z11;
    }

    public static org.junit.runner.a d() {
        return new a(true, false);
    }

    public static org.junit.runner.a e() {
        return new a(false, true);
    }

    private static org.junit.runner.g f(org.junit.runner.g gVar) {
        if (gVar instanceof d) {
            ((d) gVar).x(new C0712a());
        }
        return gVar;
    }

    /* access modifiers changed from: protected */
    public org.junit.runner.g a(f fVar, Class<?> cls) throws Throwable {
        org.junit.runner.g a10 = super.a(fVar, cls);
        return this.f103241b ? f(a10) : a10;
    }

    public org.junit.runner.g b(f fVar, Class<?>[] clsArr) throws InitializationError {
        org.junit.runner.g b10 = super.b(fVar, clsArr);
        return this.f103240a ? f(b10) : b10;
    }
}
