package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runners.model.TestTimedOutException;

@Deprecated
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Object f103311a;

    /* renamed from: b  reason: collision with root package name */
    private final org.junit.runner.notification.a f103312b;

    /* renamed from: c  reason: collision with root package name */
    private final Description f103313c;

    /* renamed from: d  reason: collision with root package name */
    private i f103314d;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f103315a;

        /* renamed from: org.junit.internal.runners.e$a$a  reason: collision with other inner class name */
        class C0719a implements Callable<Object> {
            C0719a() {
            }

            public Object call() throws Exception {
                e.this.g();
                return null;
            }
        }

        a(long j10) {
            this.f103315a = j10;
        }

        public void run() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Future submit = newSingleThreadExecutor.submit(new C0719a());
            newSingleThreadExecutor.shutdown();
            try {
                long j10 = this.f103315a;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!newSingleThreadExecutor.awaitTermination(j10, timeUnit)) {
                    newSingleThreadExecutor.shutdownNow();
                }
                submit.get(0, timeUnit);
            } catch (TimeoutException unused) {
                e.this.a(new TestTimedOutException(this.f103315a, TimeUnit.MILLISECONDS));
            } catch (Exception e10) {
                e.this.a(e10);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            e.this.g();
        }
    }

    public e(Object obj, i iVar, org.junit.runner.notification.a aVar, Description description) {
        this.f103311a = obj;
        this.f103312b = aVar;
        this.f103313c = description;
        this.f103314d = iVar;
    }

    private void c() {
        Throwable th2;
        for (Method invoke : this.f103314d.b()) {
            try {
                invoke.invoke(this.f103311a, new Object[0]);
            } catch (InvocationTargetException e10) {
                th2 = e10.getTargetException();
            } catch (Throwable th3) {
                th2 = th3;
            }
        }
        return;
        a(th2);
    }

    private void d() throws FailedBefore {
        try {
            for (Method invoke : this.f103314d.c()) {
                invoke.invoke(this.f103311a, new Object[0]);
            }
        } catch (InvocationTargetException e10) {
            throw e10.getTargetException();
        } catch (AssumptionViolatedException unused) {
            throw new FailedBefore();
        } catch (Throwable th2) {
            a(th2);
            throw new FailedBefore();
        }
    }

    private void h(long j10) {
        e(new a(j10));
    }

    /* access modifiers changed from: protected */
    public void a(Throwable th2) {
        this.f103312b.f(new Failure(this.f103313c, th2));
    }

    public void b() {
        if (this.f103314d.g()) {
            this.f103312b.i(this.f103313c);
            return;
        }
        this.f103312b.l(this.f103313c);
        try {
            long e10 = this.f103314d.e();
            if (e10 > 0) {
                h(e10);
            } else {
                f();
            }
        } finally {
            this.f103312b.h(this.f103313c);
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0009 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(java.lang.Runnable r2) {
        /*
            r1 = this;
            r1.d()     // Catch:{ FailedBefore -> 0x0015, Exception -> 0x0009 }
            r2.run()     // Catch:{ FailedBefore -> 0x0015, Exception -> 0x0009 }
            goto L_0x0015
        L_0x0007:
            r2 = move-exception
            goto L_0x0011
        L_0x0009:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ all -> 0x0007 }
            java.lang.String r0 = "test should never throw an exception to this level"
            r2.<init>(r0)     // Catch:{ all -> 0x0007 }
            throw r2     // Catch:{ all -> 0x0007 }
        L_0x0011:
            r1.c()
            throw r2
        L_0x0015:
            r1.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.junit.internal.runners.e.e(java.lang.Runnable):void");
    }

    public void f() {
        e(new b());
    }

    /* access modifiers changed from: protected */
    public void g() {
        Throwable th2;
        try {
            this.f103314d.f(this.f103311a);
            if (this.f103314d.a()) {
                a(new AssertionError("Expected exception: " + this.f103314d.d().getName()));
            }
        } catch (InvocationTargetException e10) {
            th2 = e10.getTargetException();
            if (!(th2 instanceof AssumptionViolatedException)) {
                if (this.f103314d.a()) {
                    if (this.f103314d.h(th2)) {
                        a(new Exception("Unexpected exception, expected<" + this.f103314d.d().getName() + "> but was<" + th2.getClass().getName() + ">", th2));
                        return;
                    }
                    return;
                }
                a(th2);
            }
        } catch (Throwable th3) {
            th2 = th3;
            a(th2);
        }
    }
}
