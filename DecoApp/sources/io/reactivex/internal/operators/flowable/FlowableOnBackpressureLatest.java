package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableOnBackpressureLatest<T> extends a<T, T> {

    static final class BackpressureLatestSubscriber<T> extends AtomicInteger implements o<T>, q {
        private static final long serialVersionUID = 163080509307634843L;
        volatile boolean cancelled;
        final AtomicReference<T> current = new AtomicReference<>();
        volatile boolean done;
        final p<? super T> downstream;
        Throwable error;
        final AtomicLong requested = new AtomicLong();
        q upstream;

        BackpressureLatestSubscriber(p<? super T> pVar) {
            this.downstream = pVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10, boolean z11, p<?> pVar, AtomicReference<T> atomicReference) {
            if (this.cancelled) {
                atomicReference.lazySet((Object) null);
                return true;
            } else if (!z10) {
                return false;
            } else {
                Throwable th2 = this.error;
                if (th2 != null) {
                    atomicReference.lazySet((Object) null);
                    pVar.onError(th2);
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    pVar.onComplete();
                    return true;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            boolean z10;
            if (getAndIncrement() == 0) {
                p<? super T> pVar = this.downstream;
                AtomicLong atomicLong = this.requested;
                AtomicReference<T> atomicReference = this.current;
                int i10 = 1;
                do {
                    long j10 = 0;
                    while (true) {
                        z10 = false;
                        if (j10 == atomicLong.get()) {
                            break;
                        }
                        boolean z11 = this.done;
                        T andSet = atomicReference.getAndSet((Object) null);
                        boolean z12 = andSet == null;
                        if (!a(z11, z12, pVar, atomicReference)) {
                            if (z12) {
                                break;
                            }
                            pVar.onNext(andSet);
                            j10++;
                        } else {
                            return;
                        }
                    }
                    if (j10 == atomicLong.get()) {
                        boolean z13 = this.done;
                        if (atomicReference.get() == null) {
                            z10 = true;
                        }
                        if (a(z13, z10, pVar, atomicReference)) {
                            return;
                        }
                    }
                    if (j10 != 0) {
                        b.e(atomicLong, j10);
                    }
                    i10 = addAndGet(-i10);
                } while (i10 != 0);
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.current.lazySet((Object) null);
                }
            }
        }

        public void onComplete() {
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            b();
        }

        public void onNext(T t10) {
            this.current.lazySet(t10);
            b();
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
                b.a(this.requested, j10);
                b();
            }
        }
    }

    public FlowableOnBackpressureLatest(j<T> jVar) {
        super(jVar);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new BackpressureLatestSubscriber(pVar));
    }
}
