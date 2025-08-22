package io.reactivex.internal.operators.observable;

import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import pl.d;

public final class ObservableFlatMapCompletableCompletable<T> extends a implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89250a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends g> f89251b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89252c;

    static final class FlatMapCompletableMainObserver<T> extends AtomicInteger implements b, g0<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        final boolean delayErrors;
        volatile boolean disposed;
        final io.reactivex.d downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final o<? super T, ? extends g> mapper;
        final io.reactivex.disposables.a set = new io.reactivex.disposables.a();
        b upstream;

        final class InnerObserver extends AtomicReference<b> implements io.reactivex.d, b {
            private static final long serialVersionUID = 8606673141535671828L;

            InnerObserver() {
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            public boolean isDisposed() {
                return DisposableHelper.isDisposed((b) get());
            }

            public void onComplete() {
                FlatMapCompletableMainObserver.this.a(this);
            }

            public void onError(Throwable th2) {
                FlatMapCompletableMainObserver.this.b(this, th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        FlatMapCompletableMainObserver(io.reactivex.d dVar, o<? super T, ? extends g> oVar, boolean z10) {
            this.downstream = dVar;
            this.mapper = oVar;
            this.delayErrors = z10;
            lazySet(1);
        }

        /* access modifiers changed from: package-private */
        public void a(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver) {
            this.set.c(innerObserver);
            onComplete();
        }

        /* access modifiers changed from: package-private */
        public void b(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver, Throwable th2) {
            this.set.c(innerObserver);
            onError(th2);
        }

        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            this.set.dispose();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable terminate = this.errors.terminate();
                if (terminate != null) {
                    this.downstream.onError(terminate);
                } else {
                    this.downstream.onComplete();
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                if (!this.delayErrors) {
                    dispose();
                    if (getAndSet(0) <= 0) {
                        return;
                    }
                } else if (decrementAndGet() != 0) {
                    return;
                }
                this.downstream.onError(this.errors.terminate());
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            try {
                g gVar = (g) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.disposed && this.set.b(innerObserver)) {
                    gVar.e(innerObserver);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableFlatMapCompletableCompletable(e0<T> e0Var, o<? super T, ? extends g> oVar, boolean z10) {
        this.f89250a = e0Var;
        this.f89251b = oVar;
        this.f89252c = z10;
    }

    /* access modifiers changed from: protected */
    public void M0(io.reactivex.d dVar) {
        this.f89250a.subscribe(new FlatMapCompletableMainObserver(dVar, this.f89251b, this.f89252c));
    }

    public z<T> b() {
        return io.reactivex.plugins.a.R(new ObservableFlatMapCompletable(this.f89250a, this.f89251b, this.f89252c));
    }
}
