package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.u1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi(21)
public final class o1<T> implements u1<T> {

    /* renamed from: a  reason: collision with root package name */
    final f0<b<T>> f4314a = new f0<>();
    @GuardedBy("mObservers")

    /* renamed from: b  reason: collision with root package name */
    private final Map<u1.a<? super T>, a<T>> f4315b = new HashMap();

    private static final class a<T> implements g0<b<T>> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicBoolean f4316a = new AtomicBoolean(true);

        /* renamed from: b  reason: collision with root package name */
        final u1.a<? super T> f4317b;

        /* renamed from: c  reason: collision with root package name */
        final Executor f4318c;

        a(@NonNull Executor executor, @NonNull u1.a<? super T> aVar) {
            this.f4318c = executor;
            this.f4317b = aVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(b bVar) {
            if (this.f4316a.get()) {
                if (bVar.a()) {
                    this.f4317b.a(bVar.e());
                    return;
                }
                r.l(bVar.d());
                this.f4317b.onError(bVar.d());
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f4316a.set(false);
        }

        /* renamed from: e */
        public void a(@NonNull b<T> bVar) {
            this.f4318c.execute(new n1(this, bVar));
        }
    }

    public static final class b<T> {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final T f4319a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f4320b;

        private b(@Nullable T t10, @Nullable Throwable th2) {
            this.f4319a = t10;
            this.f4320b = th2;
        }

        static <T> b<T> b(@NonNull Throwable th2) {
            return new b<>((Object) null, (Throwable) r.l(th2));
        }

        static <T> b<T> c(@Nullable T t10) {
            return new b<>(t10, (Throwable) null);
        }

        public boolean a() {
            return this.f4320b == null;
        }

        @Nullable
        public Throwable d() {
            return this.f4320b;
        }

        @Nullable
        public T e() {
            if (a()) {
                return this.f4319a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        @NonNull
        public String toString() {
            T t10;
            StringBuilder sb2;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("[Result: <");
            if (a()) {
                sb2 = new StringBuilder();
                sb2.append("Value: ");
                t10 = this.f4319a;
            } else {
                sb2 = new StringBuilder();
                sb2.append("Error: ");
                t10 = this.f4320b;
            }
            sb2.append(t10);
            sb3.append(sb2.toString());
            sb3.append(">]");
            return sb3.toString();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(a aVar, a aVar2) {
        if (aVar != null) {
            this.f4314a.o(aVar);
        }
        this.f4314a.k(aVar2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(CallbackToFutureAdapter.a aVar) {
        Throwable d10;
        b f10 = this.f4314a.f();
        if (f10 == null) {
            d10 = new IllegalStateException("Observable has not yet been initialized with a value.");
        } else if (f10.a()) {
            aVar.c(f10.e());
            return;
        } else {
            r.l(f10.d());
            d10 = f10.d();
        }
        aVar.f(d10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object k(CallbackToFutureAdapter.a aVar) throws Exception {
        androidx.camera.core.impl.utils.executor.a.e().execute(new k1(this, aVar));
        return this + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(a aVar) {
        this.f4314a.o(aVar);
    }

    @NonNull
    public e3.a<T> a() {
        return CallbackToFutureAdapter.a(new j1(this));
    }

    public void b(@NonNull Executor executor, @NonNull u1.a<? super T> aVar) {
        synchronized (this.f4315b) {
            a aVar2 = this.f4315b.get(aVar);
            if (aVar2 != null) {
                aVar2.c();
            }
            a aVar3 = new a(executor, aVar);
            this.f4315b.put(aVar, aVar3);
            androidx.camera.core.impl.utils.executor.a.e().execute(new m1(this, aVar2, aVar3));
        }
    }

    public void c(@NonNull u1.a<? super T> aVar) {
        synchronized (this.f4315b) {
            a remove = this.f4315b.remove(aVar);
            if (remove != null) {
                remove.c();
                androidx.camera.core.impl.utils.executor.a.e().execute(new l1(this, remove));
            }
        }
    }

    @NonNull
    public LiveData<b<T>> h() {
        return this.f4314a;
    }

    public void m(@NonNull Throwable th2) {
        this.f4314a.n(b.b(th2));
    }

    public void n(@Nullable T t10) {
        this.f4314a.n(b.c(t10));
    }
}
