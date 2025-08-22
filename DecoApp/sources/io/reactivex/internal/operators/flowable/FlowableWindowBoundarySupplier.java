package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableWindowBoundarySupplier<T, B> extends a<T, j<T>> {

    /* renamed from: c  reason: collision with root package name */
    final Callable<? extends o<B>> f88529c;

    /* renamed from: d  reason: collision with root package name */
    final int f88530d;

    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements io.reactivex.o<T>, q, Runnable {

        /* renamed from: a  reason: collision with root package name */
        static final a<Object, Object> f88531a = new a<>((WindowBoundaryMainSubscriber) null);

        /* renamed from: b  reason: collision with root package name */
        static final Object f88532b = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final AtomicReference<a<T, B>> boundarySubscriber = new AtomicReference<>();
        final int capacityHint;
        volatile boolean done;
        final p<? super j<T>> downstream;
        long emitted;
        final AtomicThrowable errors = new AtomicThrowable();
        final Callable<? extends o<B>> other;
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicLong requested;
        final AtomicBoolean stopWindows = new AtomicBoolean();
        q upstream;
        UnicastProcessor<T> window;
        final AtomicInteger windows = new AtomicInteger(1);

        WindowBoundaryMainSubscriber(p<? super j<T>> pVar, int i10, Callable<? extends o<B>> callable) {
            this.downstream = pVar;
            this.capacityHint = i10;
            this.other = callable;
            this.requested = new AtomicLong();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            AtomicReference<a<T, B>> atomicReference = this.boundarySubscriber;
            a<Object, Object> aVar = f88531a;
            b andSet = atomicReference.getAndSet(aVar);
            if (andSet != null && andSet != aVar) {
                andSet.dispose();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            MissingBackpressureException th2;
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
                        } else if (poll != f88532b) {
                            unicastProcessor.onNext(poll);
                        } else {
                            if (unicastProcessor != null) {
                                this.window = null;
                                unicastProcessor.onComplete();
                            }
                            if (!this.stopWindows.get()) {
                                if (j10 != this.requested.get()) {
                                    UnicastProcessor<T> V8 = UnicastProcessor.V8(this.capacityHint, this);
                                    this.window = V8;
                                    this.windows.getAndIncrement();
                                    try {
                                        o oVar = (o) io.reactivex.internal.functions.a.g(this.other.call(), "The other Callable returned a null Publisher");
                                        a aVar = new a(this);
                                        if (androidx.camera.view.o.a(this.boundarySubscriber, (Object) null, aVar)) {
                                            oVar.subscribe(aVar);
                                            j10++;
                                            pVar.onNext(V8);
                                        }
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        io.reactivex.exceptions.a.b(th2);
                                    }
                                } else {
                                    this.upstream.cancel();
                                    a();
                                    th2 = new MissingBackpressureException("Could not deliver a window due to lack of requests");
                                    atomicThrowable.addThrowable(th2);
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
        public void c() {
            this.upstream.cancel();
            this.done = true;
            b();
        }

        public void cancel() {
            if (this.stopWindows.compareAndSet(false, true)) {
                a();
                if (this.windows.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d(Throwable th2) {
            this.upstream.cancel();
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                b();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void e(a<T, B> aVar) {
            androidx.camera.view.o.a(this.boundarySubscriber, aVar, (Object) null);
            this.queue.offer(f88532b);
            b();
        }

        public void onComplete() {
            a();
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            a();
            if (this.errors.addThrowable(th2)) {
                this.done = true;
                b();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            this.queue.offer(t10);
            b();
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                this.queue.offer(f88532b);
                b();
                qVar.request(Long.MAX_VALUE);
            }
        }

        public void request(long j10) {
            io.reactivex.internal.util.b.a(this.requested, j10);
        }

        public void run() {
            if (this.windows.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    static final class a<T, B> extends io.reactivex.subscribers.b<B> {

        /* renamed from: b  reason: collision with root package name */
        final WindowBoundaryMainSubscriber<T, B> f88533b;

        /* renamed from: c  reason: collision with root package name */
        boolean f88534c;

        a(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.f88533b = windowBoundaryMainSubscriber;
        }

        public void onComplete() {
            if (!this.f88534c) {
                this.f88534c = true;
                this.f88533b.c();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88534c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88534c = true;
            this.f88533b.d(th2);
        }

        public void onNext(B b10) {
            if (!this.f88534c) {
                this.f88534c = true;
                dispose();
                this.f88533b.e(this);
            }
        }
    }

    public FlowableWindowBoundarySupplier(j<T> jVar, Callable<? extends o<B>> callable, int i10) {
        super(jVar);
        this.f88529c = callable;
        this.f88530d = i10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super j<T>> pVar) {
        this.f88548b.k6(new WindowBoundaryMainSubscriber(pVar, this.f88530d, this.f88529c));
    }
}
