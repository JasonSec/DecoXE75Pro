package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o;
import ol.r;
import org.reactivestreams.q;
import pl.b;

public final class e<T> extends i0<Boolean> implements b<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88599a;

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f88600b;

    static final class a<T> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Boolean> f88601a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f88602b;

        /* renamed from: c  reason: collision with root package name */
        q f88603c;

        /* renamed from: d  reason: collision with root package name */
        boolean f88604d;

        a(l0<? super Boolean> l0Var, r<? super T> rVar) {
            this.f88601a = l0Var;
            this.f88602b = rVar;
        }

        public void dispose() {
            this.f88603c.cancel();
            this.f88603c = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88603c == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            if (!this.f88604d) {
                this.f88604d = true;
                this.f88603c = SubscriptionHelper.CANCELLED;
                this.f88601a.onSuccess(Boolean.TRUE);
            }
        }

        public void onError(Throwable th2) {
            if (this.f88604d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88604d = true;
            this.f88603c = SubscriptionHelper.CANCELLED;
            this.f88601a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88604d) {
                try {
                    if (!this.f88602b.test(t10)) {
                        this.f88604d = true;
                        this.f88603c.cancel();
                        this.f88603c = SubscriptionHelper.CANCELLED;
                        this.f88601a.onSuccess(Boolean.FALSE);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88603c.cancel();
                    this.f88603c = SubscriptionHelper.CANCELLED;
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88603c, qVar)) {
                this.f88603c = qVar;
                this.f88601a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public e(j<T> jVar, r<? super T> rVar) {
        this.f88599a = jVar;
        this.f88600b = rVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        this.f88599a.k6(new a(l0Var, this.f88600b));
    }

    public j<Boolean> h() {
        return io.reactivex.plugins.a.P(new FlowableAll(this.f88599a, this.f88600b));
    }
}
