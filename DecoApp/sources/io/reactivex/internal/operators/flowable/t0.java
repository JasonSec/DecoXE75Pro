package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.q;
import io.reactivex.t;
import ol.c;
import pl.b;
import pl.h;

public final class t0<T> extends q<T> implements h<T>, b<T> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88821a;

    /* renamed from: b  reason: collision with root package name */
    final c<T, T, T> f88822b;

    static final class a<T> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f88823a;

        /* renamed from: b  reason: collision with root package name */
        final c<T, T, T> f88824b;

        /* renamed from: c  reason: collision with root package name */
        T f88825c;

        /* renamed from: d  reason: collision with root package name */
        org.reactivestreams.q f88826d;

        /* renamed from: e  reason: collision with root package name */
        boolean f88827e;

        a(t<? super T> tVar, c<T, T, T> cVar) {
            this.f88823a = tVar;
            this.f88824b = cVar;
        }

        public void dispose() {
            this.f88826d.cancel();
            this.f88827e = true;
        }

        public boolean isDisposed() {
            return this.f88827e;
        }

        public void onComplete() {
            if (!this.f88827e) {
                this.f88827e = true;
                T t10 = this.f88825c;
                if (t10 != null) {
                    this.f88823a.onSuccess(t10);
                } else {
                    this.f88823a.onComplete();
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f88827e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88827e = true;
            this.f88823a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88827e) {
                T t11 = this.f88825c;
                if (t11 == null) {
                    this.f88825c = t10;
                    return;
                }
                try {
                    this.f88825c = io.reactivex.internal.functions.a.g(this.f88824b.apply(t11, t10), "The reducer returned a null value");
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88826d.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(org.reactivestreams.q qVar) {
            if (SubscriptionHelper.validate(this.f88826d, qVar)) {
                this.f88826d = qVar;
                this.f88823a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public t0(j<T> jVar, c<T, T, T> cVar) {
        this.f88821a = jVar;
        this.f88822b = cVar;
    }

    public j<T> h() {
        return io.reactivex.plugins.a.P(new FlowableReduce(this.f88821a, this.f88822b));
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88821a.k6(new a(tVar, this.f88822b));
    }

    public org.reactivestreams.o<T> source() {
        return this.f88821a;
    }
}
