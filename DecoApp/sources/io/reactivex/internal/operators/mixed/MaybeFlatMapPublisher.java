package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class MaybeFlatMapPublisher<T, R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final w<T> f89137b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<? extends R>> f89138c;

    static final class FlatMapPublisherSubscriber<T, R> extends AtomicReference<q> implements io.reactivex.o<R>, t<T>, q {
        private static final long serialVersionUID = -8948264376121066672L;
        final p<? super R> downstream;
        final o<? super T, ? extends org.reactivestreams.o<? extends R>> mapper;
        final AtomicLong requested = new AtomicLong();
        b upstream;

        FlatMapPublisherSubscriber(p<? super R> pVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar) {
            this.downstream = pVar;
            this.mapper = oVar;
        }

        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(R r10) {
            this.downstream.onNext(r10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, qVar);
        }

        public void onSuccess(T t10) {
            try {
                ((org.reactivestreams.o) a.g(this.mapper.apply(t10), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.downstream.onError(th2);
            }
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this, this.requested, j10);
        }
    }

    public MaybeFlatMapPublisher(w<T> wVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar) {
        this.f89137b = wVar;
        this.f89138c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f89137b.a(new FlatMapPublisherSubscriber(pVar, this.f89138c));
    }
}
