package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public final class a implements ExecutorService {

    /* renamed from: b  reason: collision with root package name */
    static final String f18888b = "source";

    /* renamed from: c  reason: collision with root package name */
    static final String f18889c = "disk-cache";

    /* renamed from: d  reason: collision with root package name */
    static final int f18890d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final String f18891e = "GlideExecutor";

    /* renamed from: f  reason: collision with root package name */
    private static final String f18892f = "source-unlimited";

    /* renamed from: g  reason: collision with root package name */
    static final String f18893g = "animation";

    /* renamed from: h  reason: collision with root package name */
    private static final long f18894h = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: i  reason: collision with root package name */
    private static final int f18895i = 4;

    /* renamed from: j  reason: collision with root package name */
    private static volatile int f18896j;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f18897a;

    public static final class b {

        /* renamed from: h  reason: collision with root package name */
        public static final long f18898h = 0;

        /* renamed from: a  reason: collision with root package name */
        private final boolean f18899a;

        /* renamed from: b  reason: collision with root package name */
        private int f18900b;

        /* renamed from: c  reason: collision with root package name */
        private int f18901c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private final ThreadFactory f18902d = new c();
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        private e f18903e = e.f18918d;

        /* renamed from: f  reason: collision with root package name */
        private String f18904f;

        /* renamed from: g  reason: collision with root package name */
        private long f18905g;

        b(boolean z10) {
            this.f18899a = z10;
        }

        public a a() {
            if (!TextUtils.isEmpty(this.f18904f)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f18900b, this.f18901c, this.f18905g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f18902d, this.f18904f, this.f18903e, this.f18899a));
                if (this.f18905g != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new a(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f18904f);
        }

        public b b(String str) {
            this.f18904f = str;
            return this;
        }

        public b c(@IntRange(from = 1) int i10) {
            this.f18900b = i10;
            this.f18901c = i10;
            return this;
        }

        public b d(long j10) {
            this.f18905g = j10;
            return this;
        }

        public b e(@NonNull e eVar) {
            this.f18903e = eVar;
            return this;
        }
    }

    private static final class c implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private static final int f18906a = 9;

        /* renamed from: com.bumptech.glide.load.engine.executor.a$c$a  reason: collision with other inner class name */
        class C0212a extends Thread {
            C0212a(Runnable runnable) {
                super(runnable);
            }

            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        public Thread newThread(@NonNull Runnable runnable) {
            return new C0212a(runnable);
        }
    }

    private static final class d implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final ThreadFactory f18908a;

        /* renamed from: b  reason: collision with root package name */
        private final String f18909b;

        /* renamed from: c  reason: collision with root package name */
        final e f18910c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f18911d;

        /* renamed from: e  reason: collision with root package name */
        private final AtomicInteger f18912e = new AtomicInteger();

        /* renamed from: com.bumptech.glide.load.engine.executor.a$d$a  reason: collision with other inner class name */
        class C0213a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Runnable f18913a;

            C0213a(Runnable runnable) {
                this.f18913a = runnable;
            }

            public void run() {
                if (d.this.f18911d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f18913a.run();
                } catch (Throwable th2) {
                    d.this.f18910c.a(th2);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f18908a = threadFactory;
            this.f18909b = str;
            this.f18910c = eVar;
            this.f18911d = z10;
        }

        public Thread newThread(@NonNull Runnable runnable) {
            Thread newThread = this.f18908a.newThread(new C0213a(runnable));
            newThread.setName("glide-" + this.f18909b + "-thread-" + this.f18912e.getAndIncrement());
            return newThread;
        }
    }

    public interface e {

        /* renamed from: a  reason: collision with root package name */
        public static final e f18915a = new C0214a();

        /* renamed from: b  reason: collision with root package name */
        public static final e f18916b;

        /* renamed from: c  reason: collision with root package name */
        public static final e f18917c = new c();

        /* renamed from: d  reason: collision with root package name */
        public static final e f18918d;

        /* renamed from: com.bumptech.glide.load.engine.executor.a$e$a  reason: collision with other inner class name */
        class C0214a implements e {
            C0214a() {
            }

            public void a(Throwable th2) {
            }
        }

        class b implements e {
            b() {
            }

            public void a(Throwable th2) {
                if (th2 != null && Log.isLoggable(a.f18891e, 6)) {
                    Log.e(a.f18891e, "Request threw uncaught throwable", th2);
                }
            }
        }

        class c implements e {
            c() {
            }

            public void a(Throwable th2) {
                if (th2 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th2);
                }
            }
        }

        static {
            b bVar = new b();
            f18916b = bVar;
            f18918d = bVar;
        }

        void a(Throwable th2);
    }

    @VisibleForTesting
    a(ExecutorService executorService) {
        this.f18897a = executorService;
    }

    static int a() {
        return b() >= 4 ? 2 : 1;
    }

    public static int b() {
        if (f18896j == 0) {
            f18896j = Math.min(4, b.a());
        }
        return f18896j;
    }

    public static b c() {
        return new b(true).c(a()).b(f18893g);
    }

    public static a d() {
        return c().a();
    }

    @Deprecated
    public static a e(int i10, e eVar) {
        return c().c(i10).e(eVar).a();
    }

    public static b f() {
        return new b(true).c(1).b(f18889c);
    }

    public static a g() {
        return f().a();
    }

    @Deprecated
    public static a h(int i10, String str, e eVar) {
        return f().c(i10).b(str).e(eVar).a();
    }

    @Deprecated
    public static a i(e eVar) {
        return f().e(eVar).a();
    }

    public static b j() {
        return new b(false).c(b()).b("source");
    }

    public static a k() {
        return j().a();
    }

    @Deprecated
    public static a l(int i10, String str, e eVar) {
        return j().c(i10).b(str).e(eVar).a();
    }

    @Deprecated
    public static a m(e eVar) {
        return j().e(eVar).a();
    }

    public static a n() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f18894h, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), f18892f, e.f18918d, false)));
    }

    public boolean awaitTermination(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f18897a.awaitTermination(j10, timeUnit);
    }

    public void execute(@NonNull Runnable runnable) {
        this.f18897a.execute(runnable);
    }

    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f18897a.invokeAll(collection);
    }

    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j10, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f18897a.invokeAll(collection, j10, timeUnit);
    }

    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return this.f18897a.invokeAny(collection);
    }

    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f18897a.invokeAny(collection, j10, timeUnit);
    }

    public boolean isShutdown() {
        return this.f18897a.isShutdown();
    }

    public boolean isTerminated() {
        return this.f18897a.isTerminated();
    }

    public void shutdown() {
        this.f18897a.shutdown();
    }

    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f18897a.shutdownNow();
    }

    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f18897a.submit(runnable);
    }

    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t10) {
        return this.f18897a.submit(runnable, t10);
    }

    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f18897a.submit(callable);
    }

    public String toString() {
        return this.f18897a.toString();
    }
}
