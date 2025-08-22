package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.n;

public final class FlowableMergeWithMaybe<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final w<? extends T> f88348c;

    static final class MergeWithObserver<T> extends AtomicInteger implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        static final int f88349a = 1;

        /* renamed from: b  reason: collision with root package name */
        static final int f88350b = 2;
        private static final long serialVersionUID = -4592979584110982903L;
        volatile boolean cancelled;
        int consumed;
        final p<? super T> downstream;
        long emitted;
        final AtomicThrowable error = new AtomicThrowable();
        final int limit;
        volatile boolean mainDone;
        final AtomicReference<q> mainSubscription = new AtomicReference<>();
        final OtherObserver<T> otherObserver = new OtherObserver<>(this);
        volatile int otherState;
        final int prefetch;
        volatile n<T> queue;
        final AtomicLong requested = new AtomicLong();
        T singleItem;

        static final class OtherObserver<T> extends AtomicReference<b> implements t<T> {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithObserver<T> parent;

            OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.parent = mergeWithObserver;
            }

            public void onComplete() {
                this.parent.d();
            }

            public void onError(Throwable th2) {
                this.parent.e(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            public void onSuccess(T t10) {
                this.parent.f(t10);
            }
        }

        MergeWithObserver(p<? super T> pVar) {
            this.downstream = pVar;
            int Y = j.Y();
            this.prefetch = Y;
            this.limit = Y - (Y >> 2);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            int i10;
            p<? super T> pVar = this.downstream;
            long j10 = this.emitted;
            int i11 = this.consumed;
            int i12 = this.limit;
            int i13 = 1;
            int i14 = 1;
            while (true) {
                long j11 = this.requested.get();
                while (true) {
                    i10 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                    if (i10 == 0) {
                        break;
                    } else if (this.cancelled) {
                        this.singleItem = null;
                        this.queue = null;
                        return;
                    } else if (this.error.get() != null) {
                        this.singleItem = null;
                        this.queue = null;
                        pVar.onError(this.error.terminate());
                        return;
                    } else {
                        int i15 = this.otherState;
                        if (i15 == i13) {
                            T t10 = this.singleItem;
                            this.singleItem = null;
                            this.otherState = 2;
                            pVar.onNext(t10);
                            j10++;
                        } else {
                            boolean z10 = this.mainDone;
                            n<T> nVar = this.queue;
                            T poll = nVar != null ? nVar.poll() : null;
                            boolean z11 = poll == null;
                            if (z10 && z11 && i15 == 2) {
                                this.queue = null;
                                pVar.onComplete();
                                return;
                            } else if (z11) {
                                break;
                            } else {
                                pVar.onNext(poll);
                                j10++;
                                i11++;
                                if (i11 == i12) {
                                    this.mainSubscription.get().request((long) i12);
                                    i11 = 0;
                                }
                                i13 = 1;
                            }
                        }
                    }
                }
                if (i10 == 0) {
                    if (this.cancelled) {
                        this.singleItem = null;
                        this.queue = null;
                        return;
                    } else if (this.error.get() != null) {
                        this.singleItem = null;
                        this.queue = null;
                        pVar.onError(this.error.terminate());
                        return;
                    } else {
                        boolean z12 = this.mainDone;
                        n<T> nVar2 = this.queue;
                        boolean z13 = nVar2 == null || nVar2.isEmpty();
                        if (z12 && z13 && this.otherState == 2) {
                            this.queue = null;
                            pVar.onComplete();
                            return;
                        }
                    }
                }
                this.emitted = j10;
                this.consumed = i11;
                i14 = addAndGet(-i14);
                if (i14 != 0) {
                    i13 = 1;
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public n<T> c() {
            n<T> nVar = this.queue;
            if (nVar != null) {
                return nVar;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(j.Y());
            this.queue = spscArrayQueue;
            return spscArrayQueue;
        }

        public void cancel() {
            this.cancelled = true;
            SubscriptionHelper.cancel(this.mainSubscription);
            DisposableHelper.dispose(this.otherObserver);
            if (getAndIncrement() == 0) {
                this.queue = null;
                this.singleItem = null;
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.otherState = 2;
            a();
        }

        /* access modifiers changed from: package-private */
        public void e(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                SubscriptionHelper.cancel(this.mainSubscription);
                a();
                return;
            }
            a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void f(T t10) {
            if (compareAndSet(0, 1)) {
                long j10 = this.emitted;
                if (this.requested.get() != j10) {
                    this.emitted = j10 + 1;
                    this.downstream.onNext(t10);
                    this.otherState = 2;
                } else {
                    this.singleItem = t10;
                    this.otherState = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.singleItem = t10;
                this.otherState = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        public void onComplete() {
            this.mainDone = true;
            a();
        }

        public void onError(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                DisposableHelper.dispose(this.otherObserver);
                a();
                return;
            }
            a.Y(th2);
        }

        public void onNext(T t10) {
            if (compareAndSet(0, 1)) {
                long j10 = this.emitted;
                if (this.requested.get() != j10) {
                    n<T> nVar = this.queue;
                    if (nVar == null || nVar.isEmpty()) {
                        this.emitted = j10 + 1;
                        this.downstream.onNext(t10);
                        int i10 = this.consumed + 1;
                        if (i10 == this.limit) {
                            this.consumed = 0;
                            this.mainSubscription.get().request((long) i10);
                        } else {
                            this.consumed = i10;
                        }
                    } else {
                        nVar.offer(t10);
                    }
                } else {
                    c().offer(t10);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                c().offer(t10);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this.mainSubscription, qVar, (long) this.prefetch);
        }

        public void request(long j10) {
            io.reactivex.internal.util.b.a(this.requested, j10);
            a();
        }
    }

    public FlowableMergeWithMaybe(j<T> jVar, w<? extends T> wVar) {
        super(jVar);
        this.f88348c = wVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(pVar);
        pVar.onSubscribe(mergeWithObserver);
        this.f88548b.k6(mergeWithObserver);
        this.f88348c.a(mergeWithObserver.otherObserver);
    }
}
