package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscribers.g;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableConcatMapEager<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<? extends R>> f88231c;

    /* renamed from: d  reason: collision with root package name */
    final int f88232d;

    /* renamed from: e  reason: collision with root package name */
    final int f88233e;

    /* renamed from: f  reason: collision with root package name */
    final ErrorMode f88234f;

    static final class ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements io.reactivex.o<T>, q, g<R> {
        private static final long serialVersionUID = -4255299542215038287L;
        volatile boolean cancelled;
        volatile InnerQueuedSubscriber<R> current;
        volatile boolean done;
        final p<? super R> downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final o<? super T, ? extends org.reactivestreams.o<? extends R>> mapper;
        final int maxConcurrency;
        final int prefetch;
        final AtomicLong requested = new AtomicLong();
        final a<InnerQueuedSubscriber<R>> subscribers;
        q upstream;

        ConcatMapEagerDelayErrorSubscriber(p<? super R> pVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, int i11, ErrorMode errorMode2) {
            this.downstream = pVar;
            this.mapper = oVar;
            this.maxConcurrency = i10;
            this.prefetch = i11;
            this.errorMode = errorMode2;
            this.subscribers = new a<>(Math.min(i11, i10));
        }

        public void a(InnerQueuedSubscriber<R> innerQueuedSubscriber, R r10) {
            if (innerQueuedSubscriber.queue().offer(r10)) {
                drain();
                return;
            }
            innerQueuedSubscriber.cancel();
            c(innerQueuedSubscriber, new MissingBackpressureException());
        }

        public void b(InnerQueuedSubscriber<R> innerQueuedSubscriber) {
            innerQueuedSubscriber.setDone();
            drain();
        }

        public void c(InnerQueuedSubscriber<R> innerQueuedSubscriber, Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                innerQueuedSubscriber.setDone();
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                drain();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                e();
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0005, code lost:
            if (r0 != null) goto L_0x0007;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
            r0.cancel();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x000a, code lost:
            r0 = r2.subscribers.poll();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0012, code lost:
            if (r0 == null) goto L_0x0015;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void d() {
            /*
                r2 = this;
                io.reactivex.internal.subscribers.InnerQueuedSubscriber<R> r0 = r2.current
                r1 = 0
                r2.current = r1
                if (r0 == 0) goto L_0x000a
            L_0x0007:
                r0.cancel()
            L_0x000a:
                io.reactivex.internal.queue.a<io.reactivex.internal.subscribers.InnerQueuedSubscriber<R>> r0 = r2.subscribers
                java.lang.Object r0 = r0.poll()
                io.reactivex.internal.subscribers.InnerQueuedSubscriber r0 = (io.reactivex.internal.subscribers.InnerQueuedSubscriber) r0
                if (r0 == 0) goto L_0x0015
                goto L_0x0007
            L_0x0015:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber.d():void");
        }

        public void drain() {
            InnerQueuedSubscriber<R> innerQueuedSubscriber;
            int i10;
            long j10;
            long j11;
            boolean z10;
            pl.o<R> queue;
            int i11;
            if (getAndIncrement() == 0) {
                InnerQueuedSubscriber<R> innerQueuedSubscriber2 = this.current;
                p<? super R> pVar = this.downstream;
                ErrorMode errorMode2 = this.errorMode;
                int i12 = 1;
                while (true) {
                    long j12 = this.requested.get();
                    if (innerQueuedSubscriber2 != null) {
                        innerQueuedSubscriber = innerQueuedSubscriber2;
                    } else if (errorMode2 == ErrorMode.END || ((Throwable) this.errors.get()) == null) {
                        boolean z11 = this.done;
                        innerQueuedSubscriber = this.subscribers.poll();
                        if (z11 && innerQueuedSubscriber == null) {
                            Throwable terminate = this.errors.terminate();
                            if (terminate != null) {
                                pVar.onError(terminate);
                                return;
                            } else {
                                pVar.onComplete();
                                return;
                            }
                        } else if (innerQueuedSubscriber != null) {
                            this.current = innerQueuedSubscriber;
                        }
                    } else {
                        d();
                        pVar.onError(this.errors.terminate());
                        return;
                    }
                    if (innerQueuedSubscriber == null || (queue = innerQueuedSubscriber.queue()) == null) {
                        i10 = i12;
                        z10 = false;
                        j11 = 0;
                        j10 = 0;
                    } else {
                        j10 = 0;
                        while (true) {
                            i11 = (j10 > j12 ? 1 : (j10 == j12 ? 0 : -1));
                            i10 = i12;
                            if (i11 == 0) {
                                break;
                            } else if (this.cancelled) {
                                d();
                                return;
                            } else if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.errors.get()) == null) {
                                boolean isDone = innerQueuedSubscriber.isDone();
                                try {
                                    R poll = queue.poll();
                                    boolean z12 = poll == null;
                                    if (isDone && z12) {
                                        this.current = null;
                                        this.upstream.request(1);
                                        innerQueuedSubscriber = null;
                                        z10 = true;
                                        break;
                                    } else if (z12) {
                                        break;
                                    } else {
                                        pVar.onNext(poll);
                                        j10++;
                                        innerQueuedSubscriber.requestOne();
                                        i12 = i10;
                                    }
                                } catch (Throwable th2) {
                                    Throwable th3 = th2;
                                    io.reactivex.exceptions.a.b(th3);
                                    this.current = null;
                                    innerQueuedSubscriber.cancel();
                                    d();
                                    pVar.onError(th3);
                                    return;
                                }
                            } else {
                                this.current = null;
                                innerQueuedSubscriber.cancel();
                                d();
                                pVar.onError(this.errors.terminate());
                                return;
                            }
                        }
                        z10 = false;
                        if (i11 == 0) {
                            if (this.cancelled) {
                                d();
                                return;
                            } else if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.errors.get()) == null) {
                                boolean isDone2 = innerQueuedSubscriber.isDone();
                                boolean isEmpty = queue.isEmpty();
                                if (isDone2 && isEmpty) {
                                    this.current = null;
                                    this.upstream.request(1);
                                    innerQueuedSubscriber = null;
                                    z10 = true;
                                }
                            } else {
                                this.current = null;
                                innerQueuedSubscriber.cancel();
                                d();
                                pVar.onError(this.errors.terminate());
                                return;
                            }
                        }
                        j11 = 0;
                    }
                    if (!(j10 == j11 || j12 == Long.MAX_VALUE)) {
                        this.requested.addAndGet(-j10);
                    }
                    if (z10) {
                        innerQueuedSubscriber2 = innerQueuedSubscriber;
                        i12 = i10;
                    } else {
                        i12 = addAndGet(-i10);
                        if (i12 != 0) {
                            innerQueuedSubscriber2 = innerQueuedSubscriber;
                        } else {
                            return;
                        }
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (getAndIncrement() == 0) {
                do {
                    d();
                } while (decrementAndGet() != 0);
            }
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                drain();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            try {
                org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null Publisher");
                InnerQueuedSubscriber innerQueuedSubscriber = new InnerQueuedSubscriber(this, this.prefetch);
                if (!this.cancelled) {
                    this.subscribers.offer(innerQueuedSubscriber);
                    oVar.subscribe(innerQueuedSubscriber);
                    if (this.cancelled) {
                        innerQueuedSubscriber.cancel();
                        e();
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                int i10 = this.maxConcurrency;
                qVar.request(i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : (long) i10);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                drain();
            }
        }
    }

    public FlowableConcatMapEager(j<T> jVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar, int i10, int i11, ErrorMode errorMode) {
        super(jVar);
        this.f88231c = oVar;
        this.f88232d = i10;
        this.f88233e = i11;
        this.f88234f = errorMode;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f88548b.k6(new ConcatMapEagerDelayErrorSubscriber(pVar, this.f88231c, this.f88232d, this.f88233e, this.f88234f));
    }
}
