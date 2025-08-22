package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicLong;
import ol.g;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableOnBackpressureDrop<T> extends a<T, T> implements g<T> {

    /* renamed from: c  reason: collision with root package name */
    final g<? super T> f88365c;

    static final class BackpressureDropSubscriber<T> extends AtomicLong implements o<T>, q {
        private static final long serialVersionUID = -6246093802440953054L;
        boolean done;
        final p<? super T> downstream;
        final g<? super T> onDrop;
        q upstream;

        BackpressureDropSubscriber(p<? super T> pVar, g<? super T> gVar) {
            this.downstream = pVar;
            this.onDrop = gVar;
        }

        public void cancel() {
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.done = true;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                if (get() != 0) {
                    this.downstream.onNext(t10);
                    b.e(this, 1);
                    return;
                }
                try {
                    this.onDrop.accept(t10);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this, j10);
            }
        }
    }

    public FlowableOnBackpressureDrop(j<T> jVar) {
        super(jVar);
        this.f88365c = this;
    }

    public FlowableOnBackpressureDrop(j<T> jVar, g<? super T> gVar) {
        super(jVar);
        this.f88365c = gVar;
    }

    public void accept(T t10) {
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new BackpressureDropSubscriber(pVar, this.f88365c));
    }
}
