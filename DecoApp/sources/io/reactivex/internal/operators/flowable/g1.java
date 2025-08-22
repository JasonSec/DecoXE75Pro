package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import ol.r;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class g1<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final r<? super T> f88629c;

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88630a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f88631b;

        /* renamed from: c  reason: collision with root package name */
        q f88632c;

        /* renamed from: d  reason: collision with root package name */
        boolean f88633d;

        a(p<? super T> pVar, r<? super T> rVar) {
            this.f88630a = pVar;
            this.f88631b = rVar;
        }

        public void cancel() {
            this.f88632c.cancel();
        }

        public void onComplete() {
            if (!this.f88633d) {
                this.f88633d = true;
                this.f88630a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88633d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88633d = true;
            this.f88630a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88633d) {
                try {
                    if (!this.f88631b.test(t10)) {
                        this.f88633d = true;
                        this.f88632c.cancel();
                        this.f88630a.onComplete();
                        return;
                    }
                    this.f88630a.onNext(t10);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88632c.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88632c, qVar)) {
                this.f88632c = qVar;
                this.f88630a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88632c.request(j10);
        }
    }

    public g1(j<T> jVar, r<? super T> rVar) {
        super(jVar);
        this.f88629c = rVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar, this.f88629c));
    }
}
