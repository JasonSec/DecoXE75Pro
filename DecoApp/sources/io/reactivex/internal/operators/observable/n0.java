package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.z;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class n0<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final o<? extends T> f89684a;

    static final class a<T> implements io.reactivex.o<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89685a;

        /* renamed from: b  reason: collision with root package name */
        q f89686b;

        a(g0<? super T> g0Var) {
            this.f89685a = g0Var;
        }

        public void dispose() {
            this.f89686b.cancel();
            this.f89686b = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f89686b == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f89685a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89685a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89685a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89686b, qVar)) {
                this.f89686b = qVar;
                this.f89685a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public n0(o<? extends T> oVar) {
        this.f89684a = oVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89684a.subscribe(new a(g0Var));
    }
}
