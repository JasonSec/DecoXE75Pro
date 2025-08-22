package io.reactivex.internal.operators.flowable;

import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o;
import java.util.concurrent.Callable;
import org.reactivestreams.q;
import pl.b;

public final class l<T, U> extends i0<U> implements b<U> {

    /* renamed from: a  reason: collision with root package name */
    final j<T> f88748a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends U> f88749b;

    /* renamed from: c  reason: collision with root package name */
    final ol.b<? super U, ? super T> f88750c;

    static final class a<T, U> implements o<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super U> f88751a;

        /* renamed from: b  reason: collision with root package name */
        final ol.b<? super U, ? super T> f88752b;

        /* renamed from: c  reason: collision with root package name */
        final U f88753c;

        /* renamed from: d  reason: collision with root package name */
        q f88754d;

        /* renamed from: e  reason: collision with root package name */
        boolean f88755e;

        a(l0<? super U> l0Var, U u10, ol.b<? super U, ? super T> bVar) {
            this.f88751a = l0Var;
            this.f88752b = bVar;
            this.f88753c = u10;
        }

        public void dispose() {
            this.f88754d.cancel();
            this.f88754d = SubscriptionHelper.CANCELLED;
        }

        public boolean isDisposed() {
            return this.f88754d == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            if (!this.f88755e) {
                this.f88755e = true;
                this.f88754d = SubscriptionHelper.CANCELLED;
                this.f88751a.onSuccess(this.f88753c);
            }
        }

        public void onError(Throwable th2) {
            if (this.f88755e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88755e = true;
            this.f88754d = SubscriptionHelper.CANCELLED;
            this.f88751a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88755e) {
                try {
                    this.f88752b.accept(this.f88753c, t10);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88754d.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88754d, qVar)) {
                this.f88754d = qVar;
                this.f88751a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public l(j<T> jVar, Callable<? extends U> callable, ol.b<? super U, ? super T> bVar) {
        this.f88748a = jVar;
        this.f88749b = callable;
        this.f88750c = bVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super U> l0Var) {
        try {
            this.f88748a.k6(new a(l0Var, io.reactivex.internal.functions.a.g(this.f88749b.call(), "The initialSupplier returned a null value"), this.f88750c));
        } catch (Throwable th2) {
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }

    public j<U> h() {
        return io.reactivex.plugins.a.P(new FlowableCollect(this.f88748a, this.f88749b, this.f88750c));
    }
}
