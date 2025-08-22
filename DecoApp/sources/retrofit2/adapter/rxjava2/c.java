package retrofit2.adapter.rxjava2;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.g0;
import io.reactivex.z;
import retrofit2.b;
import retrofit2.s;

final class c<T> extends z<s<T>> {

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f103685a;

    private static final class a implements io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        private final b<?> f103686a;

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f103687b;

        a(b<?> bVar) {
            this.f103686a = bVar;
        }

        public void dispose() {
            this.f103687b = true;
            this.f103686a.cancel();
        }

        public boolean isDisposed() {
            return this.f103687b;
        }
    }

    c(b<T> bVar) {
        this.f103685a = bVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super s<T>> g0Var) {
        boolean z10;
        b<T> clone = this.f103685a.clone();
        a aVar = new a(clone);
        g0Var.onSubscribe(aVar);
        if (!aVar.isDisposed()) {
            try {
                s<T> execute = clone.execute();
                if (!aVar.isDisposed()) {
                    g0Var.onNext(execute);
                }
                if (!aVar.isDisposed()) {
                    try {
                        g0Var.onComplete();
                    } catch (Throwable th2) {
                        th = th2;
                        z10 = true;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                z10 = false;
                io.reactivex.exceptions.a.b(th);
                if (z10) {
                    io.reactivex.plugins.a.Y(th);
                } else if (!aVar.isDisposed()) {
                    try {
                        g0Var.onError(th);
                    } catch (Throwable th4) {
                        io.reactivex.exceptions.a.b(th4);
                        io.reactivex.plugins.a.Y(new CompositeException(th, th4));
                    }
                }
            }
        }
    }
}
