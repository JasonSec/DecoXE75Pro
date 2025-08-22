package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.futures.g;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

@RequiresApi(21)
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final m.a<?, ?> f4443a = new b();

    class a implements a<I, O> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m.a f4444a;

        a(m.a aVar) {
            this.f4444a = aVar;
        }

        @NonNull
        public e3.a<O> apply(I i10) {
            return f.h(this.f4444a.apply(i10));
        }
    }

    class b implements m.a<Object, Object> {
        b() {
        }

        public Object apply(Object obj) {
            return obj;
        }
    }

    class c implements c<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f4445a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m.a f4446b;

        c(CallbackToFutureAdapter.a aVar, m.a aVar2) {
            this.f4445a = aVar;
            this.f4446b = aVar2;
        }

        public void a(@NonNull Throwable th2) {
            this.f4445a.f(th2);
        }

        public void onSuccess(@Nullable I i10) {
            try {
                this.f4445a.c(this.f4446b.apply(i10));
            } catch (Throwable th2) {
                this.f4445a.f(th2);
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e3.a f4447a;

        d(e3.a aVar) {
            this.f4447a = aVar;
        }

        public void run() {
            this.f4447a.cancel(true);
        }
    }

    private static final class e<V> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final Future<V> f4448a;

        /* renamed from: b  reason: collision with root package name */
        final c<? super V> f4449b;

        e(Future<V> future, c<? super V> cVar) {
            this.f4448a = future;
            this.f4449b = cVar;
        }

        public void run() {
            try {
                this.f4449b.onSuccess(f.d(this.f4448a));
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    this.f4449b.a(e10);
                } else {
                    this.f4449b.a(cause);
                }
            } catch (Error | RuntimeException e11) {
                this.f4449b.a(e11);
            }
        }

        public String toString() {
            return e.class.getSimpleName() + AppInfo.f17638o + this.f4449b;
        }
    }

    private f() {
    }

    public static <V> void b(@NonNull e3.a<V> aVar, @NonNull c<? super V> cVar, @NonNull Executor executor) {
        r.l(cVar);
        aVar.addListener(new e(aVar, cVar), executor);
    }

    @NonNull
    public static <V> e3.a<List<V>> c(@NonNull Collection<? extends e3.a<? extends V>> collection) {
        return new h(new ArrayList(collection), true, androidx.camera.core.impl.utils.executor.a.a());
    }

    @Nullable
    public static <V> V d(@NonNull Future<V> future) throws ExecutionException {
        boolean isDone = future.isDone();
        r.o(isDone, "Future was expected to be done, " + future);
        return e(future);
    }

    @Nullable
    public static <V> V e(@NonNull Future<V> future) throws ExecutionException {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    @NonNull
    public static <V> e3.a<V> f(@NonNull Throwable th2) {
        return new g.a(th2);
    }

    @NonNull
    public static <V> ScheduledFuture<V> g(@NonNull Throwable th2) {
        return new g.b(th2);
    }

    @NonNull
    public static <V> e3.a<V> h(@Nullable V v10) {
        return v10 == null ? g.a() : new g.c(v10);
    }

    @NonNull
    public static <V> e3.a<V> j(@NonNull e3.a<V> aVar) {
        r.l(aVar);
        return aVar.isDone() ? aVar : CallbackToFutureAdapter.a(new e(aVar));
    }

    public static <V> void k(@NonNull e3.a<V> aVar, @NonNull CallbackToFutureAdapter.a<V> aVar2) {
        l(aVar, f4443a, aVar2, androidx.camera.core.impl.utils.executor.a.a());
    }

    public static <I, O> void l(@NonNull e3.a<I> aVar, @NonNull m.a<? super I, ? extends O> aVar2, @NonNull CallbackToFutureAdapter.a<O> aVar3, @NonNull Executor executor) {
        m(true, aVar, aVar2, aVar3, executor);
    }

    /* access modifiers changed from: private */
    public static <I, O> void m(boolean z10, @NonNull e3.a<I> aVar, @NonNull m.a<? super I, ? extends O> aVar2, @NonNull CallbackToFutureAdapter.a<O> aVar3, @NonNull Executor executor) {
        r.l(aVar);
        r.l(aVar2);
        r.l(aVar3);
        r.l(executor);
        b(aVar, new c(aVar3, aVar2), executor);
        if (z10) {
            aVar3.a(new d(aVar), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    @NonNull
    public static <V> e3.a<List<V>> n(@NonNull Collection<? extends e3.a<? extends V>> collection) {
        return new h(new ArrayList(collection), false, androidx.camera.core.impl.utils.executor.a.a());
    }

    @NonNull
    public static <I, O> e3.a<O> o(@NonNull e3.a<I> aVar, @NonNull m.a<? super I, ? extends O> aVar2, @NonNull Executor executor) {
        r.l(aVar2);
        return p(aVar, new a(aVar2), executor);
    }

    @NonNull
    public static <I, O> e3.a<O> p(@NonNull e3.a<I> aVar, @NonNull a<? super I, ? extends O> aVar2, @NonNull Executor executor) {
        b bVar = new b(aVar2, aVar);
        aVar.addListener(bVar, executor);
        return bVar;
    }
}
