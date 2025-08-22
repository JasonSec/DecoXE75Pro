package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.l0;
import java.util.NoSuchElementException;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class n0<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o<T> f88777a;

    /* renamed from: b  reason: collision with root package name */
    final T f88778b;

    static final class a<T> implements io.reactivex.o<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f88779a;

        /* renamed from: b  reason: collision with root package name */
        final T f88780b;

        /* renamed from: c  reason: collision with root package name */
        q f88781c;

        /* renamed from: d  reason: collision with root package name */
        T f88782d;

        a(l0<? super T> l0Var, T t10) {
            this.f88779a = l0Var;
            this.f88780b = t10;
        }

        public void dispose() {
            this.f88781c.cancel();
            this.f88781c = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88781c == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88781c = SubscriptionHelper.CANCELLED;
            T t10 = this.f88782d;
            if (t10 != null) {
                this.f88782d = null;
            } else {
                t10 = this.f88780b;
                if (t10 == null) {
                    this.f88779a.onError(new NoSuchElementException());
                    return;
                }
            }
            this.f88779a.onSuccess(t10);
        }

        public void onError(Throwable th2) {
            this.f88781c = SubscriptionHelper.CANCELLED;
            this.f88782d = null;
            this.f88779a.onError(th2);
        }

        public void onNext(T t10) {
            this.f88782d = t10;
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88781c, qVar)) {
                this.f88781c = qVar;
                this.f88779a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public n0(o<T> oVar, T t10) {
        this.f88777a = oVar;
        this.f88778b = t10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f88777a.subscribe(new a(l0Var, this.f88778b));
    }
}
