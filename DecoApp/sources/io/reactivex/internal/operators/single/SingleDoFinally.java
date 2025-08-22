package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicInteger;
import ol.a;

public final class SingleDoFinally<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90005a;

    /* renamed from: b  reason: collision with root package name */
    final a f90006b;

    static final class DoFinallyObserver<T> extends AtomicInteger implements l0<T>, b {
        private static final long serialVersionUID = 4109457741734051389L;
        final l0<? super T> downstream;
        final a onFinally;
        b upstream;

        DoFinallyObserver(l0<? super T> l0Var, a aVar) {
            this.downstream = l0Var;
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

        public void dispose() {
            this.upstream.dispose();
            a();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
            a();
        }
    }

    public SingleDoFinally(o0<T> o0Var, a aVar) {
        this.f90005a = o0Var;
        this.f90006b = aVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90005a.a(new DoFinallyObserver(l0Var, this.f90006b));
    }
}
