package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicLong;
import ol.a;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.n;

public final class FlowableOnBackpressureBuffer<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final int f88357c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88358d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f88359e;

    /* renamed from: f  reason: collision with root package name */
    final a f88360f;

    static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements o<T> {
        private static final long serialVersionUID = -2514538129242366402L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final p<? super T> downstream;
        Throwable error;
        final a onOverflow;
        boolean outputFused;
        final n<T> queue;
        final AtomicLong requested = new AtomicLong();
        q upstream;

        BackpressureBufferSubscriber(p<? super T> pVar, int i10, boolean z10, boolean z11, a aVar) {
            this.downstream = pVar;
            this.onOverflow = aVar;
            this.delayError = z11;
            this.queue = z10 ? new io.reactivex.internal.queue.a<>(i10) : new SpscArrayQueue<>(i10);
        }

        /* access modifiers changed from: package-private */
        public boolean b(boolean z10, boolean z11, p<? super T> pVar) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (!this.delayError) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.queue.clear();
                        pVar.onError(th2);
                        return true;
                    } else if (!z11) {
                        return false;
                    } else {
                        pVar.onComplete();
                        return true;
                    }
                } else if (!z11) {
                    return false;
                } else {
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        pVar.onError(th3);
                    } else {
                        pVar.onComplete();
                    }
                    return true;
                }
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (!this.outputFused && getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void clear() {
            this.queue.clear();
        }

        /* access modifiers changed from: package-private */
        public void drain() {
            int i10;
            if (getAndIncrement() == 0) {
                n<T> nVar = this.queue;
                p<? super T> pVar = this.downstream;
                int i11 = 1;
                while (!b(this.done, nVar.isEmpty(), pVar)) {
                    long j10 = this.requested.get();
                    long j11 = 0;
                    while (true) {
                        i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        }
                        boolean z10 = this.done;
                        T poll = nVar.poll();
                        boolean z11 = poll == null;
                        if (!b(z10, z11, pVar)) {
                            if (z11) {
                                break;
                            }
                            pVar.onNext(poll);
                            j11++;
                        } else {
                            return;
                        }
                    }
                    if (i10 != 0 || !b(this.done, nVar.isEmpty(), pVar)) {
                        if (!(j11 == 0 || j10 == Long.MAX_VALUE)) {
                            this.requested.addAndGet(-j11);
                        }
                        i11 = addAndGet(-i11);
                        if (i11 == 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            } else {
                drain();
            }
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(th2);
            } else {
                drain();
            }
        }

        public void onNext(T t10) {
            if (!this.queue.offer(t10)) {
                this.upstream.cancel();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
                try {
                    this.onOverflow.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    missingBackpressureException.initCause(th2);
                }
                onError(missingBackpressureException);
            } else if (this.outputFused) {
                this.downstream.onNext(null);
            } else {
                drain();
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }

        @Nullable
        public T poll() throws Exception {
            return this.queue.poll();
        }

        public void request(long j10) {
            if (!this.outputFused && SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                drain();
            }
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    public FlowableOnBackpressureBuffer(j<T> jVar, int i10, boolean z10, boolean z11, a aVar) {
        super(jVar);
        this.f88357c = i10;
        this.f88358d = z10;
        this.f88359e = z11;
        this.f88360f = aVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new BackpressureBufferSubscriber(pVar, this.f88357c, this.f88358d, this.f88359e, this.f88360f));
    }
}
