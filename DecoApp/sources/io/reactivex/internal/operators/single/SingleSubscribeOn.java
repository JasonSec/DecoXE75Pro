package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleSubscribeOn<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90033a;

    /* renamed from: b  reason: collision with root package name */
    final h0 f90034b;

    static final class SubscribeOnObserver<T> extends AtomicReference<b> implements l0<T>, b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final l0<? super T> downstream;
        final o0<? extends T> source;
        final SequentialDisposable task = new SequentialDisposable();

        SubscribeOnObserver(l0<? super T> l0Var, o0<? extends T> o0Var) {
            this.downstream = l0Var;
            this.source = o0Var;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
        }

        public void run() {
            this.source.a(this);
        }
    }

    public SingleSubscribeOn(o0<? extends T> o0Var, h0 h0Var) {
        this.f90033a = o0Var;
        this.f90034b = h0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(l0Var, this.f90033a);
        l0Var.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.f90034b.scheduleDirect(subscribeOnObserver));
    }
}
