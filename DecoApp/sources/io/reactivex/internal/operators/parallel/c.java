package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import ol.r;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class c<T> extends io.reactivex.parallel.a<T> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.parallel.a<T> f89929a;

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89930b;

    static abstract class a<T> implements pl.a<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final r<? super T> f89931a;

        /* renamed from: b  reason: collision with root package name */
        q f89932b;

        /* renamed from: c  reason: collision with root package name */
        boolean f89933c;

        a(r<? super T> rVar) {
            this.f89931a = rVar;
        }

        public final void cancel() {
            this.f89932b.cancel();
        }

        public final void onNext(T t10) {
            if (!p(t10) && !this.f89933c) {
                this.f89932b.request(1);
            }
        }

        public final void request(long j10) {
            this.f89932b.request(j10);
        }
    }

    static final class b<T> extends a<T> {

        /* renamed from: d  reason: collision with root package name */
        final pl.a<? super T> f89934d;

        b(pl.a<? super T> aVar, r<? super T> rVar) {
            super(rVar);
            this.f89934d = aVar;
        }

        public void onComplete() {
            if (!this.f89933c) {
                this.f89933c = true;
                this.f89934d.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89933c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89933c = true;
            this.f89934d.onError(th2);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89932b, qVar)) {
                this.f89932b = qVar;
                this.f89934d.onSubscribe(this);
            }
        }

        public boolean p(T t10) {
            if (!this.f89933c) {
                try {
                    if (this.f89931a.test(t10)) {
                        return this.f89934d.p(t10);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    onError(th2);
                }
            }
            return false;
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.c$c  reason: collision with other inner class name */
    static final class C0557c<T> extends a<T> {

        /* renamed from: d  reason: collision with root package name */
        final p<? super T> f89935d;

        C0557c(p<? super T> pVar, r<? super T> rVar) {
            super(rVar);
            this.f89935d = pVar;
        }

        public void onComplete() {
            if (!this.f89933c) {
                this.f89933c = true;
                this.f89935d.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89933c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89933c = true;
            this.f89935d.onError(th2);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89932b, qVar)) {
                this.f89932b = qVar;
                this.f89935d.onSubscribe(this);
            }
        }

        public boolean p(T t10) {
            if (!this.f89933c) {
                try {
                    if (this.f89931a.test(t10)) {
                        this.f89935d.onNext(t10);
                        return true;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    onError(th2);
                }
            }
            return false;
        }
    }

    public c(io.reactivex.parallel.a<T> aVar, r<? super T> rVar) {
        this.f89929a = aVar;
        this.f89930b = rVar;
    }

    public int F() {
        return this.f89929a.F();
    }

    public void Q(p<? super T>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            for (int i10 = 0; i10 < length; i10++) {
                pl.a aVar = pVarArr[i10];
                if (aVar instanceof pl.a) {
                    pVarArr2[i10] = new b(aVar, this.f89930b);
                } else {
                    pVarArr2[i10] = new C0557c(aVar, this.f89930b);
                }
            }
            this.f89929a.Q(pVarArr2);
        }
    }
}
