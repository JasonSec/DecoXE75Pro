package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.q;
import io.reactivex.t;
import org.reactivestreams.o;

public final class m0<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final o<T> f88769a;

    static final class a<T> implements io.reactivex.o<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f88770a;

        /* renamed from: b  reason: collision with root package name */
        org.reactivestreams.q f88771b;

        /* renamed from: c  reason: collision with root package name */
        T f88772c;

        a(t<? super T> tVar) {
            this.f88770a = tVar;
        }

        public void dispose() {
            this.f88771b.cancel();
            this.f88771b = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88771b == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88771b = SubscriptionHelper.CANCELLED;
            T t10 = this.f88772c;
            if (t10 != null) {
                this.f88772c = null;
                this.f88770a.onSuccess(t10);
                return;
            }
            this.f88770a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88771b = SubscriptionHelper.CANCELLED;
            this.f88772c = null;
            this.f88770a.onError(th2);
        }

        public void onNext(T t10) {
            this.f88772c = t10;
        }

        public void onSubscribe(org.reactivestreams.q qVar) {
            if (SubscriptionHelper.validate(this.f88771b, qVar)) {
                this.f88771b = qVar;
                this.f88770a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public m0(o<T> oVar) {
        this.f88769a = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88769a.subscribe(new a(tVar));
    }
}
