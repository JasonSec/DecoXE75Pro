package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class l<T> extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final o<T> f88130a;

    static final class a<T> implements io.reactivex.o<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final d f88131a;

        /* renamed from: b  reason: collision with root package name */
        q f88132b;

        a(d dVar) {
            this.f88131a = dVar;
        }

        public void dispose() {
            this.f88132b.cancel();
            this.f88132b = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88132b == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88131a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88131a.onError(th2);
        }

        public void onNext(T t10) {
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88132b, qVar)) {
                this.f88132b = qVar;
                this.f88131a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public l(o<T> oVar) {
        this.f88130a = oVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88130a.subscribe(new a(dVar));
    }
}
