package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o;
import java.util.NoSuchElementException;
import org.reactivestreams.q;
import pl.b;

public final class z<T> extends i0<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88886a;

    /* renamed from: b  reason: collision with root package name */
    final long f88887b;

    /* renamed from: c  reason: collision with root package name */
    final T f88888c;

    static final class a<T> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f88889a;

        /* renamed from: b  reason: collision with root package name */
        final long f88890b;

        /* renamed from: c  reason: collision with root package name */
        final T f88891c;

        /* renamed from: d  reason: collision with root package name */
        q f88892d;

        /* renamed from: e  reason: collision with root package name */
        long f88893e;

        /* renamed from: f  reason: collision with root package name */
        boolean f88894f;

        a(l0<? super T> l0Var, long j10, T t10) {
            this.f88889a = l0Var;
            this.f88890b = j10;
            this.f88891c = t10;
        }

        public void dispose() {
            this.f88892d.cancel();
            this.f88892d = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88892d == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88892d = SubscriptionHelper.CANCELLED;
            if (!this.f88894f) {
                this.f88894f = true;
                T t10 = this.f88891c;
                if (t10 != null) {
                    this.f88889a.onSuccess(t10);
                } else {
                    this.f88889a.onError(new NoSuchElementException());
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f88894f) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88894f = true;
            this.f88892d = SubscriptionHelper.CANCELLED;
            this.f88889a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88894f) {
                long j10 = this.f88893e;
                if (j10 == this.f88890b) {
                    this.f88894f = true;
                    this.f88892d.cancel();
                    this.f88892d = SubscriptionHelper.CANCELLED;
                    this.f88889a.onSuccess(t10);
                    return;
                }
                this.f88893e = j10 + 1;
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88892d, qVar)) {
                this.f88892d = qVar;
                this.f88889a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public z(j<T> jVar, long j10, T t10) {
        this.f88886a = jVar;
        this.f88887b = j10;
        this.f88888c = t10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f88886a.k6(new a(l0Var, this.f88887b, this.f88888c));
    }

    public j<T> h() {
        return io.reactivex.plugins.a.P(new FlowableElementAt(this.f88886a, this.f88887b, this.f88888c, true));
    }
}
