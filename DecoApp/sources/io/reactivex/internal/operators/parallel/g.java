package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class g<T, R> extends io.reactivex.parallel.a<R> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.parallel.a<T> f89952a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends R> f89953b;

    static final class a<T, R> implements pl.a<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final pl.a<? super R> f89954a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends R> f89955b;

        /* renamed from: c  reason: collision with root package name */
        q f89956c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89957d;

        a(pl.a<? super R> aVar, o<? super T, ? extends R> oVar) {
            this.f89954a = aVar;
            this.f89955b = oVar;
        }

        public void cancel() {
            this.f89956c.cancel();
        }

        public void onComplete() {
            if (!this.f89957d) {
                this.f89957d = true;
                this.f89954a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89957d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89957d = true;
            this.f89954a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89957d) {
                try {
                    this.f89954a.onNext(io.reactivex.internal.functions.a.g(this.f89955b.apply(t10), "The mapper returned a null value"));
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89956c, qVar)) {
                this.f89956c = qVar;
                this.f89954a.onSubscribe(this);
            }
        }

        public boolean p(T t10) {
            if (this.f89957d) {
                return false;
            }
            try {
                return this.f89954a.p(io.reactivex.internal.functions.a.g(this.f89955b.apply(t10), "The mapper returned a null value"));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                onError(th2);
                return false;
            }
        }

        public void request(long j10) {
            this.f89956c.request(j10);
        }
    }

    static final class b<T, R> implements io.reactivex.o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super R> f89958a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends R> f89959b;

        /* renamed from: c  reason: collision with root package name */
        q f89960c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89961d;

        b(p<? super R> pVar, o<? super T, ? extends R> oVar) {
            this.f89958a = pVar;
            this.f89959b = oVar;
        }

        public void cancel() {
            this.f89960c.cancel();
        }

        public void onComplete() {
            if (!this.f89961d) {
                this.f89961d = true;
                this.f89958a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89961d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89961d = true;
            this.f89958a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89961d) {
                try {
                    this.f89958a.onNext(io.reactivex.internal.functions.a.g(this.f89959b.apply(t10), "The mapper returned a null value"));
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89960c, qVar)) {
                this.f89960c = qVar;
                this.f89958a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f89960c.request(j10);
        }
    }

    public g(io.reactivex.parallel.a<T> aVar, o<? super T, ? extends R> oVar) {
        this.f89952a = aVar;
        this.f89953b = oVar;
    }

    public int F() {
        return this.f89952a.F();
    }

    public void Q(p<? super R>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            for (int i10 = 0; i10 < length; i10++) {
                pl.a aVar = pVarArr[i10];
                if (aVar instanceof pl.a) {
                    pVarArr2[i10] = new a(aVar, this.f89953b);
                } else {
                    pVarArr2[i10] = new b(aVar, this.f89953b);
                }
            }
            this.f89952a.Q(pVarArr2);
        }
    }
}
