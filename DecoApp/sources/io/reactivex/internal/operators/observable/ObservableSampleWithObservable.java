package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.l;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSampleWithObservable<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final e0<?> f89382b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89383c;

    static final class SampleMainEmitLast<T> extends SampleMainObserver<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        volatile boolean done;
        final AtomicInteger wip = new AtomicInteger();

        SampleMainEmitLast(g0<? super T> g0Var, e0<?> e0Var) {
            super(g0Var, e0Var);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                c();
                this.downstream.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (this.wip.getAndIncrement() == 0) {
                do {
                    boolean z10 = this.done;
                    c();
                    if (z10) {
                        this.downstream.onComplete();
                        return;
                    }
                } while (this.wip.decrementAndGet() != 0);
            }
        }
    }

    static final class SampleMainNoLast<T> extends SampleMainObserver<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        SampleMainNoLast(g0<? super T> g0Var, e0<?> e0Var) {
            super(g0Var, e0Var);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.downstream.onComplete();
        }

        /* access modifiers changed from: package-private */
        public void e() {
            c();
        }
    }

    static abstract class SampleMainObserver<T> extends AtomicReference<T> implements g0<T>, b {
        private static final long serialVersionUID = -3517602651313910099L;
        final g0<? super T> downstream;
        final AtomicReference<b> other = new AtomicReference<>();
        final e0<?> sampler;
        b upstream;

        SampleMainObserver(g0<? super T> g0Var, e0<?> e0Var) {
            this.downstream = g0Var;
            this.sampler = e0Var;
        }

        public void a() {
            this.upstream.dispose();
            b();
        }

        /* access modifiers changed from: package-private */
        public abstract void b();

        /* access modifiers changed from: package-private */
        public void c() {
            Object andSet = getAndSet((Object) null);
            if (andSet != null) {
                this.downstream.onNext(andSet);
            }
        }

        public void d(Throwable th2) {
            this.upstream.dispose();
            this.downstream.onError(th2);
        }

        public void dispose() {
            DisposableHelper.dispose(this.other);
            this.upstream.dispose();
        }

        /* access modifiers changed from: package-private */
        public abstract void e();

        /* access modifiers changed from: package-private */
        public boolean f(b bVar) {
            return DisposableHelper.setOnce(this.other, bVar);
        }

        public boolean isDisposed() {
            return this.other.get() == DisposableHelper.DISPOSED;
        }

        public void onComplete() {
            DisposableHelper.dispose(this.other);
            b();
        }

        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            lazySet(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
                if (this.other.get() == null) {
                    this.sampler.subscribe(new a(this));
                }
            }
        }
    }

    static final class a<T> implements g0<Object> {

        /* renamed from: a  reason: collision with root package name */
        final SampleMainObserver<T> f89384a;

        a(SampleMainObserver<T> sampleMainObserver) {
            this.f89384a = sampleMainObserver;
        }

        public void onComplete() {
            this.f89384a.a();
        }

        public void onError(Throwable th2) {
            this.f89384a.d(th2);
        }

        public void onNext(Object obj) {
            this.f89384a.e();
        }

        public void onSubscribe(b bVar) {
            this.f89384a.f(bVar);
        }
    }

    public ObservableSampleWithObservable(e0<T> e0Var, e0<?> e0Var2, boolean z10) {
        super(e0Var);
        this.f89382b = e0Var2;
        this.f89383c = z10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        e0<T> e0Var;
        g0 g0Var2;
        l lVar = new l(g0Var);
        if (this.f89383c) {
            e0Var = this.f89489a;
            g0Var2 = new SampleMainEmitLast(lVar, this.f89382b);
        } else {
            e0Var = this.f89489a;
            g0Var2 = new SampleMainNoLast(lVar, this.f89382b);
        }
        e0Var.subscribe(g0Var2);
    }
}
