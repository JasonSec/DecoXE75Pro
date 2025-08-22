package retrofit2.adapter.rxjava2;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g0;
import io.reactivex.z;
import retrofit2.s;

final class a<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    private final z<s<T>> f103677a;

    /* renamed from: retrofit2.adapter.rxjava2.a$a  reason: collision with other inner class name */
    private static class C0733a<R> implements g0<s<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final g0<? super R> f103678a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f103679b;

        C0733a(g0<? super R> g0Var) {
            this.f103678a = g0Var;
        }

        /* renamed from: a */
        public void onNext(s<R> sVar) {
            if (sVar.g()) {
                this.f103678a.onNext(sVar.a());
                return;
            }
            this.f103679b = true;
            HttpException httpException = new HttpException(sVar);
            try {
                this.f103678a.onError(httpException);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(new CompositeException(httpException, th2));
            }
        }

        public void onComplete() {
            if (!this.f103679b) {
                this.f103678a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (!this.f103679b) {
                this.f103678a.onError(th2);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th2);
            io.reactivex.plugins.a.Y(assertionError);
        }

        public void onSubscribe(b bVar) {
            this.f103678a.onSubscribe(bVar);
        }
    }

    a(z<s<T>> zVar) {
        this.f103677a = zVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f103677a.subscribe(new C0733a(g0Var));
    }
}
