package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class MaybeDelayOtherPublisher<T, U> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<U> f88913b;

    static final class OtherSubscriber<T> extends AtomicReference<q> implements io.reactivex.o<Object> {
        private static final long serialVersionUID = -1215060610805418006L;
        final t<? super T> downstream;
        Throwable error;
        T value;

        OtherSubscriber(t<? super T> tVar) {
            this.downstream = tVar;
        }

        public void onComplete() {
            Throwable th2 = this.error;
            if (th2 != null) {
                this.downstream.onError(th2);
                return;
            }
            T t10 = this.value;
            if (t10 != null) {
                this.downstream.onSuccess(t10);
            } else {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            Throwable th3 = this.error;
            if (th3 == null) {
                this.downstream.onError(th2);
                return;
            }
            this.downstream.onError(new CompositeException(th3, th2));
        }

        public void onNext(Object obj) {
            q qVar = (q) get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar != subscriptionHelper) {
                lazySet(subscriptionHelper);
                qVar.cancel();
                onComplete();
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
        }
    }

    static final class a<T, U> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final OtherSubscriber<T> f88914a;

        /* renamed from: b  reason: collision with root package name */
        final o<U> f88915b;

        /* renamed from: c  reason: collision with root package name */
        b f88916c;

        a(t<? super T> tVar, o<U> oVar) {
            this.f88914a = new OtherSubscriber<>(tVar);
            this.f88915b = oVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f88915b.subscribe(this.f88914a);
        }

        public void dispose() {
            this.f88916c.dispose();
            this.f88916c = DisposableHelper.DISPOSED;
            SubscriptionHelper.cancel(this.f88914a);
        }

        public boolean isDisposed() {
            return this.f88914a.get() == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            this.f88916c = DisposableHelper.DISPOSED;
            a();
        }

        public void onError(Throwable th2) {
            this.f88916c = DisposableHelper.DISPOSED;
            this.f88914a.error = th2;
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f88916c, bVar)) {
                this.f88916c = bVar;
                this.f88914a.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f88916c = DisposableHelper.DISPOSED;
            this.f88914a.value = t10;
            a();
        }
    }

    public MaybeDelayOtherPublisher(w<T> wVar, o<U> oVar) {
        super(wVar);
        this.f88913b = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar, this.f88913b));
    }
}
