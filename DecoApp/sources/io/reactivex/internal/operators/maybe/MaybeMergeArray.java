package io.reactivex.internal.operators.maybe;

import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.j;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.p;
import pl.o;

public final class MaybeMergeArray<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final w<? extends T>[] f88952b;

    static final class ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements a<T> {
        private static final long serialVersionUID = -4025173261791142821L;
        int consumerIndex;
        final AtomicInteger producerIndex = new AtomicInteger();

        ClqSimpleQueue() {
        }

        public void c() {
            poll();
        }

        public int k() {
            return this.consumerIndex;
        }

        public int m() {
            return this.producerIndex.get();
        }

        public boolean offer(T t10) {
            this.producerIndex.getAndIncrement();
            return super.offer(t10);
        }

        public boolean offer(T t10, T t11) {
            throw new UnsupportedOperationException();
        }

        @Nullable
        public T poll() {
            T poll = super.poll();
            if (poll != null) {
                this.consumerIndex++;
            }
            return poll;
        }
    }

    static final class MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements t<T> {
        private static final long serialVersionUID = -660395290758764731L;
        volatile boolean cancelled;
        long consumed;
        final p<? super T> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        boolean outputFused;
        final a<Object> queue;
        final AtomicLong requested = new AtomicLong();
        final io.reactivex.disposables.a set = new io.reactivex.disposables.a();
        final int sourceCount;

        MergeMaybeObserver(p<? super T> pVar, int i10, a<Object> aVar) {
            this.downstream = pVar;
            this.sourceCount = i10;
            this.queue = aVar;
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.set.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void clear() {
            this.queue.clear();
        }

        /* access modifiers changed from: package-private */
        public void drain() {
            if (getAndIncrement() == 0) {
                if (this.outputFused) {
                    drainFused();
                } else {
                    drainNormal();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void drainFused() {
            p<? super T> pVar = this.downstream;
            a<Object> aVar = this.queue;
            int i10 = 1;
            while (!this.cancelled) {
                Throwable th2 = (Throwable) this.error.get();
                if (th2 != null) {
                    aVar.clear();
                    pVar.onError(th2);
                    return;
                }
                boolean z10 = aVar.m() == this.sourceCount;
                if (!aVar.isEmpty()) {
                    pVar.onNext(null);
                }
                if (z10) {
                    pVar.onComplete();
                    return;
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
            aVar.clear();
        }

        /* access modifiers changed from: package-private */
        public void drainNormal() {
            int i10;
            p<? super T> pVar = this.downstream;
            a<Object> aVar = this.queue;
            long j10 = this.consumed;
            int i11 = 1;
            loop0:
            do {
                long j11 = this.requested.get();
                while (true) {
                    i10 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                    if (i10 != 0) {
                        if (!this.cancelled) {
                            if (((Throwable) this.error.get()) != null) {
                                break loop0;
                            } else if (aVar.k() == this.sourceCount) {
                                pVar.onComplete();
                                return;
                            } else {
                                Object poll = aVar.poll();
                                if (poll == null) {
                                    break;
                                } else if (poll != NotificationLite.COMPLETE) {
                                    pVar.onNext(poll);
                                    j10++;
                                }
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
                    if (((Throwable) this.error.get()) != null) {
                        aVar.clear();
                        pVar.onError(this.error.terminate());
                        return;
                    }
                    while (aVar.peek() == NotificationLite.COMPLETE) {
                        aVar.c();
                    }
                    if (aVar.k() == this.sourceCount) {
                        pVar.onComplete();
                        return;
                    }
                }
                this.consumed = j10;
                i11 = addAndGet(-i11);
            } while (i11 != 0);
        }

        /* access modifiers changed from: package-private */
        public boolean isCancelled() {
            return this.cancelled;
        }

        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public void onComplete() {
            this.queue.offer(NotificationLite.COMPLETE);
            drain();
        }

        public void onError(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                this.set.dispose();
                this.queue.offer(NotificationLite.COMPLETE);
                drain();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onSubscribe(b bVar) {
            this.set.b(bVar);
        }

        public void onSuccess(T t10) {
            this.queue.offer(t10);
            drain();
        }

        @Nullable
        public T poll() throws Exception {
            T poll;
            do {
                poll = this.queue.poll();
            } while (poll == NotificationLite.COMPLETE);
            return poll;
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                io.reactivex.internal.util.b.a(this.requested, j10);
                drain();
            }
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }
    }

    static final class MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements a<T> {
        private static final long serialVersionUID = -7969063454040569579L;
        int consumerIndex;
        final AtomicInteger producerIndex = new AtomicInteger();

        MpscFillOnceSimpleQueue(int i10) {
            super(i10);
        }

        public void c() {
            int i10 = this.consumerIndex;
            lazySet(i10, (Object) null);
            this.consumerIndex = i10 + 1;
        }

        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000a, LOOP_START, MTH_ENTER_BLOCK] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void clear() {
            /*
                r1 = this;
            L_0x0000:
                java.lang.Object r0 = r1.poll()
                if (r0 == 0) goto L_0x000d
                boolean r0 = r1.isEmpty()
                if (r0 != 0) goto L_0x000d
                goto L_0x0000
            L_0x000d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.maybe.MaybeMergeArray.MpscFillOnceSimpleQueue.clear():void");
        }

        public boolean isEmpty() {
            return this.consumerIndex == m();
        }

        public int k() {
            return this.consumerIndex;
        }

        public int m() {
            return this.producerIndex.get();
        }

        public boolean offer(T t10) {
            io.reactivex.internal.functions.a.g(t10, "value is null");
            int andIncrement = this.producerIndex.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, t10);
            return true;
        }

        public boolean offer(T t10, T t11) {
            throw new UnsupportedOperationException();
        }

        public T peek() {
            int i10 = this.consumerIndex;
            if (i10 == length()) {
                return null;
            }
            return get(i10);
        }

        @Nullable
        public T poll() {
            int i10 = this.consumerIndex;
            if (i10 == length()) {
                return null;
            }
            AtomicInteger atomicInteger = this.producerIndex;
            do {
                T t10 = get(i10);
                if (t10 != null) {
                    this.consumerIndex = i10 + 1;
                    lazySet(i10, (Object) null);
                    return t10;
                }
            } while (atomicInteger.get() != i10);
            return null;
        }
    }

    interface a<T> extends o<T> {
        void c();

        int k();

        int m();

        T peek();

        @Nullable
        T poll();
    }

    public MaybeMergeArray(w<? extends T>[] wVarArr) {
        this.f88952b = wVarArr;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        w<? extends T>[] wVarArr = this.f88952b;
        int length = wVarArr.length;
        MergeMaybeObserver mergeMaybeObserver = new MergeMaybeObserver(pVar, length, length <= j.Y() ? new MpscFillOnceSimpleQueue(length) : new ClqSimpleQueue());
        pVar.onSubscribe(mergeMaybeObserver);
        AtomicThrowable atomicThrowable = mergeMaybeObserver.error;
        int length2 = wVarArr.length;
        int i10 = 0;
        while (i10 < length2) {
            w<? extends T> wVar = wVarArr[i10];
            if (!mergeMaybeObserver.isCancelled() && atomicThrowable.get() == null) {
                wVar.a(mergeMaybeObserver);
                i10++;
            } else {
                return;
            }
        }
    }
}
