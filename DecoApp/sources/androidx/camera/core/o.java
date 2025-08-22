package androidx.camera.core;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.w;
import androidx.core.util.r;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@RequiresApi(21)
class o implements Executor {

    /* renamed from: c  reason: collision with root package name */
    private static final String f4688c = "CameraExecutor";

    /* renamed from: d  reason: collision with root package name */
    private static final int f4689d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f4690e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final ThreadFactory f4691f = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Object f4692a = new Object();
    @GuardedBy("mExecutorLock")
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private ThreadPoolExecutor f4693b = b();

    class a implements ThreadFactory {

        /* renamed from: b  reason: collision with root package name */
        private static final String f4694b = "CameraX-core_camera_%d";

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f4695a = new AtomicInteger(0);

        a() {
        }

        public Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, f4694b, new Object[]{Integer.valueOf(this.f4695a.getAndIncrement())}));
            return thread;
        }
    }

    o() {
    }

    private static ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f4691f);
        threadPoolExecutor.setRejectedExecutionHandler(new n());
        return threadPoolExecutor;
    }

    /* access modifiers changed from: package-private */
    public void c() {
        synchronized (this.f4692a) {
            if (!this.f4693b.isShutdown()) {
                this.f4693b.shutdown();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull w wVar) {
        ThreadPoolExecutor threadPoolExecutor;
        r.l(wVar);
        synchronized (this.f4692a) {
            if (this.f4693b.isShutdown()) {
                this.f4693b = b();
            }
            threadPoolExecutor = this.f4693b;
        }
        int max = Math.max(1, wVar.c().size());
        threadPoolExecutor.setMaximumPoolSize(max);
        threadPoolExecutor.setCorePoolSize(max);
    }

    public void execute(@NonNull Runnable runnable) {
        r.l(runnable);
        synchronized (this.f4692a) {
            this.f4693b.execute(runnable);
        }
    }
}
