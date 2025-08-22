package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;
import io.reactivex.j;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.g;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableGroupBy<T, K, V> extends a<T, io.reactivex.flowables.b<K, V>> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends K> f88284c;

    /* renamed from: d  reason: collision with root package name */
    final o<? super T, ? extends V> f88285d;

    /* renamed from: e  reason: collision with root package name */
    final int f88286e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f88287f;

    /* renamed from: g  reason: collision with root package name */
    final o<? super g<Object>, ? extends Map<K, Object>> f88288g;

    public static final class GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<io.reactivex.flowables.b<K, V>> implements io.reactivex.o<T> {
        static final Object NULL_KEY = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        final int bufferSize;
        final AtomicBoolean cancelled = new AtomicBoolean();
        final boolean delayError;
        boolean done;
        final p<? super io.reactivex.flowables.b<K, V>> downstream;
        Throwable error;
        final Queue<b<K, V>> evictedGroups;
        volatile boolean finished;
        final AtomicInteger groupCount = new AtomicInteger(1);
        final Map<Object, b<K, V>> groups;
        final o<? super T, ? extends K> keySelector;
        boolean outputFused;
        final io.reactivex.internal.queue.a<io.reactivex.flowables.b<K, V>> queue;
        final AtomicLong requested = new AtomicLong();
        q upstream;
        final o<? super T, ? extends V> valueSelector;

        public GroupBySubscriber(p<? super io.reactivex.flowables.b<K, V>> pVar, o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, int i10, boolean z10, Map<Object, b<K, V>> map, Queue<b<K, V>> queue2) {
            this.downstream = pVar;
            this.keySelector = oVar;
            this.valueSelector = oVar2;
            this.bufferSize = i10;
            this.delayError = z10;
            this.groups = map;
            this.evictedGroups = queue2;
            this.queue = new io.reactivex.internal.queue.a<>(i10);
        }

        private void completeEvictions() {
            if (this.evictedGroups != null) {
                int i10 = 0;
                while (true) {
                    b poll = this.evictedGroups.poll();
                    if (poll == null) {
                        break;
                    }
                    poll.onComplete();
                    i10++;
                }
                if (i10 != 0) {
                    this.groupCount.addAndGet(-i10);
                }
            }
        }

        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                completeEvictions();
                if (this.groupCount.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }

        public void cancel(K k10) {
            if (k10 == null) {
                k10 = NULL_KEY;
            }
            this.groups.remove(k10);
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
                if (!this.outputFused && getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean checkTerminated(boolean z10, boolean z11, p<?> pVar, io.reactivex.internal.queue.a<?> aVar) {
            if (this.cancelled.get()) {
                aVar.clear();
                return true;
            } else if (this.delayError) {
                if (!z10 || !z11) {
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    pVar.onError(th2);
                } else {
                    pVar.onComplete();
                }
                return true;
            } else if (!z10) {
                return false;
            } else {
                Throwable th3 = this.error;
                if (th3 != null) {
                    aVar.clear();
                    pVar.onError(th3);
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    pVar.onComplete();
                    return true;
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
            Throwable th2;
            io.reactivex.internal.queue.a<io.reactivex.flowables.b<K, V>> aVar = this.queue;
            p<? super io.reactivex.flowables.b<K, V>> pVar = this.downstream;
            int i10 = 1;
            while (!this.cancelled.get()) {
                boolean z10 = this.finished;
                if (!z10 || this.delayError || (th2 = this.error) == null) {
                    pVar.onNext(null);
                    if (z10) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            pVar.onError(th3);
                            return;
                        } else {
                            pVar.onComplete();
                            return;
                        }
                    } else {
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    }
                } else {
                    aVar.clear();
                    pVar.onError(th2);
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void drainNormal() {
            int i10;
            io.reactivex.internal.queue.a<io.reactivex.flowables.b<K, V>> aVar = this.queue;
            p<? super io.reactivex.flowables.b<K, V>> pVar = this.downstream;
            int i11 = 1;
            do {
                long j10 = this.requested.get();
                long j11 = 0;
                while (true) {
                    i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                    if (i10 == 0) {
                        break;
                    }
                    boolean z10 = this.finished;
                    io.reactivex.flowables.b poll = aVar.poll();
                    boolean z11 = poll == null;
                    if (!checkTerminated(z10, z11, pVar, aVar)) {
                        if (z11) {
                            break;
                        }
                        pVar.onNext(poll);
                        j11++;
                    } else {
                        return;
                    }
                }
                if (i10 != 0 || !checkTerminated(this.finished, aVar.isEmpty(), pVar, aVar)) {
                    if (j11 != 0) {
                        if (j10 != Long.MAX_VALUE) {
                            this.requested.addAndGet(-j11);
                        }
                        this.upstream.request(j11);
                    }
                    i11 = addAndGet(-i11);
                } else {
                    return;
                }
            } while (i11 != 0);
        }

        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public void onComplete() {
            if (!this.done) {
                for (b<K, V> onComplete : this.groups.values()) {
                    onComplete.onComplete();
                }
                this.groups.clear();
                Queue<b<K, V>> queue2 = this.evictedGroups;
                if (queue2 != null) {
                    queue2.clear();
                }
                this.done = true;
                this.finished = true;
                drain();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.done = true;
            for (b<K, V> onError : this.groups.values()) {
                onError.onError(th2);
            }
            this.groups.clear();
            Queue<b<K, V>> queue2 = this.evictedGroups;
            if (queue2 != null) {
                queue2.clear();
            }
            this.error = th2;
            this.finished = true;
            drain();
        }

        public void onNext(T t10) {
            boolean z10;
            if (!this.done) {
                io.reactivex.internal.queue.a<io.reactivex.flowables.b<K, V>> aVar = this.queue;
                try {
                    Object apply = this.keySelector.apply(t10);
                    Object obj = apply != null ? apply : NULL_KEY;
                    b bVar = this.groups.get(obj);
                    if (bVar != null) {
                        z10 = false;
                    } else if (!this.cancelled.get()) {
                        bVar = b.O8(apply, this.bufferSize, this, this.delayError);
                        this.groups.put(obj, bVar);
                        this.groupCount.getAndIncrement();
                        z10 = true;
                    } else {
                        return;
                    }
                    bVar.onNext(io.reactivex.internal.functions.a.g(this.valueSelector.apply(t10), "The valueSelector returned null"));
                    completeEvictions();
                    if (z10) {
                        aVar.offer(bVar);
                        drain();
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.upstream.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request((long) this.bufferSize);
            }
        }

        @Nullable
        public io.reactivex.flowables.b<K, V> poll() {
            return this.queue.poll();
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

    static final class State<T, K> extends BasicIntQueueSubscription<T> implements org.reactivestreams.o<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final AtomicReference<p<? super T>> actual = new AtomicReference<>();
        final AtomicBoolean cancelled = new AtomicBoolean();
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        final AtomicBoolean once = new AtomicBoolean();
        boolean outputFused;
        final GroupBySubscriber<?, K, T> parent;
        int produced;
        final io.reactivex.internal.queue.a<T> queue;
        final AtomicLong requested = new AtomicLong();

        State(int i10, GroupBySubscriber<?, K, T> groupBySubscriber, K k10, boolean z10) {
            this.queue = new io.reactivex.internal.queue.a<>(i10);
            this.parent = groupBySubscriber;
            this.key = k10;
            this.delayError = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean b(boolean z10, boolean z11, p<? super T> pVar, boolean z12, long j10) {
            if (this.cancelled.get()) {
                while (this.queue.poll() != null) {
                    j10++;
                }
                if (j10 != 0) {
                    this.parent.upstream.request(j10);
                }
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (!z12) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.queue.clear();
                        pVar.onError(th2);
                        return true;
                    } else if (!z11) {
                        return false;
                    } else {
                        pVar.onComplete();
                        return true;
                    }
                } else if (!z11) {
                    return false;
                } else {
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        pVar.onError(th3);
                    } else {
                        pVar.onComplete();
                    }
                    return true;
                }
            }
        }

        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                this.parent.cancel(this.key);
                drain();
            }
        }

        public void clear() {
            io.reactivex.internal.queue.a<T> aVar = this.queue;
            while (aVar.poll() != null) {
                this.produced++;
            }
            d();
        }

        /* access modifiers changed from: package-private */
        public void d() {
            int i10 = this.produced;
            if (i10 != 0) {
                this.produced = 0;
                this.parent.upstream.request((long) i10);
            }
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
            Throwable th2;
            io.reactivex.internal.queue.a<T> aVar = this.queue;
            p pVar = this.actual.get();
            int i10 = 1;
            while (true) {
                if (pVar != null) {
                    if (!this.cancelled.get()) {
                        boolean z10 = this.done;
                        if (!z10 || this.delayError || (th2 = this.error) == null) {
                            pVar.onNext(null);
                            if (z10) {
                                Throwable th3 = this.error;
                                if (th3 != null) {
                                    pVar.onError(th3);
                                    return;
                                } else {
                                    pVar.onComplete();
                                    return;
                                }
                            }
                        } else {
                            aVar.clear();
                            pVar.onError(th2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                i10 = addAndGet(-i10);
                if (i10 != 0) {
                    if (pVar == null) {
                        pVar = this.actual.get();
                    }
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void drainNormal() {
            int i10;
            io.reactivex.internal.queue.a<T> aVar = this.queue;
            boolean z10 = this.delayError;
            p pVar = this.actual.get();
            int i11 = 1;
            while (true) {
                if (pVar != null) {
                    long j10 = this.requested.get();
                    long j11 = 0;
                    while (true) {
                        i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        }
                        boolean z11 = this.done;
                        T poll = aVar.poll();
                        boolean z12 = poll == null;
                        T t10 = poll;
                        long j12 = j11;
                        if (!b(z11, z12, pVar, z10, j11)) {
                            if (z12) {
                                j11 = j12;
                                break;
                            } else {
                                pVar.onNext(t10);
                                j11 = j12 + 1;
                            }
                        } else {
                            return;
                        }
                    }
                    if (i10 == 0) {
                        long j13 = j11;
                        if (!b(this.done, aVar.isEmpty(), pVar, z10, j11)) {
                            j11 = j13;
                        } else {
                            return;
                        }
                    }
                    if (j11 != 0) {
                        if (j10 != Long.MAX_VALUE) {
                            this.requested.addAndGet(-j11);
                        }
                        this.parent.upstream.request(j11);
                    }
                }
                i11 = addAndGet(-i11);
                if (i11 != 0) {
                    if (pVar == null) {
                        pVar = this.actual.get();
                    }
                } else {
                    return;
                }
            }
        }

        public boolean isEmpty() {
            if (!this.queue.isEmpty()) {
                return false;
            }
            d();
            return true;
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        public void onNext(T t10) {
            this.queue.offer(t10);
            drain();
        }

        @Nullable
        public T poll() {
            T poll = this.queue.poll();
            if (poll != null) {
                this.produced++;
                return poll;
            }
            d();
            return null;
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

        public void subscribe(p<? super T> pVar) {
            if (this.once.compareAndSet(false, true)) {
                pVar.onSubscribe(this);
                this.actual.lazySet(pVar);
                drain();
                return;
            }
            EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), pVar);
        }
    }

    static final class a<K, V> implements g<b<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        final Queue<b<K, V>> f88289a;

        a(Queue<b<K, V>> queue) {
            this.f88289a = queue;
        }

        /* renamed from: a */
        public void accept(b<K, V> bVar) {
            this.f88289a.offer(bVar);
        }
    }

    static final class b<K, T> extends io.reactivex.flowables.b<K, T> {

        /* renamed from: c  reason: collision with root package name */
        final State<T, K> f88290c;

        protected b(K k10, State<T, K> state) {
            super(k10);
            this.f88290c = state;
        }

        public static <T, K> b<K, T> O8(K k10, int i10, GroupBySubscriber<?, K, T> groupBySubscriber, boolean z10) {
            return new b<>(k10, new State(i10, groupBySubscriber, k10, z10));
        }

        /* access modifiers changed from: protected */
        public void l6(p<? super T> pVar) {
            this.f88290c.subscribe(pVar);
        }

        public void onComplete() {
            this.f88290c.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88290c.onError(th2);
        }

        public void onNext(T t10) {
            this.f88290c.onNext(t10);
        }
    }

    public FlowableGroupBy(j<T> jVar, o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, int i10, boolean z10, o<? super g<Object>, ? extends Map<K, Object>> oVar3) {
        super(jVar);
        this.f88284c = oVar;
        this.f88285d = oVar2;
        this.f88286e = i10;
        this.f88287f = z10;
        this.f88288g = oVar3;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super io.reactivex.flowables.b<K, V>> pVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map map;
        try {
            if (this.f88288g == null) {
                map = new ConcurrentHashMap();
                concurrentLinkedQueue = null;
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                map = (Map) this.f88288g.apply(new a(concurrentLinkedQueue));
            }
            this.f88548b.k6(new GroupBySubscriber(pVar, this.f88284c, this.f88285d, this.f88286e, this.f88287f, map, concurrentLinkedQueue));
        } catch (Exception e10) {
            io.reactivex.exceptions.a.b(e10);
            pVar.onSubscribe(EmptyComponent.INSTANCE);
            pVar.onError(e10);
        }
    }
}
