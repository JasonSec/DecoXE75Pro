package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.operators.flowable.p0;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableCombineLatest<T, R> extends j<R> {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    final o<? extends T>[] f88219b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    final Iterable<? extends o<? extends T>> f88220c;

    /* renamed from: d  reason: collision with root package name */
    final ol.o<? super Object[], ? extends R> f88221d;

    /* renamed from: e  reason: collision with root package name */
    final int f88222e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f88223f;

    static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
        private static final long serialVersionUID = -5082275438355852221L;
        volatile boolean cancelled;
        final ol.o<? super Object[], ? extends R> combiner;
        int completedSources;
        final boolean delayErrors;
        volatile boolean done;
        final p<? super R> downstream;
        final AtomicReference<Throwable> error;
        final Object[] latest;
        int nonEmptySources;
        boolean outputFused;
        final io.reactivex.internal.queue.a<Object> queue;
        final AtomicLong requested;
        final CombineLatestInnerSubscriber<T>[] subscribers;

        CombineLatestCoordinator(p<? super R> pVar, ol.o<? super Object[], ? extends R> oVar, int i10, int i11, boolean z10) {
            this.downstream = pVar;
            this.combiner = oVar;
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = new CombineLatestInnerSubscriber[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                combineLatestInnerSubscriberArr[i12] = new CombineLatestInnerSubscriber<>(this, i12, i11);
            }
            this.subscribers = combineLatestInnerSubscriberArr;
            this.latest = new Object[i10];
            this.queue = new io.reactivex.internal.queue.a<>(i11);
            this.requested = new AtomicLong();
            this.error = new AtomicReference<>();
            this.delayErrors = z10;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            for (CombineLatestInnerSubscriber<T> a10 : this.subscribers) {
                a10.a();
            }
        }

        public void cancel() {
            this.cancelled = true;
            b();
        }

        /* access modifiers changed from: package-private */
        public boolean checkTerminated(boolean z10, boolean z11, p<?> pVar, io.reactivex.internal.queue.a<?> aVar) {
            if (this.cancelled) {
                b();
                aVar.clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (!this.delayErrors) {
                    Throwable c10 = ExceptionHelper.c(this.error);
                    if (c10 != null && c10 != ExceptionHelper.f90335a) {
                        b();
                        aVar.clear();
                        pVar.onError(c10);
                        return true;
                    } else if (!z11) {
                        return false;
                    } else {
                        b();
                        pVar.onComplete();
                        return true;
                    }
                } else if (!z11) {
                    return false;
                } else {
                    b();
                    Throwable c11 = ExceptionHelper.c(this.error);
                    if (c11 == null || c11 == ExceptionHelper.f90335a) {
                        pVar.onComplete();
                    } else {
                        pVar.onError(c11);
                    }
                    return true;
                }
            }
        }

        public void clear() {
            this.queue.clear();
        }

        /* access modifiers changed from: package-private */
        public void d() {
            int i10;
            p<? super R> pVar = this.downstream;
            io.reactivex.internal.queue.a<Object> aVar = this.queue;
            int i11 = 1;
            do {
                long j10 = this.requested.get();
                long j11 = 0;
                while (true) {
                    i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                    if (i10 == 0) {
                        break;
                    }
                    boolean z10 = this.done;
                    Object poll = aVar.poll();
                    boolean z11 = poll == null;
                    if (!checkTerminated(z10, z11, pVar, aVar)) {
                        if (z11) {
                            break;
                        }
                        try {
                            pVar.onNext(io.reactivex.internal.functions.a.g(this.combiner.apply((Object[]) aVar.poll()), "The combiner returned a null value"));
                            ((CombineLatestInnerSubscriber) poll).b();
                            j11++;
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            b();
                            ExceptionHelper.a(this.error, th2);
                            pVar.onError(ExceptionHelper.c(this.error));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (i10 != 0 || !checkTerminated(this.done, aVar.isEmpty(), pVar, aVar)) {
                    if (!(j11 == 0 || j10 == Long.MAX_VALUE)) {
                        this.requested.addAndGet(-j11);
                    }
                    i11 = addAndGet(-i11);
                } else {
                    return;
                }
            } while (i11 != 0);
        }

        /* access modifiers changed from: package-private */
        public void drain() {
            if (getAndIncrement() == 0) {
                if (this.outputFused) {
                    e();
                } else {
                    d();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            p<? super R> pVar = this.downstream;
            io.reactivex.internal.queue.a<Object> aVar = this.queue;
            int i10 = 1;
            while (!this.cancelled) {
                Throwable th2 = this.error.get();
                if (th2 != null) {
                    aVar.clear();
                    pVar.onError(th2);
                    return;
                }
                boolean z10 = this.done;
                boolean isEmpty = aVar.isEmpty();
                if (!isEmpty) {
                    pVar.onNext(null);
                }
                if (!z10 || !isEmpty) {
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    pVar.onComplete();
                    return;
                }
            }
            aVar.clear();
        }

        /* access modifiers changed from: package-private */
        public void f(int i10) {
            int i11;
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr[i10] == null || (i11 = this.completedSources + 1) == objArr.length) {
                    this.done = true;
                    drain();
                    return;
                }
                this.completedSources = i11;
            }
        }

        /* access modifiers changed from: package-private */
        public void g(int i10, Throwable th2) {
            if (!ExceptionHelper.a(this.error, th2)) {
                io.reactivex.plugins.a.Y(th2);
            } else if (!this.delayErrors) {
                b();
                this.done = true;
                drain();
            } else {
                f(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void h(int i10, T t10) {
            boolean z10;
            synchronized (this) {
                Object[] objArr = this.latest;
                int i11 = this.nonEmptySources;
                if (objArr[i10] == null) {
                    i11++;
                    this.nonEmptySources = i11;
                }
                objArr[i10] = t10;
                if (objArr.length == i11) {
                    this.queue.offer(this.subscribers[i10], objArr.clone());
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            if (z10) {
                this.subscribers[i10].b();
            } else {
                drain();
            }
        }

        /* access modifiers changed from: package-private */
        public void i(o<? extends T>[] oVarArr, int i10) {
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = this.subscribers;
            for (int i11 = 0; i11 < i10 && !this.done && !this.cancelled; i11++) {
                oVarArr[i11].subscribe(combineLatestInnerSubscriberArr[i11]);
            }
        }

        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Nullable
        public R poll() throws Exception {
            Object poll = this.queue.poll();
            if (poll == null) {
                return null;
            }
            R g10 = io.reactivex.internal.functions.a.g(this.combiner.apply((Object[]) this.queue.poll()), "The combiner returned a null value");
            ((CombineLatestInnerSubscriber) poll).b();
            return g10;
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                drain();
            }
        }

        public int requestFusion(int i10) {
            boolean z10 = false;
            if ((i10 & 4) != 0) {
                return 0;
            }
            int i11 = i10 & 2;
            if (i11 != 0) {
                z10 = true;
            }
            this.outputFused = z10;
            return i11;
        }
    }

    static final class CombineLatestInnerSubscriber<T> extends AtomicReference<q> implements io.reactivex.o<T> {
        private static final long serialVersionUID = -8730235182291002949L;
        final int index;
        final int limit;
        final CombineLatestCoordinator<T, ?> parent;
        final int prefetch;
        int produced;

        CombineLatestInnerSubscriber(CombineLatestCoordinator<T, ?> combineLatestCoordinator, int i10, int i11) {
            this.parent = combineLatestCoordinator;
            this.index = i10;
            this.prefetch = i11;
            this.limit = i11 - (i11 >> 2);
        }

        public void a() {
            SubscriptionHelper.cancel(this);
        }

        public void b() {
            int i10 = this.produced + 1;
            if (i10 == this.limit) {
                this.produced = 0;
                ((q) get()).request((long) i10);
                return;
            }
            this.produced = i10;
        }

        public void onComplete() {
            this.parent.f(this.index);
        }

        public void onError(Throwable th2) {
            this.parent.g(this.index, th2);
        }

        public void onNext(T t10) {
            this.parent.h(this.index, t10);
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, (long) this.prefetch);
        }
    }

    final class a implements ol.o<T, R> {
        a() {
        }

        public R apply(T t10) throws Exception {
            return FlowableCombineLatest.this.f88221d.apply(new Object[]{t10});
        }
    }

    public FlowableCombineLatest(@NonNull Iterable<? extends o<? extends T>> iterable, @NonNull ol.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f88219b = null;
        this.f88220c = iterable;
        this.f88221d = oVar;
        this.f88222e = i10;
        this.f88223f = z10;
    }

    public FlowableCombineLatest(@NonNull o<? extends T>[] oVarArr, @NonNull ol.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f88219b = oVarArr;
        this.f88220c = null;
        this.f88221d = oVar;
        this.f88222e = i10;
        this.f88223f = z10;
    }

    public void l6(p<? super R> pVar) {
        int i10;
        o<? extends T>[] oVarArr = this.f88219b;
        if (oVarArr == null) {
            oVarArr = new o[8];
            try {
                Iterator it2 = (Iterator) io.reactivex.internal.functions.a.g(this.f88220c.iterator(), "The iterator returned is null");
                i10 = 0;
                while (it2.hasNext()) {
                    try {
                        try {
                            o<? extends T> oVar = (o) io.reactivex.internal.functions.a.g(it2.next(), "The publisher returned by the iterator is null");
                            if (i10 == oVarArr.length) {
                                o<? extends T>[] oVarArr2 = new o[((i10 >> 2) + i10)];
                                System.arraycopy(oVarArr, 0, oVarArr2, 0, i10);
                                oVarArr = oVarArr2;
                            }
                            oVarArr[i10] = oVar;
                            i10++;
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            EmptySubscription.error(th2, pVar);
                            return;
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        EmptySubscription.error(th3, pVar);
                        return;
                    }
                }
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                EmptySubscription.error(th4, pVar);
                return;
            }
        } else {
            i10 = oVarArr.length;
        }
        int i11 = i10;
        if (i11 == 0) {
            EmptySubscription.complete(pVar);
        } else if (i11 == 1) {
            oVarArr[0].subscribe(new p0.b(pVar, new a()));
        } else {
            CombineLatestCoordinator combineLatestCoordinator = new CombineLatestCoordinator(pVar, this.f88221d, i11, this.f88222e, this.f88223f);
            pVar.onSubscribe(combineLatestCoordinator);
            combineLatestCoordinator.i(oVarArr, i11);
        }
    }
}
