package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;

public final class r1<T> extends a<T, T> {

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89755a;

        /* renamed from: b  reason: collision with root package name */
        b f89756b;

        /* renamed from: c  reason: collision with root package name */
        T f89757c;

        a(g0<? super T> g0Var) {
            this.f89755a = g0Var;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            T t10 = this.f89757c;
            if (t10 != null) {
                this.f89757c = null;
                this.f89755a.onNext(t10);
            }
            this.f89755a.onComplete();
        }

        public void dispose() {
            this.f89757c = null;
            this.f89756b.dispose();
        }

        public boolean isDisposed() {
            return this.f89756b.isDisposed();
        }

        public void onComplete() {
            a();
        }

        public void onError(Throwable th2) {
            this.f89757c = null;
            this.f89755a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89757c = t10;
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89756b, bVar)) {
                this.f89756b = bVar;
                this.f89755a.onSubscribe(this);
            }
        }
    }

    public r1(e0<T> e0Var) {
        super(e0Var);
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var));
    }
}
