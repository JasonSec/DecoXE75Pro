package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;
import io.reactivex.j;
import io.reactivex.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class s<T> extends a<T, T> {

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        p<? super T> f88815a;

        /* renamed from: b  reason: collision with root package name */
        q f88816b;

        a(p<? super T> pVar) {
            this.f88815a = pVar;
        }

        public void cancel() {
            q qVar = this.f88816b;
            this.f88816b = EmptyComponent.INSTANCE;
            this.f88815a = EmptyComponent.asSubscriber();
            qVar.cancel();
        }

        public void onComplete() {
            p<? super T> pVar = this.f88815a;
            this.f88816b = EmptyComponent.INSTANCE;
            this.f88815a = EmptyComponent.asSubscriber();
            pVar.onComplete();
        }

        public void onError(Throwable th2) {
            p<? super T> pVar = this.f88815a;
            this.f88816b = EmptyComponent.INSTANCE;
            this.f88815a = EmptyComponent.asSubscriber();
            pVar.onError(th2);
        }

        public void onNext(T t10) {
            this.f88815a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88816b, qVar)) {
                this.f88816b = qVar;
                this.f88815a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88816b.request(j10);
        }
    }

    public s(j<T> jVar) {
        super(jVar);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar));
    }
}
