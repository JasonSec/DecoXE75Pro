package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import ol.g;
import ol.o;

public final class ObservableUsing<T, D> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends D> f89453a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super D, ? extends e0<? extends T>> f89454b;

    /* renamed from: c  reason: collision with root package name */
    final g<? super D> f89455c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f89456d;

    static final class UsingObserver<T, D> extends AtomicBoolean implements g0<T>, b {
        private static final long serialVersionUID = 5904473792286235046L;
        final g<? super D> disposer;
        final g0<? super T> downstream;
        final boolean eager;
        final D resource;
        b upstream;

        UsingObserver(g0<? super T> g0Var, D d10, g<? super D> gVar, boolean z10) {
            this.downstream = g0Var;
            this.resource = d10;
            this.disposer = gVar;
            this.eager = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }

        public void dispose() {
            a();
            this.upstream.dispose();
        }

        public boolean isDisposed() {
            return get();
        }

        public void onComplete() {
            if (this.eager) {
                if (compareAndSet(false, true)) {
                    try {
                        this.disposer.accept(this.resource);
                    } catch (Throwable th2) {
                        a.b(th2);
                        this.downstream.onError(th2);
                        return;
                    }
                }
                this.upstream.dispose();
                this.downstream.onComplete();
                return;
            }
            this.downstream.onComplete();
            this.upstream.dispose();
            a();
        }

        public void onError(Throwable th2) {
            if (this.eager) {
                if (compareAndSet(false, true)) {
                    try {
                        this.disposer.accept(this.resource);
                    } catch (Throwable th3) {
                        a.b(th3);
                        th2 = new CompositeException(th2, th3);
                    }
                }
                this.upstream.dispose();
                this.downstream.onError(th2);
                return;
            }
            this.downstream.onError(th2);
            this.upstream.dispose();
            a();
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableUsing(Callable<? extends D> callable, o<? super D, ? extends e0<? extends T>> oVar, g<? super D> gVar, boolean z10) {
        this.f89453a = callable;
        this.f89454b = oVar;
        this.f89455c = gVar;
        this.f89456d = z10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        try {
            Object call = this.f89453a.call();
            try {
                ((e0) io.reactivex.internal.functions.a.g(this.f89454b.apply(call), "The sourceSupplier returned a null ObservableSource")).subscribe(new UsingObserver(g0Var, call, this.f89455c, this.f89456d));
            } catch (Throwable th2) {
                a.b(th2);
                EmptyDisposable.error((Throwable) new CompositeException(th, th2), (g0<?>) g0Var);
            }
        } catch (Throwable th3) {
            a.b(th3);
            EmptyDisposable.error(th3, (g0<?>) g0Var);
        }
    }
}
