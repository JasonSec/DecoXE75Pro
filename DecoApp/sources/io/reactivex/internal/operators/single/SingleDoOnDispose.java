package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicReference;
import ol.a;

public final class SingleDoOnDispose<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90007a;

    /* renamed from: b  reason: collision with root package name */
    final a f90008b;

    static final class DoOnDisposeObserver<T> extends AtomicReference<a> implements l0<T>, b {
        private static final long serialVersionUID = -8583764624474935784L;
        final l0<? super T> downstream;
        b upstream;

        DoOnDisposeObserver(l0<? super T> l0Var, a aVar) {
            this.downstream = l0Var;
            lazySet(aVar);
        }

        public void dispose() {
            a aVar = (a) getAndSet((Object) null);
            if (aVar != null) {
                try {
                    aVar.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
                this.upstream.dispose();
            }
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
        }
    }

    public SingleDoOnDispose(o0<T> o0Var, a aVar) {
        this.f90007a = o0Var;
        this.f90008b = aVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90007a.a(new DoOnDisposeObserver(l0Var, this.f90008b));
    }
}
