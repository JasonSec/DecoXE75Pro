package io.reactivex.internal.operators.flowable;

import io.reactivex.h0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.schedulers.d;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class h1<T> extends a<T, d<T>> {

    /* renamed from: c  reason: collision with root package name */
    final h0 f88635c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88636d;

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super d<T>> f88637a;

        /* renamed from: b  reason: collision with root package name */
        final TimeUnit f88638b;

        /* renamed from: c  reason: collision with root package name */
        final h0 f88639c;

        /* renamed from: d  reason: collision with root package name */
        q f88640d;

        /* renamed from: e  reason: collision with root package name */
        long f88641e;

        a(p<? super d<T>> pVar, TimeUnit timeUnit, h0 h0Var) {
            this.f88637a = pVar;
            this.f88639c = h0Var;
            this.f88638b = timeUnit;
        }

        public void cancel() {
            this.f88640d.cancel();
        }

        public void onComplete() {
            this.f88637a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88637a.onError(th2);
        }

        public void onNext(T t10) {
            long now = this.f88639c.now(this.f88638b);
            long j10 = this.f88641e;
            this.f88641e = now;
            this.f88637a.onNext(new d(t10, now - j10, this.f88638b));
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88640d, qVar)) {
                this.f88641e = this.f88639c.now(this.f88638b);
                this.f88640d = qVar;
                this.f88637a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88640d.request(j10);
        }
    }

    public h1(j<T> jVar, TimeUnit timeUnit, h0 h0Var) {
        super(jVar);
        this.f88635c = h0Var;
        this.f88636d = timeUnit;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super d<T>> pVar) {
        this.f88548b.k6(new a(pVar, this.f88636d, this.f88635c));
    }
}
