package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableFlatMapSingle<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends o0<? extends R>> f88273c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88274d;

    /* renamed from: e  reason: collision with root package name */
    final int f88275e;

    static final class FlatMapSingleSubscriber<T, R> extends AtomicInteger implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = 8600231336733376951L;
        final AtomicInteger active = new AtomicInteger(1);
        volatile boolean cancelled;
        final boolean delayErrors;
        final p<? super R> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final o<? super T, ? extends o0<? extends R>> mapper;
        final int maxConcurrency;
        final AtomicReference<a<R>> queue = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();
        final io.reactivex.disposables.a set = new io.reactivex.disposables.a();
        q upstream;

        final class InnerObserver extends AtomicReference<b> implements l0<R>, b {
            private static final long serialVersionUID = -502562646270949838L;

            InnerObserver() {
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            public boolean isDisposed() {
                return DisposableHelper.isDisposed((b) get());
            }

            public void onError(Throwable th2) {
                FlatMapSingleSubscriber.this.e(this, th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            public void onSuccess(R r10) {
                FlatMapSingleSubscriber.this.f(this, r10);
            }
        }

        FlatMapSingleSubscriber(p<? super R> pVar, o<? super T, ? extends o0<? extends R>> oVar, boolean z10, int i10) {
            this.downstream = pVar;
            this.mapper = oVar;
            this.delayErrors = z10;
            this.maxConcurrency = i10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            a aVar = this.queue.get();
            if (aVar != null) {
                aVar.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (getAndIncrement() == 0) {
                c();
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            int i10;
            boolean z10;
            p<? super R> pVar = this.downstream;
            AtomicInteger atomicInteger = this.active;
            AtomicReference<a<R>> atomicReference = this.queue;
            int i11 = 1;
            loop0:
            do {
                long j10 = this.requested.get();
                long j11 = 0;
                while (true) {
                    i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                    z10 = false;
                    if (i10 != 0) {
                        if (!this.cancelled) {
                            if (!this.delayErrors && ((Throwable) this.errors.get()) != null) {
                                break loop0;
                            }
                            boolean z11 = atomicInteger.get() == 0;
                            a aVar = atomicReference.get();
                            Object poll = aVar != null ? aVar.poll() : null;
                            boolean z12 = poll == null;
                            if (z11 && z12) {
                                Throwable terminate = this.errors.terminate();
                                if (terminate != null) {
                                    pVar.onError(terminate);
                                    return;
                                } else {
                                    pVar.onComplete();
                                    return;
                                }
                            } else if (z12) {
                                break;
                            } else {
                                pVar.onNext(poll);
                                j11++;
                            }
                        } else {
                            a();
                            return;
                        }
                    } else {
                        break;
                    }
                }
                if (i10 == 0) {
                    if (this.cancelled) {
                        a();
                        return;
                    } else if (this.delayErrors || ((Throwable) this.errors.get()) == null) {
                        boolean z13 = atomicInteger.get() == 0;
                        a aVar2 = atomicReference.get();
                        if (aVar2 == null || aVar2.isEmpty()) {
                            z10 = true;
                        }
                        if (z13 && z10) {
                            Throwable terminate2 = this.errors.terminate();
                            if (terminate2 != null) {
                                pVar.onError(terminate2);
                                return;
                            } else {
                                pVar.onComplete();
                                return;
                            }
                        }
                    } else {
                        Throwable terminate3 = this.errors.terminate();
                        a();
                        pVar.onError(terminate3);
                        return;
                    }
                }
                if (j11 != 0) {
                    io.reactivex.internal.util.b.e(this.requested, j11);
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(j11);
                    }
                }
                i11 = addAndGet(-i11);
            } while (i11 != 0);
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.set.dispose();
        }

        /* access modifiers changed from: package-private */
        public a<R> d() {
            a<R> aVar;
            do {
                a<R> aVar2 = this.queue.get();
                if (aVar2 != null) {
                    return aVar2;
                }
                aVar = new a<>(j.Y());
            } while (!androidx.camera.view.o.a(this.queue, (Object) null, aVar));
            return aVar;
        }

        /* access modifiers changed from: package-private */
        public void e(FlatMapSingleSubscriber<T, R>.InnerObserver innerObserver, Throwable th2) {
            this.set.c(innerObserver);
            if (this.errors.addThrowable(th2)) {
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    this.set.dispose();
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1);
                }
                this.active.decrementAndGet();
                b();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void f(FlatMapSingleSubscriber<T, R>.InnerObserver innerObserver, R r10) {
            this.set.c(innerObserver);
            if (get() == 0) {
                boolean z10 = false;
                if (compareAndSet(0, 1)) {
                    if (this.active.decrementAndGet() == 0) {
                        z10 = true;
                    }
                    if (this.requested.get() != 0) {
                        this.downstream.onNext(r10);
                        a aVar = this.queue.get();
                        if (!z10 || (aVar != null && !aVar.isEmpty())) {
                            io.reactivex.internal.util.b.e(this.requested, 1);
                            if (this.maxConcurrency != Integer.MAX_VALUE) {
                                this.upstream.request(1);
                            }
                        } else {
                            Throwable terminate = this.errors.terminate();
                            if (terminate != null) {
                                this.downstream.onError(terminate);
                                return;
                            } else {
                                this.downstream.onComplete();
                                return;
                            }
                        }
                    } else {
                        a d10 = d();
                        synchronized (d10) {
                            d10.offer(r10);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    c();
                }
            }
            a d11 = d();
            synchronized (d11) {
                d11.offer(r10);
            }
            this.active.decrementAndGet();
            if (getAndIncrement() != 0) {
                return;
            }
            c();
        }

        public void onComplete() {
            this.active.decrementAndGet();
            b();
        }

        public void onError(Throwable th2) {
            this.active.decrementAndGet();
            if (this.errors.addThrowable(th2)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                b();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            try {
                o0 o0Var = (o0) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null SingleSource");
                this.active.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.cancelled && this.set.b(innerObserver)) {
                    o0Var.a(innerObserver);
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
                io.reactivex.internal.util.b.a(this.requested, j10);
                b();
            }
        }
    }

    public FlowableFlatMapSingle(j<T> jVar, o<? super T, ? extends o0<? extends R>> oVar, boolean z10, int i10) {
        super(jVar);
        this.f88273c = oVar;
        this.f88274d = z10;
        this.f88275e = i10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f88548b.k6(new FlatMapSingleSubscriber(pVar, this.f88273c, this.f88274d, this.f88275e));
    }
}
