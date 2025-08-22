package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    final Callable<U> f88200c;

    /* renamed from: d  reason: collision with root package name */
    final o<? extends Open> f88201d;

    /* renamed from: e  reason: collision with root package name */
    final ol.o<? super Open, ? extends o<? extends Close>> f88202e;

    static final class BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = -8466418554264089604L;
        final ol.o<? super Open, ? extends o<? extends Close>> bufferClose;
        final o<? extends Open> bufferOpen;
        final Callable<C> bufferSupplier;
        Map<Long, C> buffers = new LinkedHashMap();
        volatile boolean cancelled;
        volatile boolean done;
        final p<? super C> downstream;
        long emitted;
        final AtomicThrowable errors = new AtomicThrowable();
        long index;
        final a<C> queue = new a<>(j.Y());
        final AtomicLong requested = new AtomicLong();
        final io.reactivex.disposables.a subscribers = new io.reactivex.disposables.a();
        final AtomicReference<q> upstream = new AtomicReference<>();

        static final class BufferOpenSubscriber<Open> extends AtomicReference<q> implements io.reactivex.o<Open>, b {
            private static final long serialVersionUID = -8498650778633225126L;
            final BufferBoundarySubscriber<?, ?, Open, ?> parent;

            BufferOpenSubscriber(BufferBoundarySubscriber<?, ?, Open, ?> bufferBoundarySubscriber) {
                this.parent = bufferBoundarySubscriber;
            }

            public void dispose() {
                SubscriptionHelper.cancel(this);
            }

            public boolean isDisposed() {
                return get() == SubscriptionHelper.CANCELLED;
            }

            public void onComplete() {
                lazySet(SubscriptionHelper.CANCELLED);
                this.parent.e(this);
            }

            public void onError(Throwable th2) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.parent.a(this, th2);
            }

            public void onNext(Open open) {
                this.parent.d(open);
            }

            public void onSubscribe(q qVar) {
                SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
            }
        }

        BufferBoundarySubscriber(p<? super C> pVar, o<? extends Open> oVar, ol.o<? super Open, ? extends o<? extends Close>> oVar2, Callable<C> callable) {
            this.downstream = pVar;
            this.bufferSupplier = callable;
            this.bufferOpen = oVar;
            this.bufferClose = oVar2;
        }

        /* access modifiers changed from: package-private */
        public void a(b bVar, Throwable th2) {
            SubscriptionHelper.cancel(this.upstream);
            this.subscribers.c(bVar);
            onError(th2);
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
            if (r4 == false) goto L_0x002f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
            r3.done = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x002f, code lost:
            c();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(io.reactivex.internal.operators.flowable.FlowableBufferBoundary.BufferCloseSubscriber<T, C> r4, long r5) {
            /*
                r3 = this;
                io.reactivex.disposables.a r0 = r3.subscribers
                r0.c(r4)
                io.reactivex.disposables.a r4 = r3.subscribers
                int r4 = r4.g()
                r0 = 1
                if (r4 != 0) goto L_0x0015
                java.util.concurrent.atomic.AtomicReference<org.reactivestreams.q> r4 = r3.upstream
                io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r4)
                r4 = r0
                goto L_0x0016
            L_0x0015:
                r4 = 0
            L_0x0016:
                monitor-enter(r3)
                java.util.Map<java.lang.Long, C> r1 = r3.buffers     // Catch:{ all -> 0x0033 }
                if (r1 != 0) goto L_0x001d
                monitor-exit(r3)     // Catch:{ all -> 0x0033 }
                return
            L_0x001d:
                io.reactivex.internal.queue.a<C> r2 = r3.queue     // Catch:{ all -> 0x0033 }
                java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0033 }
                java.lang.Object r5 = r1.remove(r5)     // Catch:{ all -> 0x0033 }
                r2.offer(r5)     // Catch:{ all -> 0x0033 }
                monitor-exit(r3)     // Catch:{ all -> 0x0033 }
                if (r4 == 0) goto L_0x002f
                r3.done = r0
            L_0x002f:
                r3.c()
                return
            L_0x0033:
                r4 = move-exception
                monitor-exit(r3)     // Catch:{ all -> 0x0033 }
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBufferBoundary.BufferBoundarySubscriber.b(io.reactivex.internal.operators.flowable.FlowableBufferBoundary$BufferCloseSubscriber, long):void");
        }

        /* access modifiers changed from: package-private */
        public void c() {
            int i10;
            if (getAndIncrement() == 0) {
                long j10 = this.emitted;
                p<? super C> pVar = this.downstream;
                a<C> aVar = this.queue;
                int i11 = 1;
                loop0:
                do {
                    long j11 = this.requested.get();
                    while (true) {
                        i10 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                        if (i10 != 0) {
                            if (!this.cancelled) {
                                boolean z10 = this.done;
                                if (z10 && this.errors.get() != null) {
                                    break loop0;
                                }
                                Collection collection = (Collection) aVar.poll();
                                boolean z11 = collection == null;
                                if (z10 && z11) {
                                    pVar.onComplete();
                                    return;
                                } else if (z11) {
                                    break;
                                } else {
                                    pVar.onNext(collection);
                                    j10++;
                                }
                            } else {
                                aVar.clear();
                                return;
                            }
                        } else {
                            break;
                        }
                    }
                    if (i10 == 0) {
                        if (this.cancelled) {
                            aVar.clear();
                            return;
                        } else if (this.done) {
                            if (this.errors.get() != null) {
                                aVar.clear();
                                pVar.onError(this.errors.terminate());
                                return;
                            } else if (aVar.isEmpty()) {
                                pVar.onComplete();
                                return;
                            }
                        }
                    }
                    this.emitted = j10;
                    i11 = addAndGet(-i11);
                } while (i11 != 0);
            }
        }

        public void cancel() {
            if (SubscriptionHelper.cancel(this.upstream)) {
                this.cancelled = true;
                this.subscribers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                if (getAndIncrement() != 0) {
                    this.queue.clear();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d(Open open) {
            try {
                Collection collection = (Collection) io.reactivex.internal.functions.a.g(this.bufferSupplier.call(), "The bufferSupplier returned a null Collection");
                o oVar = (o) io.reactivex.internal.functions.a.g(this.bufferClose.apply(open), "The bufferClose returned a null Publisher");
                long j10 = this.index;
                this.index = 1 + j10;
                synchronized (this) {
                    Map<Long, C> map = this.buffers;
                    if (map != null) {
                        map.put(Long.valueOf(j10), collection);
                        BufferCloseSubscriber bufferCloseSubscriber = new BufferCloseSubscriber(this, j10);
                        this.subscribers.b(bufferCloseSubscriber);
                        oVar.subscribe(bufferCloseSubscriber);
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                SubscriptionHelper.cancel(this.upstream);
                onError(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public void e(BufferOpenSubscriber<Open> bufferOpenSubscriber) {
            this.subscribers.c(bufferOpenSubscriber);
            if (this.subscribers.g() == 0) {
                SubscriptionHelper.cancel(this.upstream);
                this.done = true;
                c();
            }
        }

        public void onComplete() {
            this.subscribers.dispose();
            synchronized (this) {
                Map<Long, C> map = this.buffers;
                if (map != null) {
                    for (C offer : map.values()) {
                        this.queue.offer(offer);
                    }
                    this.buffers = null;
                    this.done = true;
                    c();
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                this.subscribers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                this.done = true;
                c();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            synchronized (this) {
                Map<Long, C> map = this.buffers;
                if (map != null) {
                    for (C add : map.values()) {
                        add.add(t10);
                    }
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this.upstream, qVar)) {
                BufferOpenSubscriber bufferOpenSubscriber = new BufferOpenSubscriber(this);
                this.subscribers.b(bufferOpenSubscriber);
                this.bufferOpen.subscribe(bufferOpenSubscriber);
                qVar.request(Long.MAX_VALUE);
            }
        }

        public void request(long j10) {
            io.reactivex.internal.util.b.a(this.requested, j10);
            c();
        }
    }

    static final class BufferCloseSubscriber<T, C extends Collection<? super T>> extends AtomicReference<q> implements io.reactivex.o<Object>, b {
        private static final long serialVersionUID = -8498650778633225126L;
        final long index;
        final BufferBoundarySubscriber<T, C, ?, ?> parent;

        BufferCloseSubscriber(BufferBoundarySubscriber<T, C, ?, ?> bufferBoundarySubscriber, long j10) {
            this.parent = bufferBoundarySubscriber;
            this.index = j10;
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.parent.b(this, this.index);
            }
        }

        public void onError(Throwable th2) {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.parent.a(this, th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(Object obj) {
            q qVar = (q) get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar != subscriptionHelper) {
                lazySet(subscriptionHelper);
                qVar.cancel();
                this.parent.b(this, this.index);
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
        }
    }

    public FlowableBufferBoundary(j<T> jVar, o<? extends Open> oVar, ol.o<? super Open, ? extends o<? extends Close>> oVar2, Callable<U> callable) {
        super(jVar);
        this.f88201d = oVar;
        this.f88202e = oVar2;
        this.f88200c = callable;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(pVar, this.f88201d, this.f88202e, this.f88200c);
        pVar.onSubscribe(bufferBoundarySubscriber);
        this.f88548b.k6(bufferBoundarySubscriber);
    }
}
