package retrofit2.adapter.rxjava2;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.g0;
import io.reactivex.z;
import retrofit2.d;
import retrofit2.s;

final class b<T> extends z<s<T>> {

    /* renamed from: a  reason: collision with root package name */
    private final retrofit2.b<T> f103680a;

    private static final class a<T> implements io.reactivex.disposables.b, d<T> {

        /* renamed from: a  reason: collision with root package name */
        private final retrofit2.b<?> f103681a;

        /* renamed from: b  reason: collision with root package name */
        private final g0<? super s<T>> f103682b;

        /* renamed from: c  reason: collision with root package name */
        private volatile boolean f103683c;

        /* renamed from: d  reason: collision with root package name */
        boolean f103684d = false;

        a(retrofit2.b<?> bVar, g0<? super s<T>> g0Var) {
            this.f103681a = bVar;
            this.f103682b = g0Var;
        }

        public void a(retrofit2.b<T> bVar, Throwable th2) {
            if (!bVar.v1()) {
                try {
                    this.f103682b.onError(th2);
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    io.reactivex.plugins.a.Y(new CompositeException(th2, th3));
                }
            }
        }

        public void b(retrofit2.b<T> bVar, s<T> sVar) {
            if (!this.f103683c) {
                try {
                    this.f103682b.onNext(sVar);
                    if (!this.f103683c) {
                        this.f103684d = true;
                        this.f103682b.onComplete();
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.plugins.a.Y(new CompositeException(th, th2));
                }
            }
        }

        public void dispose() {
            this.f103683c = true;
            this.f103681a.cancel();
        }

        public boolean isDisposed() {
            return this.f103683c;
        }
    }

    b(retrofit2.b<T> bVar) {
        this.f103680a = bVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super s<T>> g0Var) {
        retrofit2.b<T> clone = this.f103680a.clone();
        a aVar = new a(clone, g0Var);
        g0Var.onSubscribe(aVar);
        if (!aVar.isDisposed()) {
            clone.p3(aVar);
        }
    }
}
