package io.reactivex.subjects;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.a;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class UnicastSubject<T> extends c<T> {

    /* renamed from: a  reason: collision with root package name */
    final a<T> f90550a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<g0<? super T>> f90551b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<Runnable> f90552c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f90553d;

    /* renamed from: e  reason: collision with root package name */
    volatile boolean f90554e;

    /* renamed from: f  reason: collision with root package name */
    volatile boolean f90555f;

    /* renamed from: g  reason: collision with root package name */
    Throwable f90556g;

    /* renamed from: h  reason: collision with root package name */
    final AtomicBoolean f90557h;

    /* renamed from: i  reason: collision with root package name */
    final BasicIntQueueDisposable<T> f90558i;

    /* renamed from: j  reason: collision with root package name */
    boolean f90559j;

    final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        private static final long serialVersionUID = 7926949470189395511L;

        UnicastQueueDisposable() {
        }

        public void clear() {
            UnicastSubject.this.f90550a.clear();
        }

        public void dispose() {
            if (!UnicastSubject.this.f90554e) {
                UnicastSubject.this.f90554e = true;
                UnicastSubject.this.p();
                UnicastSubject.this.f90551b.lazySet((Object) null);
                if (UnicastSubject.this.f90558i.getAndIncrement() == 0) {
                    UnicastSubject.this.f90551b.lazySet((Object) null);
                    UnicastSubject unicastSubject = UnicastSubject.this;
                    if (!unicastSubject.f90559j) {
                        unicastSubject.f90550a.clear();
                    }
                }
            }
        }

        public boolean isDisposed() {
            return UnicastSubject.this.f90554e;
        }

        public boolean isEmpty() {
            return UnicastSubject.this.f90550a.isEmpty();
        }

        @Nullable
        public T poll() throws Exception {
            return UnicastSubject.this.f90550a.poll();
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            UnicastSubject.this.f90559j = true;
            return 2;
        }
    }

    UnicastSubject(int i10, Runnable runnable) {
        this(i10, runnable, true);
    }

    UnicastSubject(int i10, Runnable runnable, boolean z10) {
        this.f90550a = new a<>(io.reactivex.internal.functions.a.h(i10, "capacityHint"));
        this.f90552c = new AtomicReference<>(io.reactivex.internal.functions.a.g(runnable, "onTerminate"));
        this.f90553d = z10;
        this.f90551b = new AtomicReference<>();
        this.f90557h = new AtomicBoolean();
        this.f90558i = new UnicastQueueDisposable();
    }

    UnicastSubject(int i10, boolean z10) {
        this.f90550a = new a<>(io.reactivex.internal.functions.a.h(i10, "capacityHint"));
        this.f90552c = new AtomicReference<>();
        this.f90553d = z10;
        this.f90551b = new AtomicReference<>();
        this.f90557h = new AtomicBoolean();
        this.f90558i = new UnicastQueueDisposable();
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> k() {
        return new UnicastSubject<>(z.bufferSize(), true);
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> l(int i10) {
        return new UnicastSubject<>(i10, true);
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> m(int i10, Runnable runnable) {
        return new UnicastSubject<>(i10, runnable, true);
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> n(int i10, Runnable runnable, boolean z10) {
        return new UnicastSubject<>(i10, runnable, z10);
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> o(boolean z10) {
        return new UnicastSubject<>(z.bufferSize(), z10);
    }

    @Nullable
    public Throwable f() {
        if (this.f90555f) {
            return this.f90556g;
        }
        return null;
    }

    public boolean g() {
        return this.f90555f && this.f90556g == null;
    }

    public boolean h() {
        return this.f90551b.get() != null;
    }

    public boolean i() {
        return this.f90555f && this.f90556g != null;
    }

    public void onComplete() {
        if (!this.f90555f && !this.f90554e) {
            this.f90555f = true;
            p();
            q();
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90555f || this.f90554e) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f90556g = th2;
        this.f90555f = true;
        p();
        q();
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f90555f && !this.f90554e) {
            this.f90550a.offer(t10);
            q();
        }
    }

    public void onSubscribe(b bVar) {
        if (this.f90555f || this.f90554e) {
            bVar.dispose();
        }
    }

    /* access modifiers changed from: package-private */
    public void p() {
        Runnable runnable = this.f90552c.get();
        if (runnable != null && o.a(this.f90552c, runnable, (Object) null)) {
            runnable.run();
        }
    }

    /* access modifiers changed from: package-private */
    public void q() {
        if (this.f90558i.getAndIncrement() == 0) {
            g0 g0Var = this.f90551b.get();
            int i10 = 1;
            while (g0Var == null) {
                i10 = this.f90558i.addAndGet(-i10);
                if (i10 != 0) {
                    g0Var = this.f90551b.get();
                } else {
                    return;
                }
            }
            if (this.f90559j) {
                r(g0Var);
            } else {
                s(g0Var);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void r(g0<? super T> g0Var) {
        a<T> aVar = this.f90550a;
        int i10 = 1;
        boolean z10 = !this.f90553d;
        while (!this.f90554e) {
            boolean z11 = this.f90555f;
            if (!z10 || !z11 || !u(aVar, g0Var)) {
                g0Var.onNext(null);
                if (z11) {
                    t(g0Var);
                    return;
                }
                i10 = this.f90558i.addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            } else {
                return;
            }
        }
        this.f90551b.lazySet((Object) null);
    }

    /* access modifiers changed from: package-private */
    public void s(g0<? super T> g0Var) {
        a<T> aVar = this.f90550a;
        boolean z10 = !this.f90553d;
        boolean z11 = true;
        int i10 = 1;
        while (!this.f90554e) {
            boolean z12 = this.f90555f;
            T poll = this.f90550a.poll();
            boolean z13 = poll == null;
            if (z12) {
                if (z10 && z11) {
                    if (!u(aVar, g0Var)) {
                        z11 = false;
                    } else {
                        return;
                    }
                }
                if (z13) {
                    t(g0Var);
                    return;
                }
            }
            if (z13) {
                i10 = this.f90558i.addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            } else {
                g0Var.onNext(poll);
            }
        }
        this.f90551b.lazySet((Object) null);
        aVar.clear();
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        if (this.f90557h.get() || !this.f90557h.compareAndSet(false, true)) {
            EmptyDisposable.error((Throwable) new IllegalStateException("Only a single observer allowed."), (g0<?>) g0Var);
            return;
        }
        g0Var.onSubscribe(this.f90558i);
        this.f90551b.lazySet(g0Var);
        if (this.f90554e) {
            this.f90551b.lazySet((Object) null);
        } else {
            q();
        }
    }

    /* access modifiers changed from: package-private */
    public void t(g0<? super T> g0Var) {
        this.f90551b.lazySet((Object) null);
        Throwable th2 = this.f90556g;
        if (th2 != null) {
            g0Var.onError(th2);
        } else {
            g0Var.onComplete();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean u(pl.o<T> oVar, g0<? super T> g0Var) {
        Throwable th2 = this.f90556g;
        if (th2 == null) {
            return false;
        }
        this.f90551b.lazySet((Object) null);
        oVar.clear();
        g0Var.onError(th2);
        return true;
    }
}
