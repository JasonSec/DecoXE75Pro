package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class b1<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88562c;

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88563a;

        /* renamed from: b  reason: collision with root package name */
        long f88564b;

        /* renamed from: c  reason: collision with root package name */
        q f88565c;

        a(p<? super T> pVar, long j10) {
            this.f88563a = pVar;
            this.f88564b = j10;
        }

        public void cancel() {
            this.f88565c.cancel();
        }

        public void onComplete() {
            this.f88563a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88563a.onError(th2);
        }

        public void onNext(T t10) {
            long j10 = this.f88564b;
            if (j10 != 0) {
                this.f88564b = j10 - 1;
            } else {
                this.f88563a.onNext(t10);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88565c, qVar)) {
                long j10 = this.f88564b;
                this.f88565c = qVar;
                this.f88563a.onSubscribe(this);
                qVar.request(j10);
            }
        }

        public void request(long j10) {
            this.f88565c.request(j10);
        }
    }

    public b1(j<T> jVar, long j10) {
        super(jVar);
        this.f88562c = j10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar, this.f88562c));
    }
}
