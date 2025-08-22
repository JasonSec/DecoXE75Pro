package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import ol.a;
import pl.j;

public final class ObservableDoFinally<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final a f89239b;

    static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements g0<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final g0<? super T> downstream;
        final a onFinally;

        /* renamed from: qd  reason: collision with root package name */
        j<T> f89240qd;
        boolean syncFused;
        b upstream;

        DoFinallyObserver(g0<? super T> g0Var, a aVar) {
            this.downstream = g0Var;
            this.onFinally = aVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }

        public void clear() {
            this.f89240qd.clear();
        }

        public void dispose() {
            this.upstream.dispose();
            a();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public boolean isEmpty() {
            return this.f89240qd.isEmpty();
        }

        public void onComplete() {
            this.downstream.onComplete();
            a();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            a();
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof j) {
                    this.f89240qd = (j) bVar;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Nullable
        public T poll() throws Exception {
            T poll = this.f89240qd.poll();
            if (poll == null && this.syncFused) {
                a();
            }
            return poll;
        }

        public int requestFusion(int i10) {
            j<T> jVar = this.f89240qd;
            boolean z10 = false;
            if (jVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int requestFusion = jVar.requestFusion(i10);
            if (requestFusion != 0) {
                if (requestFusion == 1) {
                    z10 = true;
                }
                this.syncFused = z10;
            }
            return requestFusion;
        }
    }

    public ObservableDoFinally(e0<T> e0Var, a aVar) {
        super(e0Var);
        this.f89239b = aVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new DoFinallyObserver(g0Var, this.f89239b));
    }
}
