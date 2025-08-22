package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.q;
import io.reactivex.t;
import pl.b;

public final class y<T> extends q<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88879a;

    /* renamed from: b  reason: collision with root package name */
    final long f88880b;

    static final class a<T> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f88881a;

        /* renamed from: b  reason: collision with root package name */
        final long f88882b;

        /* renamed from: c  reason: collision with root package name */
        org.reactivestreams.q f88883c;

        /* renamed from: d  reason: collision with root package name */
        long f88884d;

        /* renamed from: e  reason: collision with root package name */
        boolean f88885e;

        a(t<? super T> tVar, long j10) {
            this.f88881a = tVar;
            this.f88882b = j10;
        }

        public void dispose() {
            this.f88883c.cancel();
            this.f88883c = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88883c == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88883c = SubscriptionHelper.CANCELLED;
            if (!this.f88885e) {
                this.f88885e = true;
                this.f88881a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88885e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88885e = true;
            this.f88883c = SubscriptionHelper.CANCELLED;
            this.f88881a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88885e) {
                long j10 = this.f88884d;
                if (j10 == this.f88882b) {
                    this.f88885e = true;
                    this.f88883c.cancel();
                    this.f88883c = SubscriptionHelper.CANCELLED;
                    this.f88881a.onSuccess(t10);
                    return;
                }
                this.f88884d = j10 + 1;
            }
        }

        public void onSubscribe(org.reactivestreams.q qVar) {
            if (SubscriptionHelper.validate(this.f88883c, qVar)) {
                this.f88883c = qVar;
                this.f88881a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public y(j<T> jVar, long j10) {
        this.f88879a = jVar;
        this.f88880b = j10;
    }

    public j<T> h() {
        return io.reactivex.plugins.a.P(new FlowableElementAt(this.f88879a, this.f88880b, null, false));
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88879a.k6(new a(tVar, this.f88880b));
    }
}
