package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.l0;
import ol.c;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class u0<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final o<T> f88838a;

    /* renamed from: b  reason: collision with root package name */
    final R f88839b;

    /* renamed from: c  reason: collision with root package name */
    final c<R, ? super T, R> f88840c;

    static final class a<T, R> implements io.reactivex.o<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super R> f88841a;

        /* renamed from: b  reason: collision with root package name */
        final c<R, ? super T, R> f88842b;

        /* renamed from: c  reason: collision with root package name */
        R f88843c;

        /* renamed from: d  reason: collision with root package name */
        q f88844d;

        a(l0<? super R> l0Var, c<R, ? super T, R> cVar, R r10) {
            this.f88841a = l0Var;
            this.f88843c = r10;
            this.f88842b = cVar;
        }

        public void dispose() {
            this.f88844d.cancel();
            this.f88844d = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88844d == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            R r10 = this.f88843c;
            if (r10 != null) {
                this.f88843c = null;
                this.f88844d = SubscriptionHelper.CANCELLED;
                this.f88841a.onSuccess(r10);
            }
        }

        public void onError(Throwable th2) {
            if (this.f88843c != null) {
                this.f88843c = null;
                this.f88844d = SubscriptionHelper.CANCELLED;
                this.f88841a.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            R r10 = this.f88843c;
            if (r10 != null) {
                try {
                    this.f88843c = io.reactivex.internal.functions.a.g(this.f88842b.apply(r10, t10), "The reducer returned a null value");
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88844d.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88844d, qVar)) {
                this.f88844d = qVar;
                this.f88841a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public u0(o<T> oVar, R r10, c<R, ? super T, R> cVar) {
        this.f88838a = oVar;
        this.f88839b = r10;
        this.f88840c = cVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        this.f88838a.subscribe(new a(l0Var, this.f88840c, this.f88839b));
    }
}
