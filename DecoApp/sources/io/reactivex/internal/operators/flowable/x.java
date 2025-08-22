package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import ol.g;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class x<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    private final g<? super q> f88865c;

    /* renamed from: d  reason: collision with root package name */
    private final ol.q f88866d;

    /* renamed from: e  reason: collision with root package name */
    private final ol.a f88867e;

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88868a;

        /* renamed from: b  reason: collision with root package name */
        final g<? super q> f88869b;

        /* renamed from: c  reason: collision with root package name */
        final ol.q f88870c;

        /* renamed from: d  reason: collision with root package name */
        final ol.a f88871d;

        /* renamed from: e  reason: collision with root package name */
        q f88872e;

        a(p<? super T> pVar, g<? super q> gVar, ol.q qVar, ol.a aVar) {
            this.f88868a = pVar;
            this.f88869b = gVar;
            this.f88871d = aVar;
            this.f88870c = qVar;
        }

        public void cancel() {
            q qVar = this.f88872e;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar != subscriptionHelper) {
                this.f88872e = subscriptionHelper;
                try {
                    this.f88871d.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
                qVar.cancel();
            }
        }

        public void onComplete() {
            if (this.f88872e != SubscriptionHelper.CANCELLED) {
                this.f88868a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88872e != SubscriptionHelper.CANCELLED) {
                this.f88868a.onError(th2);
            } else {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void onNext(T t10) {
            this.f88868a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            try {
                this.f88869b.accept(qVar);
                if (SubscriptionHelper.validate(this.f88872e, qVar)) {
                    this.f88872e = qVar;
                    this.f88868a.onSubscribe(this);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                qVar.cancel();
                this.f88872e = SubscriptionHelper.CANCELLED;
                EmptySubscription.error(th2, this.f88868a);
            }
        }

        public void request(long j10) {
            try {
                this.f88870c.a(j10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
            this.f88872e.request(j10);
        }
    }

    public x(j<T> jVar, g<? super q> gVar, ol.q qVar, ol.a aVar) {
        super(jVar);
        this.f88865c = gVar;
        this.f88866d = qVar;
        this.f88867e = aVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar, this.f88865c, this.f88866d, this.f88867e));
    }
}
