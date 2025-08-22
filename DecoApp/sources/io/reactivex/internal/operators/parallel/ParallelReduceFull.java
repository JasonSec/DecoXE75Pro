package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.parallel.a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.c;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class ParallelReduceFull<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final a<? extends T> f89901b;

    /* renamed from: c  reason: collision with root package name */
    final c<T, T, T> f89902c;

    static final class ParallelReduceFullInnerSubscriber<T> extends AtomicReference<q> implements o<T> {
        private static final long serialVersionUID = -7954444275102466525L;
        boolean done;
        final ParallelReduceFullMainSubscriber<T> parent;
        final c<T, T, T> reducer;
        T value;

        ParallelReduceFullInnerSubscriber(ParallelReduceFullMainSubscriber<T> parallelReduceFullMainSubscriber, c<T, T, T> cVar) {
            this.parent = parallelReduceFullMainSubscriber;
            this.reducer = cVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            SubscriptionHelper.cancel(this);
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.parent.d(this.value);
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.done = true;
            this.parent.a(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                T t11 = this.value;
                if (t11 != null) {
                    try {
                        t10 = io.reactivex.internal.functions.a.g(this.reducer.apply(t11, t10), "The reducer returned a null value");
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        ((q) get()).cancel();
                        onError(th2);
                        return;
                    }
                }
                this.value = t10;
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
        }
    }

    static final class ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
        private static final long serialVersionUID = -5370107872170712765L;
        final AtomicReference<SlotPair<T>> current = new AtomicReference<>();
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final c<T, T, T> reducer;
        final AtomicInteger remaining = new AtomicInteger();
        final ParallelReduceFullInnerSubscriber<T>[] subscribers;

        ParallelReduceFullMainSubscriber(p<? super T> pVar, int i10, c<T, T, T> cVar) {
            super(pVar);
            ParallelReduceFullInnerSubscriber<T>[] parallelReduceFullInnerSubscriberArr = new ParallelReduceFullInnerSubscriber[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                parallelReduceFullInnerSubscriberArr[i11] = new ParallelReduceFullInnerSubscriber<>(this, cVar);
            }
            this.subscribers = parallelReduceFullInnerSubscriberArr;
            this.reducer = cVar;
            this.remaining.lazySet(i10);
        }

        /* access modifiers changed from: package-private */
        public void a(Throwable th2) {
            if (androidx.camera.view.o.a(this.error, (Object) null, th2)) {
                cancel();
                this.downstream.onError(th2);
            } else if (th2 != this.error.get()) {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public SlotPair<T> b(T t10) {
            SlotPair<T> slotPair;
            int b10;
            while (true) {
                slotPair = this.current.get();
                if (slotPair == null) {
                    slotPair = new SlotPair<>();
                    if (!androidx.camera.view.o.a(this.current, (Object) null, slotPair)) {
                        continue;
                    }
                }
                b10 = slotPair.b();
                if (b10 >= 0) {
                    break;
                }
                androidx.camera.view.o.a(this.current, slotPair, (Object) null);
            }
            if (b10 == 0) {
                slotPair.first = t10;
            } else {
                slotPair.second = t10;
            }
            if (!slotPair.a()) {
                return null;
            }
            androidx.camera.view.o.a(this.current, slotPair, (Object) null);
            return slotPair;
        }

        public void cancel() {
            for (ParallelReduceFullInnerSubscriber<T> a10 : this.subscribers) {
                a10.a();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(T t10) {
            if (t10 != null) {
                while (true) {
                    SlotPair b10 = b(t10);
                    if (b10 == null) {
                        break;
                    }
                    try {
                        t10 = io.reactivex.internal.functions.a.g(this.reducer.apply(b10.first, b10.second), "The reducer returned a null value");
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        a(th2);
                        return;
                    }
                }
            }
            if (this.remaining.decrementAndGet() == 0) {
                SlotPair slotPair = this.current.get();
                this.current.lazySet((Object) null);
                if (slotPair != null) {
                    complete(slotPair.first);
                } else {
                    this.downstream.onComplete();
                }
            }
        }
    }

    static final class SlotPair<T> extends AtomicInteger {
        private static final long serialVersionUID = 473971317683868662L;
        T first;
        final AtomicInteger releaseIndex = new AtomicInteger();
        T second;

        SlotPair() {
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            return this.releaseIndex.incrementAndGet() == 2;
        }

        /* access modifiers changed from: package-private */
        public int b() {
            int i10;
            do {
                i10 = get();
                if (i10 >= 2) {
                    return -1;
                }
            } while (!compareAndSet(i10, i10 + 1));
            return i10;
        }
    }

    public ParallelReduceFull(a<? extends T> aVar, c<T, T, T> cVar) {
        this.f89901b = aVar;
        this.f89902c = cVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        ParallelReduceFullMainSubscriber parallelReduceFullMainSubscriber = new ParallelReduceFullMainSubscriber(pVar, this.f89901b.F(), this.f89902c);
        pVar.onSubscribe(parallelReduceFullMainSubscriber);
        this.f89901b.Q(parallelReduceFullMainSubscriber.subscribers);
    }
}
