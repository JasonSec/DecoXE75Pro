package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import ol.r;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class c1<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final r<? super T> f88574c;

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88575a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f88576b;

        /* renamed from: c  reason: collision with root package name */
        q f88577c;

        /* renamed from: d  reason: collision with root package name */
        boolean f88578d;

        a(p<? super T> pVar, r<? super T> rVar) {
            this.f88575a = pVar;
            this.f88576b = rVar;
        }

        public void cancel() {
            this.f88577c.cancel();
        }

        public void onComplete() {
            this.f88575a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88575a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88578d) {
                try {
                    if (this.f88576b.test(t10)) {
                        this.f88577c.request(1);
                        return;
                    }
                    this.f88578d = true;
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88577c.cancel();
                    this.f88575a.onError(th2);
                    return;
                }
            }
            this.f88575a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88577c, qVar)) {
                this.f88577c = qVar;
                this.f88575a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88577c.request(j10);
        }
    }

    public c1(j<T> jVar, r<? super T> rVar) {
        super(jVar);
        this.f88574c = rVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar, this.f88574c));
    }
}
