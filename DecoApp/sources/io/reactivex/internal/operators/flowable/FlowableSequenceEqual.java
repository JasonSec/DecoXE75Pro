package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.d;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class FlowableSequenceEqual<T> extends j<Boolean> {

    /* renamed from: b  reason: collision with root package name */
    final o<? extends T> f88455b;

    /* renamed from: c  reason: collision with root package name */
    final o<? extends T> f88456c;

    /* renamed from: d  reason: collision with root package name */
    final d<? super T, ? super T> f88457d;

    /* renamed from: e  reason: collision with root package name */
    final int f88458e;

    static final class EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements a {
        private static final long serialVersionUID = -6178010334400373240L;
        final d<? super T, ? super T> comparer;
        final AtomicThrowable error;
        final EqualSubscriber<T> first;
        final EqualSubscriber<T> second;

        /* renamed from: v1  reason: collision with root package name */
        T f88459v1;

        /* renamed from: v2  reason: collision with root package name */
        T f88460v2;
        final AtomicInteger wip = new AtomicInteger();

        EqualCoordinator(p<? super Boolean> pVar, int i10, d<? super T, ? super T> dVar) {
            super(pVar);
            this.comparer = dVar;
            this.first = new EqualSubscriber<>(this, i10);
            this.second = new EqualSubscriber<>(this, i10);
            this.error = new AtomicThrowable();
        }

        public void a(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                drain();
            } else {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.first.a();
            this.first.b();
            this.second.a();
            this.second.b();
        }

        public void cancel() {
            super.cancel();
            this.first.a();
            this.second.a();
            if (this.wip.getAndIncrement() == 0) {
                this.first.b();
                this.second.b();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(o<? extends T> oVar, o<? extends T> oVar2) {
            oVar.subscribe(this.first);
            oVar2.subscribe(this.second);
        }

        public void drain() {
            if (this.wip.getAndIncrement() == 0) {
                int i10 = 1;
                do {
                    pl.o<T> oVar = this.first.queue;
                    pl.o<T> oVar2 = this.second.queue;
                    if (oVar != null && oVar2 != null) {
                        while (!isCancelled()) {
                            if (((Throwable) this.error.get()) != null) {
                                b();
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                            boolean z10 = this.first.done;
                            T t10 = this.f88459v1;
                            if (t10 == null) {
                                try {
                                    t10 = oVar.poll();
                                    this.f88459v1 = t10;
                                } catch (Throwable th2) {
                                    io.reactivex.exceptions.a.b(th2);
                                    b();
                                    this.error.addThrowable(th2);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                            boolean z11 = false;
                            boolean z12 = t10 == null;
                            boolean z13 = this.second.done;
                            T t11 = this.f88460v2;
                            if (t11 == null) {
                                try {
                                    t11 = oVar2.poll();
                                    this.f88460v2 = t11;
                                } catch (Throwable th3) {
                                    io.reactivex.exceptions.a.b(th3);
                                    b();
                                    this.error.addThrowable(th3);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                            if (t11 == null) {
                                z11 = true;
                            }
                            if (z10 && z13 && z12 && z11) {
                                complete(Boolean.TRUE);
                                return;
                            } else if (z10 && z13 && z12 != z11) {
                                b();
                                complete(Boolean.FALSE);
                                return;
                            } else if (!z12 && !z11) {
                                try {
                                    if (!this.comparer.a(t10, t11)) {
                                        b();
                                        complete(Boolean.FALSE);
                                        return;
                                    }
                                    this.f88459v1 = null;
                                    this.f88460v2 = null;
                                    this.first.c();
                                    this.second.c();
                                } catch (Throwable th4) {
                                    io.reactivex.exceptions.a.b(th4);
                                    b();
                                    this.error.addThrowable(th4);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                        }
                        this.first.b();
                        this.second.b();
                        return;
                    } else if (isCancelled()) {
                        this.first.b();
                        this.second.b();
                        return;
                    } else if (((Throwable) this.error.get()) != null) {
                        b();
                        this.downstream.onError(this.error.terminate());
                        return;
                    }
                    i10 = this.wip.addAndGet(-i10);
                } while (i10 != 0);
            }
        }
    }

    static final class EqualSubscriber<T> extends AtomicReference<q> implements io.reactivex.o<T> {
        private static final long serialVersionUID = 4804128302091633067L;
        volatile boolean done;
        final int limit;
        final a parent;
        final int prefetch;
        long produced;
        volatile pl.o<T> queue;
        int sourceMode;

        EqualSubscriber(a aVar, int i10) {
            this.parent = aVar;
            this.limit = i10 - (i10 >> 2);
            this.prefetch = i10;
        }

        public void a() {
            SubscriptionHelper.cancel(this);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            pl.o<T> oVar = this.queue;
            if (oVar != null) {
                oVar.clear();
            }
        }

        public void c() {
            if (this.sourceMode != 1) {
                long j10 = this.produced + 1;
                if (j10 >= ((long) this.limit)) {
                    this.produced = 0;
                    ((q) get()).request(j10);
                    return;
                }
                this.produced = j10;
            }
        }

        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        public void onError(Throwable th2) {
            this.parent.a(th2);
        }

        public void onNext(T t10) {
            if (this.sourceMode != 0 || this.queue.offer(t10)) {
                this.parent.drain();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this, qVar)) {
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        this.parent.drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        qVar.request((long) this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                qVar.request((long) this.prefetch);
            }
        }
    }

    interface a {
        void a(Throwable th2);

        void drain();
    }

    public FlowableSequenceEqual(o<? extends T> oVar, o<? extends T> oVar2, d<? super T, ? super T> dVar, int i10) {
        this.f88455b = oVar;
        this.f88456c = oVar2;
        this.f88457d = dVar;
        this.f88458e = i10;
    }

    public void l6(p<? super Boolean> pVar) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(pVar, this.f88458e, this.f88457d);
        pVar.onSubscribe(equalCoordinator);
        equalCoordinator.d(this.f88455b, this.f88456c);
    }
}
