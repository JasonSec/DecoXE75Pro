package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class MaybeDelaySubscriptionOtherPublisher<T, U> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<U> f88917b;

    static final class DelayMaybeObserver<T> extends AtomicReference<b> implements t<T> {
        private static final long serialVersionUID = 706635022205076709L;
        final t<? super T> downstream;

        DelayMaybeObserver(t<? super T> tVar) {
            this.downstream = tVar;
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
        }
    }

    static final class a<T> implements io.reactivex.o<Object>, b {

        /* renamed from: a  reason: collision with root package name */
        final DelayMaybeObserver<T> f88918a;

        /* renamed from: b  reason: collision with root package name */
        w<T> f88919b;

        /* renamed from: c  reason: collision with root package name */
        q f88920c;

        a(t<? super T> tVar, w<T> wVar) {
            this.f88918a = new DelayMaybeObserver<>(tVar);
            this.f88919b = wVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            w<T> wVar = this.f88919b;
            this.f88919b = null;
            wVar.a(this.f88918a);
        }

        public void dispose() {
            this.f88920c.cancel();
            this.f88920c = SubscriptionHelper.CANCELLED;
            DisposableHelper.dispose(this.f88918a);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) this.f88918a.get());
        }

        public void onComplete() {
            q qVar = this.f88920c;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar != subscriptionHelper) {
                this.f88920c = subscriptionHelper;
                a();
            }
        }

        public void onError(Throwable th2) {
            q qVar = this.f88920c;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar != subscriptionHelper) {
                this.f88920c = subscriptionHelper;
                this.f88918a.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(Object obj) {
            q qVar = this.f88920c;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar != subscriptionHelper) {
                qVar.cancel();
                this.f88920c = subscriptionHelper;
                a();
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88920c, qVar)) {
                this.f88920c = qVar;
                this.f88918a.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public MaybeDelaySubscriptionOtherPublisher(w<T> wVar, o<U> oVar) {
        super(wVar);
        this.f88917b = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88917b.subscribe(new a(tVar, this.f88987a));
    }
}
