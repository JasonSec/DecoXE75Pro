package retrofit2.adapter.rxjava2;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g0;
import io.reactivex.z;
import retrofit2.s;

final class e<T> extends z<d<T>> {

    /* renamed from: a  reason: collision with root package name */
    private final z<s<T>> f103690a;

    private static class a<R> implements g0<s<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final g0<? super d<R>> f103691a;

        a(g0<? super d<R>> g0Var) {
            this.f103691a = g0Var;
        }

        /* renamed from: a */
        public void onNext(s<R> sVar) {
            this.f103691a.onNext(d.e(sVar));
        }

        public void onComplete() {
            this.f103691a.onComplete();
        }

        public void onError(Throwable th2) {
            try {
                this.f103691a.onNext(d.b(th2));
                this.f103691a.onComplete();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                io.reactivex.plugins.a.Y(new CompositeException(th, th3));
            }
        }

        public void onSubscribe(b bVar) {
            this.f103691a.onSubscribe(bVar);
        }
    }

    e(z<s<T>> zVar) {
        this.f103690a = zVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super d<T>> g0Var) {
        this.f103690a.subscribe(new a(g0Var));
    }
}
