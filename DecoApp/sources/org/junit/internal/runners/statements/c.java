package org.junit.internal.runners.statements;

import java.lang.Thread;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.junit.runners.model.MultipleFailureException;
import org.junit.runners.model.TestTimedOutException;
import org.junit.runners.model.h;

public class c extends h {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final h f103339a;

    /* renamed from: b  reason: collision with root package name */
    private final TimeUnit f103340b;

    /* renamed from: c  reason: collision with root package name */
    private final long f103341c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f103342d;

    /* renamed from: e  reason: collision with root package name */
    private volatile ThreadGroup f103343e;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public boolean f103344a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public long f103345b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public TimeUnit f103346c;

        private b() {
            this.f103344a = false;
            this.f103345b = 0;
            this.f103346c = TimeUnit.SECONDS;
        }

        public c d(h hVar) {
            if (hVar != null) {
                return new c(this, hVar);
            }
            throw new NullPointerException("statement cannot be null");
        }

        public b e(boolean z10) {
            this.f103344a = z10;
            return this;
        }

        public b f(long j10, TimeUnit timeUnit) {
            if (j10 < 0) {
                throw new IllegalArgumentException("timeout must be non-negative");
            } else if (timeUnit != null) {
                this.f103345b = j10;
                this.f103346c = timeUnit;
                return this;
            } else {
                throw new NullPointerException("TimeUnit cannot be null");
            }
        }
    }

    /* renamed from: org.junit.internal.runners.statements.c$c  reason: collision with other inner class name */
    private class C0721c implements Callable<Throwable> {

        /* renamed from: a  reason: collision with root package name */
        private final CountDownLatch f103347a;

        private C0721c() {
            this.f103347a = new CountDownLatch(1);
        }

        public void a() throws InterruptedException {
            this.f103347a.await();
        }

        /* renamed from: b */
        public Throwable call() throws Exception {
            try {
                this.f103347a.countDown();
                c.this.f103339a.a();
                return null;
            } catch (Exception e10) {
                throw e10;
            } catch (Throwable th2) {
                return th2;
            }
        }
    }

    private c(b bVar, h hVar) {
        this.f103343e = null;
        this.f103339a = hVar;
        this.f103341c = bVar.f103345b;
        this.f103340b = bVar.f103346c;
        this.f103342d = bVar.f103344a;
    }

    @Deprecated
    public c(h hVar, long j10) {
        this(c().f(j10, TimeUnit.MILLISECONDS), hVar);
    }

    public static b c() {
        return new b();
    }

    private Thread[] d(Thread[] threadArr, int i10) {
        int min = Math.min(i10, threadArr.length);
        Thread[] threadArr2 = new Thread[min];
        for (int i11 = 0; i11 < min; i11++) {
            threadArr2[i11] = threadArr[i11];
        }
        return threadArr2;
    }

    private long e(Thread thread) {
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        if (!threadMXBean.isThreadCpuTimeSupported()) {
            return 0;
        }
        try {
            return threadMXBean.getThreadCpuTime(thread.getId());
        } catch (UnsupportedOperationException unused) {
            return 0;
        }
    }

    private Exception f(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        Thread i10 = this.f103342d ? i(thread) : null;
        TestTimedOutException testTimedOutException = new TestTimedOutException(this.f103341c, this.f103340b);
        if (stackTrace != null) {
            testTimedOutException.setStackTrace(stackTrace);
            thread.interrupt();
        }
        if (i10 == null) {
            return testTimedOutException;
        }
        Exception exc = new Exception("Appears to be stuck in thread " + i10.getName());
        exc.setStackTrace(h(i10));
        return new MultipleFailureException(Arrays.asList(new Throwable[]{testTimedOutException, exc}));
    }

    private Throwable g(FutureTask<Throwable> futureTask, Thread thread) {
        try {
            long j10 = this.f103341c;
            return j10 > 0 ? futureTask.get(j10, this.f103340b) : futureTask.get();
        } catch (InterruptedException e10) {
            return e10;
        } catch (ExecutionException e11) {
            return e11.getCause();
        } catch (TimeoutException unused) {
            return f(thread);
        }
    }

    private StackTraceElement[] h(Thread thread) {
        try {
            return thread.getStackTrace();
        } catch (SecurityException unused) {
            return new StackTraceElement[0];
        }
    }

    private Thread i(Thread thread) {
        Thread[] j10;
        if (this.f103343e == null || (j10 = j(this.f103343e)) == null) {
            return null;
        }
        long j11 = 0;
        Thread thread2 = null;
        for (Thread thread3 : j10) {
            if (thread3.getState() == Thread.State.RUNNABLE) {
                long e10 = e(thread3);
                if (thread2 == null || e10 > j11) {
                    thread2 = thread3;
                    j11 = e10;
                }
            }
        }
        if (thread2 == thread) {
            return null;
        }
        return thread2;
    }

    private Thread[] j(ThreadGroup threadGroup) {
        int max = Math.max(threadGroup.activeCount() * 2, 100);
        int i10 = 0;
        do {
            Thread[] threadArr = new Thread[max];
            int enumerate = threadGroup.enumerate(threadArr);
            if (enumerate < max) {
                return d(threadArr, enumerate);
            }
            max += 100;
            i10++;
        } while (i10 < 5);
        return null;
    }

    public void a() throws Throwable {
        C0721c cVar = new C0721c();
        FutureTask futureTask = new FutureTask(cVar);
        this.f103343e = new ThreadGroup("FailOnTimeoutGroup");
        Thread thread = new Thread(this.f103343e, futureTask, "Time-limited test");
        thread.setDaemon(true);
        thread.start();
        cVar.a();
        Throwable g10 = g(futureTask, thread);
        if (g10 != null) {
            throw g10;
        }
    }
}
