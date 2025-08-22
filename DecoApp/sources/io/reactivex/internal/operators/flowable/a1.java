package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o;
import java.util.NoSuchElementException;
import org.reactivestreams.q;
import pl.b;

public final class a1<T> extends i0<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88550a;

    /* renamed from: b  reason: collision with root package name */
    final T f88551b;

    static final class a<T> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f88552a;

        /* renamed from: b  reason: collision with root package name */
        final T f88553b;

        /* renamed from: c  reason: collision with root package name */
        q f88554c;

        /* renamed from: d  reason: collision with root package name */
        boolean f88555d;

        /* renamed from: e  reason: collision with root package name */
        T f88556e;

        a(l0<? super T> l0Var, T t10) {
            this.f88552a = l0Var;
            this.f88553b = t10;
        }

        public void dispose() {
            this.f88554c.cancel();
            this.f88554c = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88554c == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            if (!this.f88555d) {
                this.f88555d = true;
                this.f88554c = SubscriptionHelper.CANCELLED;
                T t10 = this.f88556e;
                this.f88556e = null;
                if (t10 == null) {
                    t10 = this.f88553b;
                }
                if (t10 != null) {
                    this.f88552a.onSuccess(t10);
                } else {
                    this.f88552a.onError(new NoSuchElementException());
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f88555d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88555d = true;
            this.f88554c = SubscriptionHelper.CANCELLED;
            this.f88552a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88555d) {
                if (this.f88556e != null) {
                    this.f88555d = true;
                    this.f88554c.cancel();
                    this.f88554c = SubscriptionHelper.CANCELLED;
                    this.f88552a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f88556e = t10;
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88554c, qVar)) {
                this.f88554c = qVar;
                this.f88552a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public a1(j<T> jVar, T t10) {
        this.f88550a = jVar;
        this.f88551b = t10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f88550a.k6(new a(l0Var, this.f88551b));
    }

    public j<T> h() {
        return io.reactivex.plugins.a.P(new FlowableSingle(this.f88550a, this.f88551b, true));
    }
}
