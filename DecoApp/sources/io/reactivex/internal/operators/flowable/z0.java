package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.q;
import io.reactivex.t;
import pl.b;

public final class z0<T> extends q<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88895a;

    static final class a<T> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f88896a;

        /* renamed from: b  reason: collision with root package name */
        org.reactivestreams.q f88897b;

        /* renamed from: c  reason: collision with root package name */
        boolean f88898c;

        /* renamed from: d  reason: collision with root package name */
        T f88899d;

        a(t<? super T> tVar) {
            this.f88896a = tVar;
        }

        public void dispose() {
            this.f88897b.cancel();
            this.f88897b = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88897b == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            if (!this.f88898c) {
                this.f88898c = true;
                this.f88897b = SubscriptionHelper.CANCELLED;
                T t10 = this.f88899d;
                this.f88899d = null;
                if (t10 == null) {
                    this.f88896a.onComplete();
                } else {
                    this.f88896a.onSuccess(t10);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f88898c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88898c = true;
            this.f88897b = SubscriptionHelper.CANCELLED;
            this.f88896a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88898c) {
                if (this.f88899d != null) {
                    this.f88898c = true;
                    this.f88897b.cancel();
                    this.f88897b = SubscriptionHelper.CANCELLED;
                    this.f88896a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f88899d = t10;
            }
        }

        public void onSubscribe(org.reactivestreams.q qVar) {
            if (SubscriptionHelper.validate(this.f88897b, qVar)) {
                this.f88897b = qVar;
                this.f88896a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public z0(j<T> jVar) {
        this.f88895a = jVar;
    }

    public j<T> h() {
        return io.reactivex.plugins.a.P(new FlowableSingle(this.f88895a, null, false));
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88895a.k6(new a(tVar));
    }
}
