package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.futures.f;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(21)
final class c extends AbstractExecutorService implements ScheduledExecutorService {

    /* renamed from: b  reason: collision with root package name */
    private static ThreadLocal<ScheduledExecutorService> f4410b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Handler f4411a;

    class a extends ThreadLocal<ScheduledExecutorService> {
        a() {
        }

        /* renamed from: a */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return a.e();
            }
            if (Looper.myLooper() != null) {
                return new c(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    class b implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f4412a;

        b(Runnable runnable) {
            this.f4412a = runnable;
        }

        /* renamed from: a */
        public Void call() {
            this.f4412a.run();
            return null;
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.executor.c$c  reason: collision with other inner class name */
    private static class C0035c<V> implements RunnableScheduledFuture<V> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<CallbackToFutureAdapter.a<V>> f4414a = new AtomicReference<>((Object) null);

        /* renamed from: b  reason: collision with root package name */
        private final long f4415b;

        /* renamed from: c  reason: collision with root package name */
        private final Callable<V> f4416c;

        /* renamed from: d  reason: collision with root package name */
        private final e3.a<V> f4417d;

        /* renamed from: androidx.camera.core.impl.utils.executor.c$c$a */
        class a implements CallbackToFutureAdapter.b<V> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Handler f4418a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Callable f4419b;

            /* renamed from: androidx.camera.core.impl.utils.executor.c$c$a$a  reason: collision with other inner class name */
            class C0036a implements Runnable {
                C0036a() {
                }

                public void run() {
                    if (C0035c.this.f4414a.getAndSet((Object) null) != null) {
                        a aVar = a.this;
                        aVar.f4418a.removeCallbacks(C0035c.this);
                    }
                }
            }

            a(Handler handler, Callable callable) {
                this.f4418a = handler;
                this.f4419b = callable;
            }

            public Object a(@NonNull CallbackToFutureAdapter.a<V> aVar) throws RejectedExecutionException {
                aVar.a(new C0036a(), a.a());
                C0035c.this.f4414a.set(aVar);
                return "HandlerScheduledFuture-" + this.f4419b.toString();
            }
        }

        C0035c(Handler handler, long j10, Callable<V> callable) {
            this.f4415b = j10;
            this.f4416c = callable;
            this.f4417d = CallbackToFutureAdapter.a(new a(handler, callable));
        }

        /* renamed from: a */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        public boolean cancel(boolean z10) {
            return this.f4417d.cancel(z10);
        }

        public V get() throws ExecutionException, InterruptedException {
            return this.f4417d.get();
        }

        public V get(long j10, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f4417d.get(j10, timeUnit);
        }

        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f4415b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public boolean isCancelled() {
            return this.f4417d.isCancelled();
        }

        public boolean isDone() {
            return this.f4417d.isDone();
        }

        public boolean isPeriodic() {
            return false;
        }

        public void run() {
            CallbackToFutureAdapter.a andSet = this.f4414a.getAndSet((Object) null);
            if (andSet != null) {
                try {
                    andSet.c(this.f4416c.call());
                } catch (Exception e10) {
                    andSet.f(e10);
                }
            }
        }
    }

    c(@NonNull Handler handler) {
        this.f4411a = handler;
    }

    private RejectedExecutionException a() {
        return new RejectedExecutionException(this.f4411a + " is shutting down");
    }

    static ScheduledExecutorService b() {
        ScheduledExecutorService scheduledExecutorService = f4410b.get();
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            c cVar = new c(new Handler(myLooper));
            f4410b.set(cVar);
            return cVar;
        }
        throw new IllegalStateException("Current thread has no looper!");
    }

    public boolean awaitTermination(long j10, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    public void execute(@NonNull Runnable runnable) {
        if (!this.f4411a.post(runnable)) {
            throw a();
        }
    }

    public boolean isShutdown() {
        return false;
    }

    public boolean isTerminated() {
        return false;
    }

    public ScheduledFuture<?> schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
        return schedule(new b(runnable), j10, timeUnit);
    }

    @NonNull
    public <V> ScheduledFuture<V> schedule(@NonNull Callable<V> callable, long j10, @NonNull TimeUnit timeUnit) {
        long uptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        C0035c cVar = new C0035c(this.f4411a, uptimeMillis, callable);
        return this.f4411a.postAtTime(cVar, uptimeMillis) ? cVar : f.g(a());
    }

    @NonNull
    public ScheduledFuture<?> scheduleAtFixedRate(@NonNull Runnable runnable, long j10, long j11, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @NonNull
    public ScheduledFuture<?> scheduleWithFixedDelay(@NonNull Runnable runnable, long j10, long j11, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    public void shutdown() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @NonNull
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }
}
