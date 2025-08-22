package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.g;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class ObservableRetryWhen<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super z<Throwable>, ? extends e0<?>> f89377b;

    static final class RepeatWhenObserver<T> extends AtomicInteger implements g0<T>, b {
        private static final long serialVersionUID = 802743776666017014L;
        volatile boolean active;
        final g0<? super T> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final RepeatWhenObserver<T>.InnerRepeatObserver inner = new InnerRepeatObserver();
        final c<Throwable> signaller;
        final e0<T> source;
        final AtomicReference<b> upstream = new AtomicReference<>();
        final AtomicInteger wip = new AtomicInteger();

        final class InnerRepeatObserver extends AtomicReference<b> implements g0<Object> {
            private static final long serialVersionUID = 3254781284376480842L;

            InnerRepeatObserver() {
            }

            public void onComplete() {
                RepeatWhenObserver.this.a();
            }

            public void onError(Throwable th2) {
                RepeatWhenObserver.this.b(th2);
            }

            public void onNext(Object obj) {
                RepeatWhenObserver.this.c();
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        RepeatWhenObserver(g0<? super T> g0Var, c<Throwable> cVar, e0<T> e0Var) {
            this.downstream = g0Var;
            this.signaller = cVar;
            this.source = e0Var;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            DisposableHelper.dispose(this.upstream);
            g.a(this.downstream, this, this.error);
        }

        /* access modifiers changed from: package-private */
        public void b(Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            g.c(this.downstream, th2, this, this.error);
        }

        /* access modifiers changed from: package-private */
        public void c() {
            d();
        }

        /* access modifiers changed from: package-private */
        public void d() {
            if (this.wip.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.active) {
                        this.active = true;
                        this.source.subscribe(this);
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.inner);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        public void onComplete() {
            DisposableHelper.dispose(this.inner);
            g.a(this.downstream, this, this.error);
        }

        public void onError(Throwable th2) {
            DisposableHelper.replace(this.upstream, (b) null);
            this.active = false;
            this.signaller.onNext(th2);
        }

        public void onNext(T t10) {
            g.e(this.downstream, t10, this, this.error);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this.upstream, bVar);
        }
    }

    public ObservableRetryWhen(e0<T> e0Var, o<? super z<Throwable>, ? extends e0<?>> oVar) {
        super(e0Var);
        this.f89377b = oVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        c j10 = PublishSubject.l().j();
        try {
            e0 e0Var = (e0) a.g(this.f89377b.apply(j10), "The handler returned a null ObservableSource");
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(g0Var, j10, this.f89489a);
            g0Var.onSubscribe(repeatWhenObserver);
            e0Var.subscribe(repeatWhenObserver.inner);
            repeatWhenObserver.d();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
