package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.j;
import io.reactivex.z;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class g0<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    private final z<T> f88626b;

    static final class a<T> implements io.reactivex.g0<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88627a;

        /* renamed from: b  reason: collision with root package name */
        b f88628b;

        a(p<? super T> pVar) {
            this.f88627a = pVar;
        }

        public void cancel() {
            this.f88628b.dispose();
        }

        public void onComplete() {
            this.f88627a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88627a.onError(th2);
        }

        public void onNext(T t10) {
            this.f88627a.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            this.f88628b = bVar;
            this.f88627a.onSubscribe(this);
        }

        public void request(long j10) {
        }
    }

    public g0(z<T> zVar) {
        this.f88626b = zVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88626b.subscribe(new a(pVar));
    }
}
