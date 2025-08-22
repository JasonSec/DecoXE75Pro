package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class i0<T> extends a<T, T> {

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88651a;

        /* renamed from: b  reason: collision with root package name */
        q f88652b;

        a(p<? super T> pVar) {
            this.f88651a = pVar;
        }

        public void cancel() {
            this.f88652b.cancel();
        }

        public void onComplete() {
            this.f88651a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88651a.onError(th2);
        }

        public void onNext(T t10) {
            this.f88651a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88652b, qVar)) {
                this.f88652b = qVar;
                this.f88651a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88652b.request(j10);
        }
    }

    public i0(j<T> jVar) {
        super(jVar);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar));
    }
}
