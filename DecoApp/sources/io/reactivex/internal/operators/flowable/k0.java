package io.reactivex.internal.operators.flowable;

import io.reactivex.d;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import org.reactivestreams.q;
import pl.b;

public final class k0<T> extends io.reactivex.a implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88712a;

    static final class a<T> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final d f88713a;

        /* renamed from: b  reason: collision with root package name */
        q f88714b;

        a(d dVar) {
            this.f88713a = dVar;
        }

        public void dispose() {
            this.f88714b.cancel();
            this.f88714b = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88714b == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88714b = SubscriptionHelper.CANCELLED;
            this.f88713a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88714b = SubscriptionHelper.CANCELLED;
            this.f88713a.onError(th2);
        }

        public void onNext(T t10) {
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88714b, qVar)) {
                this.f88714b = qVar;
                this.f88713a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public k0(j<T> jVar) {
        this.f88712a = jVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88712a.k6(new a(dVar));
    }

    public j<T> h() {
        return io.reactivex.plugins.a.P(new j0(this.f88712a));
    }
}
