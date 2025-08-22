package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.j;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.n;

public final class FlowableConcatMapMaybe<T, R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final j<T> f89102b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends w<? extends R>> f89103c;

    /* renamed from: d  reason: collision with root package name */
    final ErrorMode f89104d;

    /* renamed from: e  reason: collision with root package name */
    final int f89105e;

    static final class ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements io.reactivex.o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        static final int f89106a = 0;

        /* renamed from: b  reason: collision with root package name */
        static final int f89107b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f89108c = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final p<? super R> downstream;
        long emitted;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver<>(this);
        R item;
        final o<? super T, ? extends w<? extends R>> mapper;
        final int prefetch;
        final n<T> queue;
        final AtomicLong requested = new AtomicLong();
        volatile int state;
        q upstream;

        static final class ConcatMapMaybeObserver<R> extends AtomicReference<b> implements t<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeSubscriber<?, R> parent;

            ConcatMapMaybeObserver(ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber) {
                this.parent = concatMapMaybeSubscriber;
            }

            /* access modifiers changed from: package-private */
            public void a() {
                DisposableHelper.dispose(this);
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

            public void onSuccess(R r10) {
                this.parent.d(r10);
            }
        }

        ConcatMapMaybeSubscriber(p<? super R> pVar, o<? super T, ? extends w<? extends R>> oVar, int i10, ErrorMode errorMode2) {
            this.downstream = pVar;
            this.mapper = oVar;
            this.prefetch = i10;
            this.errorMode = errorMode2;
            this.queue = new SpscArrayQueue(i10);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                p<? super R> pVar = this.downstream;
                ErrorMode errorMode2 = this.errorMode;
                n<T> nVar = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                AtomicLong atomicLong = this.requested;
                int i10 = this.prefetch;
                int i11 = i10 - (i10 >> 1);
                int i12 = 1;
                while (true) {
                    if (this.cancelled) {
                        nVar.clear();
                        this.item = null;
                    } else {
                        int i13 = this.state;
                        if (atomicThrowable.get() == null || !(errorMode2 == ErrorMode.IMMEDIATE || (errorMode2 == ErrorMode.BOUNDARY && i13 == 0))) {
                            if (i13 == 0) {
                                boolean z10 = this.done;
                                T poll = nVar.poll();
                                boolean z11 = poll == null;
                                if (z10 && z11) {
                                    Throwable terminate = atomicThrowable.terminate();
                                    if (terminate == null) {
                                        pVar.onComplete();
                                        return;
                                    } else {
                                        pVar.onError(terminate);
                                        return;
                                    }
                                } else if (!z11) {
                                    int i14 = this.consumed + 1;
                                    if (i14 == i11) {
                                        this.consumed = 0;
                                        this.upstream.request((long) i11);
                                    } else {
                                        this.consumed = i14;
                                    }
                                    try {
                                        w wVar = (w) a.g(this.mapper.apply(poll), "The mapper returned a null MaybeSource");
                                        this.state = 1;
                                        wVar.a(this.inner);
                                    } catch (Throwable th2) {
                                        io.reactivex.exceptions.a.b(th2);
                                        this.upstream.cancel();
                                        nVar.clear();
                                        atomicThrowable.addThrowable(th2);
                                    }
                                }
                            } else if (i13 == 2) {
                                long j10 = this.emitted;
                                if (j10 != atomicLong.get()) {
                                    R r10 = this.item;
                                    this.item = null;
                                    pVar.onNext(r10);
                                    this.emitted = j10 + 1;
                                    this.state = 0;
                                }
                            }
                        }
                    }
                    i12 = addAndGet(-i12);
                    if (i12 == 0) {
                        return;
                    }
                }
                nVar.clear();
                this.item = null;
                pVar.onError(atomicThrowable.terminate());
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.state = 0;
            a();
        }

        /* access modifiers changed from: package-private */
        public void c(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                this.state = 0;
                a();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.inner.a();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        /* access modifiers changed from: package-private */
        public void d(R r10) {
            this.item = r10;
            this.state = 2;
            a();
        }

        public void onComplete() {
            this.done = true;
            a();
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.inner.a();
                }
                this.done = true;
                a();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            if (!this.queue.offer(t10)) {
                this.upstream.cancel();
                onError(new MissingBackpressureException("queue full?!"));
                return;
            }
            a();
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request((long) this.prefetch);
            }
        }

        public void request(long j10) {
            io.reactivex.internal.util.b.a(this.requested, j10);
            a();
        }
    }

    public FlowableConcatMapMaybe(j<T> jVar, o<? super T, ? extends w<? extends R>> oVar, ErrorMode errorMode, int i10) {
        this.f89102b = jVar;
        this.f89103c = oVar;
        this.f89104d = errorMode;
        this.f89105e = i10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f89102b.k6(new ConcatMapMaybeSubscriber(pVar, this.f89103c, this.f89105e, this.f89104d));
    }
}
