package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.plugins.a;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public final class FlowableFlattenIterable<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends Iterable<? extends R>> f88276c;

    /* renamed from: d  reason: collision with root package name */
    final int f88277d;

    static final class FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements io.reactivex.o<T> {
        private static final long serialVersionUID = -3096000382929934955L;
        volatile boolean cancelled;
        int consumed;
        Iterator<? extends R> current;
        volatile boolean done;
        final p<? super R> downstream;
        final AtomicReference<Throwable> error = new AtomicReference<>();
        int fusionMode;
        final int limit;
        final o<? super T, ? extends Iterable<? extends R>> mapper;
        final int prefetch;
        pl.o<T> queue;
        final AtomicLong requested = new AtomicLong();
        q upstream;

        FlattenIterableSubscriber(p<? super R> pVar, o<? super T, ? extends Iterable<? extends R>> oVar, int i10) {
            this.downstream = pVar;
            this.mapper = oVar;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
        }

        /* access modifiers changed from: package-private */
        public boolean b(boolean z10, boolean z11, p<?> pVar, pl.o<?> oVar) {
            if (this.cancelled) {
                this.current = null;
                oVar.clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (this.error.get() != null) {
                    Throwable c10 = ExceptionHelper.c(this.error);
                    this.current = null;
                    oVar.clear();
                    pVar.onError(c10);
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    pVar.onComplete();
                    return true;
                }
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void clear() {
            this.current = null;
            this.queue.clear();
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            if (z10) {
                int i10 = this.consumed + 1;
                if (i10 == this.limit) {
                    this.consumed = 0;
                    this.upstream.request((long) i10);
                    return;
                }
                this.consumed = i10;
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:70:0x0103, code lost:
            if (r6 == null) goto L_0x010e;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void drain() {
            /*
                r18 = this;
                r1 = r18
                int r0 = r18.getAndIncrement()
                if (r0 == 0) goto L_0x0009
                return
            L_0x0009:
                org.reactivestreams.p<? super R> r2 = r1.downstream
                pl.o<T> r3 = r1.queue
                int r0 = r1.fusionMode
                r4 = 0
                r5 = 1
                if (r0 == r5) goto L_0x0015
                r0 = r5
                goto L_0x0016
            L_0x0015:
                r0 = r4
            L_0x0016:
                java.util.Iterator<? extends R> r6 = r1.current
                r7 = r5
            L_0x0019:
                r8 = 0
                if (r6 != 0) goto L_0x007d
                boolean r9 = r1.done
                java.lang.Object r10 = r3.poll()     // Catch:{ all -> 0x0062 }
                if (r10 != 0) goto L_0x0026
                r11 = r5
                goto L_0x0027
            L_0x0026:
                r11 = r4
            L_0x0027:
                boolean r9 = r1.b(r9, r11, r2, r3)
                if (r9 == 0) goto L_0x002e
                return
            L_0x002e:
                if (r10 == 0) goto L_0x007d
                ol.o<? super T, ? extends java.lang.Iterable<? extends R>> r6 = r1.mapper     // Catch:{ all -> 0x004a }
                java.lang.Object r6 = r6.apply(r10)     // Catch:{ all -> 0x004a }
                java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch:{ all -> 0x004a }
                java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x004a }
                boolean r9 = r6.hasNext()     // Catch:{ all -> 0x004a }
                if (r9 != 0) goto L_0x0047
                r1.d(r0)
                r6 = r8
                goto L_0x0019
            L_0x0047:
                r1.current = r6
                goto L_0x007d
            L_0x004a:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
            L_0x004e:
                org.reactivestreams.q r3 = r1.upstream
                r3.cancel()
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r3 = r1.error
                io.reactivex.internal.util.ExceptionHelper.a(r3, r0)
            L_0x0058:
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
                java.lang.Throwable r0 = io.reactivex.internal.util.ExceptionHelper.c(r0)
            L_0x005e:
                r2.onError(r0)
                return
            L_0x0062:
                r0 = move-exception
                r4 = r0
                io.reactivex.exceptions.a.b(r4)
                org.reactivestreams.q r0 = r1.upstream
                r0.cancel()
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
                io.reactivex.internal.util.ExceptionHelper.a(r0, r4)
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
                java.lang.Throwable r0 = io.reactivex.internal.util.ExceptionHelper.c(r0)
                r1.current = r8
                r3.clear()
                goto L_0x005e
            L_0x007d:
                if (r6 == 0) goto L_0x0106
                java.util.concurrent.atomic.AtomicLong r9 = r1.requested
                long r9 = r9.get()
                r11 = 0
                r13 = r11
            L_0x0088:
                int r15 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
                if (r15 == 0) goto L_0x00d8
                boolean r15 = r1.done
                boolean r15 = r1.b(r15, r4, r2, r3)
                if (r15 == 0) goto L_0x0095
                return
            L_0x0095:
                java.lang.Object r15 = r6.next()     // Catch:{ all -> 0x00d0 }
                java.lang.String r5 = "The iterator returned a null value"
                java.lang.Object r5 = io.reactivex.internal.functions.a.g(r15, r5)     // Catch:{ all -> 0x00d0 }
                r2.onNext(r5)
                boolean r5 = r1.done
                boolean r5 = r1.b(r5, r4, r2, r3)
                if (r5 == 0) goto L_0x00ab
                return
            L_0x00ab:
                r16 = 1
                long r13 = r13 + r16
                boolean r5 = r6.hasNext()     // Catch:{ all -> 0x00be }
                if (r5 != 0) goto L_0x00bc
                r1.d(r0)
                r1.current = r8
                r6 = r8
                goto L_0x00d8
            L_0x00bc:
                r5 = 1
                goto L_0x0088
            L_0x00be:
                r0 = move-exception
                r3 = r0
                io.reactivex.exceptions.a.b(r3)
                r1.current = r8
                org.reactivestreams.q r0 = r1.upstream
                r0.cancel()
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
                io.reactivex.internal.util.ExceptionHelper.a(r0, r3)
                goto L_0x0058
            L_0x00d0:
                r0 = move-exception
                io.reactivex.exceptions.a.b(r0)
                r1.current = r8
                goto L_0x004e
            L_0x00d8:
                int r5 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
                if (r5 != 0) goto L_0x00f0
                boolean r5 = r1.done
                boolean r8 = r3.isEmpty()
                if (r8 == 0) goto L_0x00e8
                if (r6 != 0) goto L_0x00e8
                r8 = 1
                goto L_0x00e9
            L_0x00e8:
                r8 = r4
            L_0x00e9:
                boolean r5 = r1.b(r5, r8, r2, r3)
                if (r5 == 0) goto L_0x00f0
                return
            L_0x00f0:
                int r5 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r5 == 0) goto L_0x0103
                r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r5 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r5 == 0) goto L_0x0103
                java.util.concurrent.atomic.AtomicLong r5 = r1.requested
                long r8 = -r13
                r5.addAndGet(r8)
            L_0x0103:
                if (r6 != 0) goto L_0x0106
                goto L_0x010e
            L_0x0106:
                int r5 = -r7
                int r7 = r1.addAndGet(r5)
                if (r7 != 0) goto L_0x010e
                return
            L_0x010e:
                r5 = 1
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlattenIterable.FlattenIterableSubscriber.drain():void");
        }

        public boolean isEmpty() {
            return this.current == null && this.queue.isEmpty();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                drain();
            }
        }

        public void onError(Throwable th2) {
            if (this.done || !ExceptionHelper.a(this.error, th2)) {
                a.Y(th2);
                return;
            }
            this.done = true;
            drain();
        }

        public void onNext(T t10) {
            if (!this.done) {
                if (this.fusionMode != 0 || this.queue.offer(t10)) {
                    drain();
                } else {
                    onError(new MissingBackpressureException("Queue is full?!"));
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                if (qVar instanceof l) {
                    l lVar = (l) qVar;
                    int requestFusion = lVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.fusionMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    } else if (requestFusion == 2) {
                        this.fusionMode = requestFusion;
                        this.queue = lVar;
                        this.downstream.onSubscribe(this);
                        qVar.request((long) this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                qVar.request((long) this.prefetch);
            }
        }

        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it2 = this.current;
            while (true) {
                if (it2 == null) {
                    T poll = this.queue.poll();
                    if (poll != null) {
                        it2 = ((Iterable) this.mapper.apply(poll)).iterator();
                        if (it2.hasNext()) {
                            this.current = it2;
                            break;
                        }
                        it2 = null;
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            R g10 = io.reactivex.internal.functions.a.g(it2.next(), "The iterator returned a null value");
            if (!it2.hasNext()) {
                this.current = null;
            }
            return g10;
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                drain();
            }
        }

        public int requestFusion(int i10) {
            return ((i10 & 1) == 0 || this.fusionMode != 1) ? 0 : 1;
        }
    }

    public FlowableFlattenIterable(j<T> jVar, o<? super T, ? extends Iterable<? extends R>> oVar, int i10) {
        super(jVar);
        this.f88276c = oVar;
        this.f88277d = i10;
    }

    public void l6(p<? super R> pVar) {
        j<T> jVar = this.f88548b;
        if (jVar instanceof Callable) {
            try {
                Object call = ((Callable) jVar).call();
                if (call == null) {
                    EmptySubscription.complete(pVar);
                    return;
                }
                try {
                    FlowableFromIterable.N8(pVar, ((Iterable) this.f88276c.apply(call)).iterator());
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    EmptySubscription.error(th2, pVar);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                EmptySubscription.error(th3, pVar);
            }
        } else {
            jVar.k6(new FlattenIterableSubscriber(pVar, this.f88276c, this.f88277d));
        }
    }
}
