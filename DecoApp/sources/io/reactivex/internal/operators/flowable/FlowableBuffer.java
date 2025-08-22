package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.internal.util.n;
import io.reactivex.j;
import io.reactivex.o;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import ol.e;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableBuffer<T, C extends Collection<? super T>> extends a<T, C> {

    /* renamed from: c  reason: collision with root package name */
    final int f88190c;

    /* renamed from: d  reason: collision with root package name */
    final int f88191d;

    /* renamed from: e  reason: collision with root package name */
    final Callable<C> f88192e;

    static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements o<T>, q, e {
        private static final long serialVersionUID = -7370244972039324525L;
        final Callable<C> bufferSupplier;
        final ArrayDeque<C> buffers = new ArrayDeque<>();
        volatile boolean cancelled;
        boolean done;
        final p<? super C> downstream;
        int index;
        final AtomicBoolean once = new AtomicBoolean();
        long produced;
        final int size;
        final int skip;
        q upstream;

        PublisherBufferOverlappingSubscriber(p<? super C> pVar, int i10, int i11, Callable<C> callable) {
            this.downstream = pVar;
            this.size = i10;
            this.skip = i11;
            this.bufferSupplier = callable;
        }

        public boolean a() {
            return this.cancelled;
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                long j10 = this.produced;
                if (j10 != 0) {
                    b.e(this, j10);
                }
                n.g(this.downstream, this.buffers, this, this);
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.done = true;
            this.buffers.clear();
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                ArrayDeque<C> arrayDeque = this.buffers;
                int i10 = this.index;
                int i11 = i10 + 1;
                if (i10 == 0) {
                    try {
                        arrayDeque.offer((Collection) io.reactivex.internal.functions.a.g(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer"));
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        cancel();
                        onError(th2);
                        return;
                    }
                }
                Collection collection = (Collection) arrayDeque.peek();
                if (collection != null && collection.size() + 1 == this.size) {
                    arrayDeque.poll();
                    collection.add(t10);
                    this.produced++;
                    this.downstream.onNext(collection);
                }
                Iterator<C> it2 = arrayDeque.iterator();
                while (it2.hasNext()) {
                    ((Collection) it2.next()).add(t10);
                }
                if (i11 == this.skip) {
                    i11 = 0;
                }
                this.index = i11;
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            long j11;
            if (SubscriptionHelper.validate(j10)) {
                if (!n.i(j10, this.downstream, this.buffers, this, this)) {
                    if (this.once.get() || !this.once.compareAndSet(false, true)) {
                        j11 = b.d((long) this.skip, j10);
                    } else {
                        j11 = b.c((long) this.size, b.d((long) this.skip, j10 - 1));
                    }
                    this.upstream.request(j11);
                }
            }
        }
    }

    static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements o<T>, q {
        private static final long serialVersionUID = -5616169793639412593L;
        C buffer;
        final Callable<C> bufferSupplier;
        boolean done;
        final p<? super C> downstream;
        int index;
        final int size;
        final int skip;
        q upstream;

        PublisherBufferSkipSubscriber(p<? super C> pVar, int i10, int i11, Callable<C> callable) {
            this.downstream = pVar;
            this.size = i10;
            this.skip = i11;
            this.bufferSupplier = callable;
        }

        public void cancel() {
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                C c10 = this.buffer;
                this.buffer = null;
                if (c10 != null) {
                    this.downstream.onNext(c10);
                }
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.done = true;
            this.buffer = null;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                C c10 = this.buffer;
                int i10 = this.index;
                int i11 = i10 + 1;
                if (i10 == 0) {
                    try {
                        c10 = (Collection) io.reactivex.internal.functions.a.g(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
                        this.buffer = c10;
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        cancel();
                        onError(th2);
                        return;
                    }
                }
                if (c10 != null) {
                    c10.add(t10);
                    if (c10.size() == this.size) {
                        this.buffer = null;
                        this.downstream.onNext(c10);
                    }
                }
                if (i11 == this.skip) {
                    i11 = 0;
                }
                this.index = i11;
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            if (!SubscriptionHelper.validate(j10)) {
                return;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                this.upstream.request(b.d((long) this.skip, j10));
                return;
            }
            this.upstream.request(b.c(b.d(j10, (long) this.size), b.d((long) (this.skip - this.size), j10 - 1)));
        }
    }

    static final class a<T, C extends Collection<? super T>> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super C> f88193a;

        /* renamed from: b  reason: collision with root package name */
        final Callable<C> f88194b;

        /* renamed from: c  reason: collision with root package name */
        final int f88195c;

        /* renamed from: d  reason: collision with root package name */
        C f88196d;

        /* renamed from: e  reason: collision with root package name */
        q f88197e;

        /* renamed from: f  reason: collision with root package name */
        boolean f88198f;

        /* renamed from: g  reason: collision with root package name */
        int f88199g;

        a(p<? super C> pVar, int i10, Callable<C> callable) {
            this.f88193a = pVar;
            this.f88195c = i10;
            this.f88194b = callable;
        }

        public void cancel() {
            this.f88197e.cancel();
        }

        public void onComplete() {
            if (!this.f88198f) {
                this.f88198f = true;
                C c10 = this.f88196d;
                if (c10 != null && !c10.isEmpty()) {
                    this.f88193a.onNext(c10);
                }
                this.f88193a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88198f) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88198f = true;
            this.f88193a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88198f) {
                C c10 = this.f88196d;
                if (c10 == null) {
                    try {
                        c10 = (Collection) io.reactivex.internal.functions.a.g(this.f88194b.call(), "The bufferSupplier returned a null buffer");
                        this.f88196d = c10;
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        cancel();
                        onError(th2);
                        return;
                    }
                }
                c10.add(t10);
                int i10 = this.f88199g + 1;
                if (i10 == this.f88195c) {
                    this.f88199g = 0;
                    this.f88196d = null;
                    this.f88193a.onNext(c10);
                    return;
                }
                this.f88199g = i10;
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88197e, qVar)) {
                this.f88197e = qVar;
                this.f88193a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                this.f88197e.request(b.d(j10, (long) this.f88195c));
            }
        }
    }

    public FlowableBuffer(j<T> jVar, int i10, int i11, Callable<C> callable) {
        super(jVar);
        this.f88190c = i10;
        this.f88191d = i11;
        this.f88192e = callable;
    }

    public void l6(p<? super C> pVar) {
        o oVar;
        j<T> jVar;
        int i10 = this.f88190c;
        int i11 = this.f88191d;
        if (i10 == i11) {
            this.f88548b.k6(new a(pVar, i10, this.f88192e));
            return;
        }
        if (i11 > i10) {
            jVar = this.f88548b;
            oVar = new PublisherBufferSkipSubscriber(pVar, this.f88190c, this.f88191d, this.f88192e);
        } else {
            jVar = this.f88548b;
            oVar = new PublisherBufferOverlappingSubscriber(pVar, this.f88190c, this.f88191d, this.f88192e);
        }
        jVar.k6(oVar);
    }
}
