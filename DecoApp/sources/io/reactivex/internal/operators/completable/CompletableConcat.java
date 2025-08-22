package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.q;
import pl.l;

public final class CompletableConcat extends a {

    /* renamed from: a  reason: collision with root package name */
    final o<? extends g> f88064a;

    /* renamed from: b  reason: collision with root package name */
    final int f88065b;

    static final class CompletableConcatSubscriber extends AtomicInteger implements io.reactivex.o<g>, b {
        private static final long serialVersionUID = 9032184911934499404L;
        volatile boolean active;
        int consumed;
        volatile boolean done;
        final d downstream;
        final ConcatInnerObserver inner = new ConcatInnerObserver(this);
        final int limit;
        final AtomicBoolean once = new AtomicBoolean();
        final int prefetch;
        pl.o<g> queue;
        int sourceFused;
        q upstream;

        static final class ConcatInnerObserver extends AtomicReference<b> implements d {
            private static final long serialVersionUID = -5454794857847146511L;
            final CompletableConcatSubscriber parent;

            ConcatInnerObserver(CompletableConcatSubscriber completableConcatSubscriber) {
                this.parent = completableConcatSubscriber;
            }

            public void onComplete() {
                this.parent.b();
            }

            public void onError(Throwable th2) {
                this.parent.c(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        CompletableConcatSubscriber(d dVar, int i10) {
            this.downstream = dVar;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.active) {
                        boolean z10 = this.done;
                        try {
                            g poll = this.queue.poll();
                            boolean z11 = poll == null;
                            if (!z10 || !z11) {
                                if (!z11) {
                                    this.active = true;
                                    poll.e(this.inner);
                                    e();
                                }
                            } else if (this.once.compareAndSet(false, true)) {
                                this.downstream.onComplete();
                                return;
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            c(th2);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.active = false;
            a();
        }

        /* access modifiers changed from: package-private */
        public void c(Throwable th2) {
            if (this.once.compareAndSet(false, true)) {
                this.upstream.cancel();
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        /* renamed from: d */
        public void onNext(g gVar) {
            if (this.sourceFused != 0 || this.queue.offer(gVar)) {
                a();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        public void dispose() {
            this.upstream.cancel();
            DisposableHelper.dispose(this.inner);
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (this.sourceFused != 1) {
                int i10 = this.consumed + 1;
                if (i10 == this.limit) {
                    this.consumed = 0;
                    this.upstream.request((long) i10);
                    return;
                }
                this.consumed = i10;
            }
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) this.inner.get());
        }

        public void onComplete() {
            this.done = true;
            a();
        }

        public void onError(Throwable th2) {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.inner);
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                int i10 = this.prefetch;
                long j10 = i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : (long) i10;
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceFused = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        a();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceFused = requestFusion;
                        this.queue = lVar;
                        this.downstream.onSubscribe(this);
                        qVar.request(j10);
                        return;
                    }
                }
                this.queue = this.prefetch == Integer.MAX_VALUE ? new io.reactivex.internal.queue.a<>(j.Y()) : new SpscArrayQueue<>(this.prefetch);
                this.downstream.onSubscribe(this);
                qVar.request(j10);
            }
        }
    }

    public CompletableConcat(o<? extends g> oVar, int i10) {
        this.f88064a = oVar;
        this.f88065b = i10;
    }

    public void M0(d dVar) {
        this.f88064a.subscribe(new CompletableConcatSubscriber(dVar, this.f88065b));
    }
}
