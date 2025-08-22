package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.n;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.q;
import pl.l;

public final class InnerQueuedSubscriber<T> extends AtomicReference<q> implements o<T>, q {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final g<T> parent;
    final int prefetch;
    long produced;
    volatile pl.o<T> queue;

    public InnerQueuedSubscriber(g<T> gVar, int i10) {
        this.parent = gVar;
        this.prefetch = i10;
        this.limit = i10 - (i10 >> 2);
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    public void onComplete() {
        this.parent.b(this);
    }

    public void onError(Throwable th2) {
        this.parent.c(this, th2);
    }

    public void onNext(T t10) {
        if (this.fusionMode == 0) {
            this.parent.a(this, t10);
        } else {
            this.parent.drain();
        }
    }

    public void onSubscribe(q qVar) {
        if (SubscriptionHelper.setOnce(this, qVar)) {
            if (qVar instanceof l) {
                l lVar = (l) qVar;
                int requestFusion = lVar.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = lVar;
                    this.done = true;
                    this.parent.b(this);
                    return;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = lVar;
                    n.j(qVar, this.prefetch);
                    return;
                }
            }
            this.queue = n.c(this.prefetch);
            n.j(qVar, this.prefetch);
        }
    }

    public pl.o<T> queue() {
        return this.queue;
    }

    public void request(long j10) {
        if (this.fusionMode != 1) {
            long j11 = this.produced + j10;
            if (j11 >= ((long) this.limit)) {
                this.produced = 0;
                ((q) get()).request(j11);
                return;
            }
            this.produced = j11;
        }
    }

    public void requestOne() {
        if (this.fusionMode != 1) {
            long j10 = this.produced + 1;
            if (j10 == ((long) this.limit)) {
                this.produced = 0;
                ((q) get()).request(j10);
                return;
            }
            this.produced = j10;
        }
    }

    public void setDone() {
        this.done = true;
    }
}
