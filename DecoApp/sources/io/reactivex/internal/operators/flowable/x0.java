package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import ol.c;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class x0<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final c<T, T, T> f88873c;

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88874a;

        /* renamed from: b  reason: collision with root package name */
        final c<T, T, T> f88875b;

        /* renamed from: c  reason: collision with root package name */
        q f88876c;

        /* renamed from: d  reason: collision with root package name */
        T f88877d;

        /* renamed from: e  reason: collision with root package name */
        boolean f88878e;

        a(p<? super T> pVar, c<T, T, T> cVar) {
            this.f88874a = pVar;
            this.f88875b = cVar;
        }

        public void cancel() {
            this.f88876c.cancel();
        }

        public void onComplete() {
            if (!this.f88878e) {
                this.f88878e = true;
                this.f88874a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88878e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88878e = true;
            this.f88874a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88878e) {
                p<? super T> pVar = this.f88874a;
                T t11 = this.f88877d;
                if (t11 != null) {
                    try {
                        t10 = io.reactivex.internal.functions.a.g(this.f88875b.apply(t11, t10), "The value returned by the accumulator is null");
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.f88876c.cancel();
                        onError(th2);
                        return;
                    }
                }
                this.f88877d = t10;
                pVar.onNext(t10);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88876c, qVar)) {
                this.f88876c = qVar;
                this.f88874a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88876c.request(j10);
        }
    }

    public x0(j<T> jVar, c<T, T, T> cVar) {
        super(jVar);
        this.f88873c = cVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar, this.f88873c));
    }
}
