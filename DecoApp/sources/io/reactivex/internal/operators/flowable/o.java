package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.l0;
import org.reactivestreams.q;
import pl.b;

public final class o<T> extends i0<Long> implements b<Long> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88783a;

    static final class a implements io.reactivex.o<Object>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Long> f88784a;

        /* renamed from: b  reason: collision with root package name */
        q f88785b;

        /* renamed from: c  reason: collision with root package name */
        long f88786c;

        a(l0<? super Long> l0Var) {
            this.f88784a = l0Var;
        }

        public void dispose() {
            this.f88785b.cancel();
            this.f88785b = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88785b == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88785b = SubscriptionHelper.CANCELLED;
            this.f88784a.onSuccess(Long.valueOf(this.f88786c));
        }

        public void onError(Throwable th2) {
            this.f88785b = SubscriptionHelper.CANCELLED;
            this.f88784a.onError(th2);
        }

        public void onNext(Object obj) {
            this.f88786c++;
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88785b, qVar)) {
                this.f88785b = qVar;
                this.f88784a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public o(j<T> jVar) {
        this.f88783a = jVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Long> l0Var) {
        this.f88783a.k6(new a(l0Var));
    }

    public j<Long> h() {
        return io.reactivex.plugins.a.P(new FlowableCount(this.f88783a));
    }
}
