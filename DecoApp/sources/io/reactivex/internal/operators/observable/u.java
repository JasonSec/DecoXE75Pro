package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.z;

public final class u<T, U> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<? extends T> f89788a;

    /* renamed from: b  reason: collision with root package name */
    final e0<U> f89789b;

    final class a implements g0<U> {

        /* renamed from: a  reason: collision with root package name */
        final SequentialDisposable f89790a;

        /* renamed from: b  reason: collision with root package name */
        final g0<? super T> f89791b;

        /* renamed from: c  reason: collision with root package name */
        boolean f89792c;

        /* renamed from: io.reactivex.internal.operators.observable.u$a$a  reason: collision with other inner class name */
        final class C0554a implements g0<T> {
            C0554a() {
            }

            public void onComplete() {
                a.this.f89791b.onComplete();
            }

            public void onError(Throwable th2) {
                a.this.f89791b.onError(th2);
            }

            public void onNext(T t10) {
                a.this.f89791b.onNext(t10);
            }

            public void onSubscribe(b bVar) {
                a.this.f89790a.update(bVar);
            }
        }

        a(SequentialDisposable sequentialDisposable, g0<? super T> g0Var) {
            this.f89790a = sequentialDisposable;
            this.f89791b = g0Var;
        }

        public void onComplete() {
            if (!this.f89792c) {
                this.f89792c = true;
                u.this.f89788a.subscribe(new C0554a());
            }
        }

        public void onError(Throwable th2) {
            if (this.f89792c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89792c = true;
            this.f89791b.onError(th2);
        }

        public void onNext(U u10) {
            onComplete();
        }

        public void onSubscribe(b bVar) {
            this.f89790a.update(bVar);
        }
    }

    public u(e0<? extends T> e0Var, e0<U> e0Var2) {
        this.f89788a = e0Var;
        this.f89789b = e0Var2;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        g0Var.onSubscribe(sequentialDisposable);
        this.f89789b.subscribe(new a(sequentialDisposable, g0Var));
    }
}
