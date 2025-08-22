package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

public final class w<T> extends a<T, T> {

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        g0<? super T> f89821a;

        /* renamed from: b  reason: collision with root package name */
        b f89822b;

        a(g0<? super T> g0Var) {
            this.f89821a = g0Var;
        }

        public void dispose() {
            b bVar = this.f89822b;
            this.f89822b = EmptyComponent.INSTANCE;
            this.f89821a = EmptyComponent.asObserver();
            bVar.dispose();
        }

        public boolean isDisposed() {
            return this.f89822b.isDisposed();
        }

        public void onComplete() {
            g0<? super T> g0Var = this.f89821a;
            this.f89822b = EmptyComponent.INSTANCE;
            this.f89821a = EmptyComponent.asObserver();
            g0Var.onComplete();
        }

        public void onError(Throwable th2) {
            g0<? super T> g0Var = this.f89821a;
            this.f89822b = EmptyComponent.INSTANCE;
            this.f89821a = EmptyComponent.asObserver();
            g0Var.onError(th2);
        }

        public void onNext(T t10) {
            this.f89821a.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89822b, bVar)) {
                this.f89822b = bVar;
                this.f89821a.onSubscribe(this);
            }
        }
    }

    public w(e0<T> e0Var) {
        super(e0Var);
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var));
    }
}
