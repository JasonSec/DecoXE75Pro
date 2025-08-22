package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o;
import ol.r;
import org.reactivestreams.q;
import pl.b;

public final class f<T> extends i0<Boolean> implements b<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88608a;

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f88609b;

    static final class a<T> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Boolean> f88610a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f88611b;

        /* renamed from: c  reason: collision with root package name */
        q f88612c;

        /* renamed from: d  reason: collision with root package name */
        boolean f88613d;

        a(l0<? super Boolean> l0Var, r<? super T> rVar) {
            this.f88610a = l0Var;
            this.f88611b = rVar;
        }

        public void dispose() {
            this.f88612c.cancel();
            this.f88612c = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88612c == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            if (!this.f88613d) {
                this.f88613d = true;
                this.f88612c = SubscriptionHelper.CANCELLED;
                this.f88610a.onSuccess(Boolean.FALSE);
            }
        }

        public void onError(Throwable th2) {
            if (this.f88613d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88613d = true;
            this.f88612c = SubscriptionHelper.CANCELLED;
            this.f88610a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88613d) {
                try {
                    if (this.f88611b.test(t10)) {
                        this.f88613d = true;
                        this.f88612c.cancel();
                        this.f88612c = SubscriptionHelper.CANCELLED;
                        this.f88610a.onSuccess(Boolean.TRUE);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88612c.cancel();
                    this.f88612c = SubscriptionHelper.CANCELLED;
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88612c, qVar)) {
                this.f88612c = qVar;
                this.f88610a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public f(j<T> jVar, r<? super T> rVar) {
        this.f88608a = jVar;
        this.f88609b = rVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        this.f88608a.k6(new a(l0Var, this.f88609b));
    }

    public j<Boolean> h() {
        return io.reactivex.plugins.a.P(new FlowableAny(this.f88608a, this.f88609b));
    }
}
