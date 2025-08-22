package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.plugins.a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class SingleTakeUntil<T, U> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90035a;

    /* renamed from: b  reason: collision with root package name */
    final o<U> f90036b;

    static final class TakeUntilMainObserver<T> extends AtomicReference<b> implements l0<T>, b {
        private static final long serialVersionUID = -622603812305745221L;
        final l0<? super T> downstream;
        final TakeUntilOtherSubscriber other = new TakeUntilOtherSubscriber(this);

        TakeUntilMainObserver(l0<? super T> l0Var) {
            this.downstream = l0Var;
        }

        /* access modifiers changed from: package-private */
        public void a(Throwable th2) {
            b bVar;
            b bVar2 = (b) get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar2 == disposableHelper || (bVar = (b) getAndSet(disposableHelper)) == disposableHelper) {
                a.Y(th2);
                return;
            }
            if (bVar != null) {
                bVar.dispose();
            }
            this.downstream.onError(th2);
        }

        public void dispose() {
            DisposableHelper.dispose(this);
            this.other.a();
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onError(Throwable th2) {
            this.other.a();
            b bVar = (b) get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper || ((b) getAndSet(disposableHelper)) == disposableHelper) {
                a.Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void onSuccess(T t10) {
            this.other.a();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (((b) getAndSet(disposableHelper)) != disposableHelper) {
                this.downstream.onSuccess(t10);
            }
        }
    }

    static final class TakeUntilOtherSubscriber extends AtomicReference<q> implements io.reactivex.o<Object> {
        private static final long serialVersionUID = 5170026210238877381L;
        final TakeUntilMainObserver<?> parent;

        TakeUntilOtherSubscriber(TakeUntilMainObserver<?> takeUntilMainObserver) {
            this.parent = takeUntilMainObserver;
        }

        public void a() {
            SubscriptionHelper.cancel(this);
        }

        public void onComplete() {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.parent.a(new CancellationException());
            }
        }

        public void onError(Throwable th2) {
            this.parent.a(th2);
        }

        public void onNext(Object obj) {
            if (SubscriptionHelper.cancel(this)) {
                this.parent.a(new CancellationException());
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
        }
    }

    public SingleTakeUntil(o0<T> o0Var, o<U> oVar) {
        this.f90035a = o0Var;
        this.f90036b = oVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(l0Var);
        l0Var.onSubscribe(takeUntilMainObserver);
        this.f90036b.subscribe(takeUntilMainObserver.other);
        this.f90035a.a(takeUntilMainObserver);
    }
}
