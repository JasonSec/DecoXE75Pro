package io.reactivex.internal.operators.mixed;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class CompletableAndThenPublisher<R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final g f89096b;

    /* renamed from: c  reason: collision with root package name */
    final o<? extends R> f89097c;

    static final class AndThenPublisherSubscriber<R> extends AtomicReference<q> implements io.reactivex.o<R>, d, q {
        private static final long serialVersionUID = -8948264376121066672L;
        final p<? super R> downstream;
        o<? extends R> other;
        final AtomicLong requested = new AtomicLong();
        b upstream;

        AndThenPublisherSubscriber(p<? super R> pVar, o<? extends R> oVar) {
            this.downstream = pVar;
            this.other = oVar;
        }

        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }

        public void onComplete() {
            o<? extends R> oVar = this.other;
            if (oVar == null) {
                this.downstream.onComplete();
                return;
            }
            this.other = null;
            oVar.subscribe(this);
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

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this, this.requested, j10);
        }
    }

    public CompletableAndThenPublisher(g gVar, o<? extends R> oVar) {
        this.f89096b = gVar;
        this.f89097c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f89096b.e(new AndThenPublisherSubscriber(pVar, this.f89097c));
    }
}
