package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.SequentialDisposable;

public final class p1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final e0<? extends T> f89725b;

    static final class a<T> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89726a;

        /* renamed from: b  reason: collision with root package name */
        final e0<? extends T> f89727b;

        /* renamed from: c  reason: collision with root package name */
        final SequentialDisposable f89728c = new SequentialDisposable();

        /* renamed from: d  reason: collision with root package name */
        boolean f89729d = true;

        a(g0<? super T> g0Var, e0<? extends T> e0Var) {
            this.f89726a = g0Var;
            this.f89727b = e0Var;
        }

        public void onComplete() {
            if (this.f89729d) {
                this.f89729d = false;
                this.f89727b.subscribe(this);
                return;
            }
            this.f89726a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89726a.onError(th2);
        }

        public void onNext(T t10) {
            if (this.f89729d) {
                this.f89729d = false;
            }
            this.f89726a.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            this.f89728c.update(bVar);
        }
    }

    public p1(e0<T> e0Var, e0<? extends T> e0Var2) {
        super(e0Var);
        this.f89725b = e0Var2;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        a aVar = new a(g0Var, this.f89725b);
        g0Var.onSubscribe(aVar.f89728c);
        this.f89489a.subscribe(aVar);
    }
}
