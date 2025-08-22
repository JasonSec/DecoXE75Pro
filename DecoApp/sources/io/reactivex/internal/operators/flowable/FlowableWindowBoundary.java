package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableWindowBoundary<T, B> extends a<T, j<T>> {

    /* renamed from: c  reason: collision with root package name */
    final o<B> f88524c;

    /* renamed from: d  reason: collision with root package name */
    final int f88525d;

    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements io.reactivex.o<T>, q, Runnable {

        /* renamed from: a  reason: collision with root package name */
        static final Object f88526a = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final a<T, B> boundarySubscriber = new a<>(this);
        final int capacityHint;
        volatile boolean done;
        final p<? super j<T>> downstream;
        long emitted;
        final AtomicThrowable errors = new AtomicThrowable();
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicLong requested = new AtomicLong();
        final AtomicBoolean stopWindows = new AtomicBoolean();
        final AtomicReference<q> upstream = new AtomicReference<>();
        UnicastProcessor<T> window;
        final AtomicInteger windows = new AtomicInteger(1);

        WindowBoundaryMainSubscriber(p<? super j<T>> pVar, int i10) {
            this.downstream = pVar;
            this.capacityHint = i10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                p<? super j<T>> pVar = this.downstream;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                long j10 = this.emitted;
                int i10 = 1;
                while (this.windows.get() != 0) {
                    UnicastProcessor<T> unicastProcessor = this.window;
                    boolean z10 = this.done;
                    if (!z10 || atomicThrowable.get() == null) {
                        Object poll = mpscLinkedQueue.poll();
                        boolean z11 = poll == null;
                        if (z10 && z11) {
                            Throwable terminate = atomicThrowable.terminate();
                            if (terminate == null) {
                                if (unicastProcessor != null) {
                                    this.window = null;
                                    unicastProcessor.onComplete();
                                }
                                pVar.onComplete();
                                return;
                            }
                            if (unicastProcessor != null) {
                                this.window = null;
                                unicastProcessor.onError(terminate);
                            }
                            pVar.onError(terminate);
                            return;
                        } else if (z11) {
                            this.emitted = j10;
                            i10 = addAndGet(-i10);
                            if (i10 == 0) {
                                return;
                            }
                        } else if (poll != f88526a) {
                            unicastProcessor.onNext(poll);
                        } else {
                            if (unicastProcessor != null) {
                                this.window = null;
                                unicastProcessor.onComplete();
                            }
                            if (!this.stopWindows.get()) {
                                UnicastProcessor<T> V8 = UnicastProcessor.V8(this.capacityHint, this);
                                this.window = V8;
                                this.windows.getAndIncrement();
                                if (j10 != this.requested.get()) {
                                    j10++;
                                    pVar.onNext(V8);
                                } else {
                                    SubscriptionHelper.cancel(this.upstream);
                                    this.boundarySubscriber.dispose();
                                    atomicThrowable.addThrowable(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                                    this.done = true;
                                }
                            }
                        }
                    } else {
                        mpscLinkedQueue.clear();
                        Throwable terminate2 = atomicThrowable.terminate();
                        if (unicastProcessor != null) {
                            this.window = null;
                            unicastProcessor.onError(terminate2);
                        }
                        pVar.onError(terminate2);
                        return;
                    }
                }
                mpscLinkedQueue.clear();
                this.window = null;
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            SubscriptionHelper.cancel(this.upstream);
            this.done = true;
            a();
        }

        /* access modifiers changed from: package-private */
        public void c(Throwable th2) {
            SubscriptionHelper.cancel(this.upstream);
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                a();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void cancel() {
            if (this.stopWindows.compareAndSet(false, true)) {
                this.boundarySubscriber.dispose();
                if (this.windows.decrementAndGet() == 0) {
                    SubscriptionHelper.cancel(this.upstream);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.queue.offer(f88526a);
            a();
        }

        public void onComplete() {
            this.boundarySubscriber.dispose();
            this.done = true;
            a();
        }

        public void onError(Throwable th2) {
            this.boundarySubscriber.dispose();
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                a();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            this.queue.offer(t10);
            a();
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this.upstream, qVar, Long.MAX_VALUE);
        }

        public void request(long j10) {
            b.a(this.requested, j10);
        }

        public void run() {
            if (this.windows.decrementAndGet() == 0) {
                SubscriptionHelper.cancel(this.upstream);
            }
        }
    }

    static final class a<T, B> extends io.reactivex.subscribers.b<B> {

        /* renamed from: b  reason: collision with root package name */
        final WindowBoundaryMainSubscriber<T, B> f88527b;

        /* renamed from: c  reason: collision with root package name */
        boolean f88528c;

        a(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.f88527b = windowBoundaryMainSubscriber;
        }

        public void onComplete() {
            if (!this.f88528c) {
                this.f88528c = true;
                this.f88527b.b();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88528c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88528c = true;
            this.f88527b.c(th2);
        }

        public void onNext(B b10) {
            if (!this.f88528c) {
                this.f88527b.d();
            }
        }
    }

    public FlowableWindowBoundary(j<T> jVar, o<B> oVar, int i10) {
        super(jVar);
        this.f88524c = oVar;
        this.f88525d = i10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super j<T>> pVar) {
        WindowBoundaryMainSubscriber windowBoundaryMainSubscriber = new WindowBoundaryMainSubscriber(pVar, this.f88525d);
        pVar.onSubscribe(windowBoundaryMainSubscriber);
        windowBoundaryMainSubscriber.d();
        this.f88524c.subscribe(windowBoundaryMainSubscriber.boundarySubscriber);
        this.f88548b.k6(windowBoundaryMainSubscriber);
    }
}
