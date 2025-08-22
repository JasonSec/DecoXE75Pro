package io.reactivex.internal.subscriptions;

import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.q;

public class SubscriptionArbiter extends AtomicInteger implements q {
    private static final long serialVersionUID = -2189523197179400958L;
    q actual;
    final boolean cancelOnReplace;
    volatile boolean cancelled;
    final AtomicLong missedProduced = new AtomicLong();
    final AtomicLong missedRequested = new AtomicLong();
    final AtomicReference<q> missedSubscription = new AtomicReference<>();
    long requested;
    protected boolean unbounded;

    public SubscriptionArbiter(boolean z10) {
        this.cancelOnReplace = z10;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            drain();
        }
    }

    /* access modifiers changed from: package-private */
    public final void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    /* access modifiers changed from: package-private */
    public final void drainLoop() {
        int i10 = 1;
        long j10 = 0;
        q qVar = null;
        do {
            q qVar2 = this.missedSubscription.get();
            if (qVar2 != null) {
                qVar2 = this.missedSubscription.getAndSet((Object) null);
            }
            long j11 = this.missedRequested.get();
            if (j11 != 0) {
                j11 = this.missedRequested.getAndSet(0);
            }
            long j12 = this.missedProduced.get();
            if (j12 != 0) {
                j12 = this.missedProduced.getAndSet(0);
            }
            q qVar3 = this.actual;
            if (this.cancelled) {
                if (qVar3 != null) {
                    qVar3.cancel();
                    this.actual = null;
                }
                if (qVar2 != null) {
                    qVar2.cancel();
                }
            } else {
                long j13 = this.requested;
                if (j13 != Long.MAX_VALUE) {
                    j13 = b.c(j13, j11);
                    if (j13 != Long.MAX_VALUE) {
                        j13 -= j12;
                        if (j13 < 0) {
                            SubscriptionHelper.reportMoreProduced(j13);
                            j13 = 0;
                        }
                    }
                    this.requested = j13;
                }
                if (qVar2 != null) {
                    if (qVar3 != null && this.cancelOnReplace) {
                        qVar3.cancel();
                    }
                    this.actual = qVar2;
                    if (j13 != 0) {
                        j10 = b.c(j10, j13);
                        qVar = qVar2;
                    }
                } else if (!(qVar3 == null || j11 == 0)) {
                    j10 = b.c(j10, j11);
                    qVar = qVar3;
                }
            }
            i10 = addAndGet(-i10);
        } while (i10 != 0);
        if (j10 != 0) {
            qVar.request(j10);
        }
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
        return this.unbounded;
    }

    public final void produced(long j10) {
        if (!this.unbounded) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                b.a(this.missedProduced, j10);
                drain();
                return;
            }
            long j11 = this.requested;
            if (j11 != Long.MAX_VALUE) {
                long j12 = j11 - j10;
                if (j12 < 0) {
                    SubscriptionHelper.reportMoreProduced(j12);
                    j12 = 0;
                }
                this.requested = j12;
            }
            if (decrementAndGet() != 0) {
                drainLoop();
            }
        }
    }

    public final void request(long j10) {
        if (SubscriptionHelper.validate(j10) && !this.unbounded) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                b.a(this.missedRequested, j10);
                drain();
                return;
            }
            long j11 = this.requested;
            if (j11 != Long.MAX_VALUE) {
                long c10 = b.c(j11, j10);
                this.requested = c10;
                if (c10 == Long.MAX_VALUE) {
                    this.unbounded = true;
                }
            }
            q qVar = this.actual;
            if (decrementAndGet() != 0) {
                drainLoop();
            }
            if (qVar != null) {
                qVar.request(j10);
            }
        }
    }

    public final void setSubscription(q qVar) {
        if (this.cancelled) {
            qVar.cancel();
            return;
        }
        a.g(qVar, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            q andSet = this.missedSubscription.getAndSet(qVar);
            if (andSet != null && this.cancelOnReplace) {
                andSet.cancel();
            }
            drain();
            return;
        }
        q qVar2 = this.actual;
        if (qVar2 != null && this.cancelOnReplace) {
            qVar2.cancel();
        }
        this.actual = qVar;
        long j10 = this.requested;
        if (decrementAndGet() != 0) {
            drainLoop();
        }
        if (j10 != 0) {
            qVar.request(j10);
        }
    }
}
