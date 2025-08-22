package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.y1;
import androidx.core.util.r;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@RequiresApi(21)
abstract class g<V> implements e3.a<V> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4450a = "ImmediateFuture";

    static class a<V> extends g<V> {
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f4451b;

        a(@NonNull Throwable th2) {
            this.f4451b = th2;
        }

        @Nullable
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f4451b);
        }

        @NonNull
        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f4451b + "]]";
        }
    }

    static final class b<V> extends a<V> implements ScheduledFuture<V> {
        b(@NonNull Throwable th2) {
            super(th2);
        }

        /* renamed from: c */
        public int compareTo(@NonNull Delayed delayed) {
            return -1;
        }

        public long getDelay(@NonNull TimeUnit timeUnit) {
            return 0;
        }
    }

    static final class c<V> extends g<V> {

        /* renamed from: c  reason: collision with root package name */
        static final g<Object> f4452c = new c((Object) null);
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final V f4453b;

        c(@Nullable V v10) {
            this.f4453b = v10;
        }

        @Nullable
        public V get() {
            return this.f4453b;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f4453b + "]]";
        }
    }

    g() {
    }

    public static <V> e3.a<V> a() {
        return c.f4452c;
    }

    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        r.l(runnable);
        r.l(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            y1.d(f4450a, "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    public boolean cancel(boolean z10) {
        return false;
    }

    @Nullable
    public abstract V get() throws ExecutionException;

    @Nullable
    public V get(long j10, @NonNull TimeUnit timeUnit) throws ExecutionException {
        r.l(timeUnit);
        return get();
    }

    public boolean isCancelled() {
        return false;
    }

    public boolean isDone() {
        return true;
    }
}
