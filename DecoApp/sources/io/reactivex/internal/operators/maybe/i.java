package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;

public final class i<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f89038a;

    /* renamed from: b  reason: collision with root package name */
    final ol.a f89039b;

    final class a implements t<T> {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89040a;

        a(t<? super T> tVar) {
            this.f89040a = tVar;
        }

        public void onComplete() {
            try {
                i.this.f89039b.run();
                this.f89040a.onComplete();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89040a.onError(th2);
            }
        }

        public void onError(Throwable th2) {
            try {
                i.this.f89039b.run();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f89040a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f89040a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            try {
                i.this.f89039b.run();
                this.f89040a.onSuccess(t10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89040a.onError(th2);
            }
        }
    }

    public i(w<T> wVar, ol.a aVar) {
        this.f89038a = wVar;
        this.f89039b = aVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f89038a.a(new a(tVar));
    }
}
