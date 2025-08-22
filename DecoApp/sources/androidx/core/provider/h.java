package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.util.d;
import androidx.core.util.r;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

class h {

    private static class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private String f9259a;

        /* renamed from: b  reason: collision with root package name */
        private int f9260b;

        /* renamed from: androidx.core.provider.h$a$a  reason: collision with other inner class name */
        private static class C0070a extends Thread {

            /* renamed from: a  reason: collision with root package name */
            private final int f9261a;

            C0070a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f9261a = i10;
            }

            public void run() {
                Process.setThreadPriority(this.f9261a);
                super.run();
            }
        }

        a(@NonNull String str, int i10) {
            this.f9259a = str;
            this.f9260b = i10;
        }

        public Thread newThread(Runnable runnable) {
            return new C0070a(runnable, this.f9259a, this.f9260b);
        }
    }

    private static class b implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f9262a;

        b(@NonNull Handler handler) {
            this.f9262a = (Handler) r.l(handler);
        }

        public void execute(@NonNull Runnable runnable) {
            if (!this.f9262a.post((Runnable) r.l(runnable))) {
                throw new RejectedExecutionException(this.f9262a + " is shutting down");
            }
        }
    }

    private static class c<T> implements Runnable {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private Callable<T> f9263a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private d<T> f9264b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private Handler f9265c;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f9266a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Object f9267b;

            a(d dVar, Object obj) {
                this.f9266a = dVar;
                this.f9267b = obj;
            }

            public void run() {
                this.f9266a.accept(this.f9267b);
            }
        }

        c(@NonNull Handler handler, @NonNull Callable<T> callable, @NonNull d<T> dVar) {
            this.f9263a = callable;
            this.f9264b = dVar;
            this.f9265c = handler;
        }

        public void run() {
            T t10;
            try {
                t10 = this.f9263a.call();
            } catch (Exception unused) {
                t10 = null;
            }
            this.f9265c.post(new a(this.f9264b, t10));
        }
    }

    private h() {
    }

    static ThreadPoolExecutor a(@NonNull String str, int i10, @IntRange(from = 0) int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, (long) i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(@NonNull Handler handler) {
        return new b(handler);
    }

    static <T> void c(@NonNull Executor executor, @NonNull Callable<T> callable, @NonNull d<T> dVar) {
        executor.execute(new c(b.a(), callable, dVar));
    }

    static <T> T d(@NonNull ExecutorService executorService, @NonNull Callable<T> callable, @IntRange(from = 0) int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get((long) i10, TimeUnit.MILLISECONDS);
        } catch (ExecutionException e10) {
            throw new RuntimeException(e10);
        } catch (InterruptedException e11) {
            throw e11;
        } catch (TimeoutException unused) {
            throw new InterruptedException(RtspHeaders.Values.TIMEOUT);
        }
    }
}
