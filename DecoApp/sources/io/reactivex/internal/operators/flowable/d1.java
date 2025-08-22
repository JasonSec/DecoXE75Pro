package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.j;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class d1<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? extends T> f88594c;

    static final class a<T> implements io.reactivex.o<T> {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88595a;

        /* renamed from: b  reason: collision with root package name */
        final o<? extends T> f88596b;

        /* renamed from: c  reason: collision with root package name */
        final SubscriptionArbiter f88597c = new SubscriptionArbiter(false);

        /* renamed from: d  reason: collision with root package name */
        boolean f88598d = true;

        a(p<? super T> pVar, o<? extends T> oVar) {
            this.f88595a = pVar;
            this.f88596b = oVar;
        }

        public void onComplete() {
            if (this.f88598d) {
                this.f88598d = false;
                this.f88596b.subscribe(this);
                return;
            }
            this.f88595a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88595a.onError(th2);
        }

        public void onNext(T t10) {
            if (this.f88598d) {
                this.f88598d = false;
            }
            this.f88595a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            this.f88597c.setSubscription(qVar);
        }
    }

    public d1(j<T> jVar, o<? extends T> oVar) {
        super(jVar);
        this.f88594c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        a aVar = new a(pVar, this.f88594c);
        pVar.onSubscribe(aVar.f88597c);
        this.f88548b.k6(aVar);
    }
}
