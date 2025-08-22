package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.a;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.d;

public final class MaybeEqualSingle<T> extends i0<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final w<? extends T> f88926a;

    /* renamed from: b  reason: collision with root package name */
    final w<? extends T> f88927b;

    /* renamed from: c  reason: collision with root package name */
    final d<? super T, ? super T> f88928c;

    static final class EqualCoordinator<T> extends AtomicInteger implements b {
        final l0<? super Boolean> downstream;
        final d<? super T, ? super T> isEqual;
        final EqualObserver<T> observer1 = new EqualObserver<>(this);
        final EqualObserver<T> observer2 = new EqualObserver<>(this);

        EqualCoordinator(l0<? super Boolean> l0Var, d<? super T, ? super T> dVar) {
            super(2);
            this.downstream = l0Var;
            this.isEqual = dVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (decrementAndGet() == 0) {
                Object obj = this.observer1.value;
                Object obj2 = this.observer2.value;
                if (obj == null || obj2 == null) {
                    this.downstream.onSuccess(Boolean.valueOf(obj == null && obj2 == null));
                    return;
                }
                try {
                    this.downstream.onSuccess(Boolean.valueOf(this.isEqual.a(obj, obj2)));
                } catch (Throwable th2) {
                    a.b(th2);
                    this.downstream.onError(th2);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(EqualObserver<T> equalObserver, Throwable th2) {
            if (getAndSet(0) > 0) {
                EqualObserver<T> equalObserver2 = this.observer1;
                if (equalObserver == equalObserver2) {
                    this.observer2.a();
                } else {
                    equalObserver2.a();
                }
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void c(w<? extends T> wVar, w<? extends T> wVar2) {
            wVar.a(this.observer1);
            wVar2.a(this.observer2);
        }

        public void dispose() {
            this.observer1.a();
            this.observer2.a();
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) this.observer1.get());
        }
    }

    static final class EqualObserver<T> extends AtomicReference<b> implements t<T> {
        private static final long serialVersionUID = -3031974433025990931L;
        final EqualCoordinator<T> parent;
        Object value;

        EqualObserver(EqualCoordinator<T> equalCoordinator) {
            this.parent = equalCoordinator;
        }

        public void a() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            this.parent.a();
        }

        public void onError(Throwable th2) {
            this.parent.b(this, th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void onSuccess(T t10) {
            this.value = t10;
            this.parent.a();
        }
    }

    public MaybeEqualSingle(w<? extends T> wVar, w<? extends T> wVar2, d<? super T, ? super T> dVar) {
        this.f88926a = wVar;
        this.f88927b = wVar2;
        this.f88928c = dVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(l0Var, this.f88928c);
        l0Var.onSubscribe(equalCoordinator);
        equalCoordinator.c(this.f88926a, this.f88927b);
    }
}
