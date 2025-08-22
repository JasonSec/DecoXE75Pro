package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.g;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.b;

public final class z<T> extends io.reactivex.z<T> {

    /* renamed from: a  reason: collision with root package name */
    final g f88178a;

    static final class a extends b<Void> implements d {

        /* renamed from: a  reason: collision with root package name */
        final g0<?> f88179a;

        /* renamed from: b  reason: collision with root package name */
        io.reactivex.disposables.b f88180b;

        a(g0<?> g0Var) {
            this.f88179a = g0Var;
        }

        /* renamed from: a */
        public Void poll() throws Exception {
            return null;
        }

        public void clear() {
        }

        public void dispose() {
            this.f88180b.dispose();
        }

        public boolean isDisposed() {
            return this.f88180b.isDisposed();
        }

        public boolean isEmpty() {
            return true;
        }

        public void onComplete() {
            this.f88179a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88179a.onError(th2);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f88180b, bVar)) {
                this.f88180b = bVar;
                this.f88179a.onSubscribe(this);
            }
        }

        public int requestFusion(int i10) {
            return i10 & 2;
        }
    }

    public z(g gVar) {
        this.f88178a = gVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f88178a.e(new a(g0Var));
    }
}
