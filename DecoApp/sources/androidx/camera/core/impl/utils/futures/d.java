package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@RequiresApi(21)
public class d<V> implements e3.a<V> {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final e3.a<V> f4439a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    CallbackToFutureAdapter.a<V> f4440b;

    class a implements CallbackToFutureAdapter.b<V> {
        a() {
        }

        public Object a(@NonNull CallbackToFutureAdapter.a<V> aVar) {
            r.o(d.this.f4440b == null, "The result can only set once!");
            d.this.f4440b = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    d() {
        this.f4439a = CallbackToFutureAdapter.a(new a());
    }

    d(@NonNull e3.a<V> aVar) {
        this.f4439a = (e3.a) r.l(aVar);
    }

    @NonNull
    public static <V> d<V> b(@NonNull e3.a<V> aVar) {
        return aVar instanceof d ? (d) aVar : new d<>(aVar);
    }

    public final void a(@NonNull c<? super V> cVar, @NonNull Executor executor) {
        f.b(this, cVar, executor);
    }

    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.f4439a.addListener(runnable, executor);
    }

    /* access modifiers changed from: package-private */
    public boolean c(@Nullable V v10) {
        CallbackToFutureAdapter.a<V> aVar = this.f4440b;
        if (aVar != null) {
            return aVar.c(v10);
        }
        return false;
    }

    public boolean cancel(boolean z10) {
        return this.f4439a.cancel(z10);
    }

    /* access modifiers changed from: package-private */
    public boolean d(@NonNull Throwable th2) {
        CallbackToFutureAdapter.a<V> aVar = this.f4440b;
        if (aVar != null) {
            return aVar.f(th2);
        }
        return false;
    }

    @NonNull
    public final <T> d<T> e(@NonNull m.a<? super V, T> aVar, @NonNull Executor executor) {
        return (d) f.o(this, aVar, executor);
    }

    @NonNull
    public final <T> d<T> f(@NonNull a<? super V, T> aVar, @NonNull Executor executor) {
        return (d) f.p(this, aVar, executor);
    }

    @Nullable
    public V get() throws InterruptedException, ExecutionException {
        return this.f4439a.get();
    }

    @Nullable
    public V get(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f4439a.get(j10, timeUnit);
    }

    public boolean isCancelled() {
        return this.f4439a.isCancelled();
    }

    public boolean isDone() {
        return this.f4439a.isDone();
    }
}
