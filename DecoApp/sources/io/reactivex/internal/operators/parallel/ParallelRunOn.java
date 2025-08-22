package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.schedulers.i;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class ParallelRunOn<T> extends io.reactivex.parallel.a<T> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.parallel.a<? extends T> f89903a;

    /* renamed from: b  reason: collision with root package name */
    final h0 f89904b;

    /* renamed from: c  reason: collision with root package name */
    final int f89905c;

    static abstract class BaseRunOnSubscriber<T> extends AtomicInteger implements o<T>, q, Runnable {
        private static final long serialVersionUID = 9222303586456402150L;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        Throwable error;
        final int limit;
        final int prefetch;
        final SpscArrayQueue<T> queue;
        final AtomicLong requested = new AtomicLong();
        q upstream;
        final h0.c worker;

        BaseRunOnSubscriber(int i10, SpscArrayQueue<T> spscArrayQueue, h0.c cVar) {
            this.prefetch = i10;
            this.queue = spscArrayQueue;
            this.limit = i10 - (i10 >> 2);
            this.worker = cVar;
        }

        /* access modifiers changed from: package-private */
        public final void a() {
            if (getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }

        public final void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                this.worker.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public final void onComplete() {
            if (!this.done) {
                this.done = true;
                a();
            }
        }

        public final void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            a();
        }

        public final void onNext(T t10) {
            if (!this.done) {
                if (!this.queue.offer(t10)) {
                    this.upstream.cancel();
                    onError(new MissingBackpressureException("Queue is full?!"));
                    return;
                }
                a();
            }
        }

        public final void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                a();
            }
        }
    }

    static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        final pl.a<? super T> downstream;

        RunOnConditionalSubscriber(pl.a<? super T> aVar, int i10, SpscArrayQueue<T> spscArrayQueue, h0.c cVar) {
            super(i10, spscArrayQueue, cVar);
            this.downstream = aVar;
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request((long) this.prefetch);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0046, code lost:
            r3.onComplete();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r18 = this;
                r0 = r18
                int r1 = r0.consumed
                io.reactivex.internal.queue.SpscArrayQueue<T> r2 = r0.queue
                pl.a<? super T> r3 = r0.downstream
                int r4 = r0.limit
                r5 = 1
                r6 = r5
            L_0x000c:
                java.util.concurrent.atomic.AtomicLong r7 = r0.requested
                long r7 = r7.get()
                r9 = 0
                r11 = r9
            L_0x0015:
                int r13 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
                if (r13 == 0) goto L_0x0063
                boolean r14 = r0.cancelled
                if (r14 == 0) goto L_0x0021
                r2.clear()
                return
            L_0x0021:
                boolean r14 = r0.done
                if (r14 == 0) goto L_0x0035
                java.lang.Throwable r15 = r0.error
                if (r15 == 0) goto L_0x0035
                r2.clear()
                r3.onError(r15)
            L_0x002f:
                io.reactivex.h0$c r1 = r0.worker
                r1.dispose()
                return
            L_0x0035:
                java.lang.Object r15 = r2.poll()
                r16 = 0
                if (r15 != 0) goto L_0x0040
                r17 = r5
                goto L_0x0042
            L_0x0040:
                r17 = r16
            L_0x0042:
                if (r14 == 0) goto L_0x004a
                if (r17 == 0) goto L_0x004a
            L_0x0046:
                r3.onComplete()
                goto L_0x002f
            L_0x004a:
                if (r17 == 0) goto L_0x004d
                goto L_0x0063
            L_0x004d:
                boolean r13 = r3.p(r15)
                if (r13 == 0) goto L_0x0056
                r13 = 1
                long r11 = r11 + r13
            L_0x0056:
                int r1 = r1 + 1
                if (r1 != r4) goto L_0x0015
                org.reactivestreams.q r13 = r0.upstream
                long r14 = (long) r1
                r13.request(r14)
                r1 = r16
                goto L_0x0015
            L_0x0063:
                if (r13 != 0) goto L_0x0083
                boolean r13 = r0.cancelled
                if (r13 == 0) goto L_0x006d
                r2.clear()
                return
            L_0x006d:
                boolean r13 = r0.done
                if (r13 == 0) goto L_0x0083
                java.lang.Throwable r13 = r0.error
                if (r13 == 0) goto L_0x007c
                r2.clear()
                r3.onError(r13)
                goto L_0x002f
            L_0x007c:
                boolean r13 = r2.isEmpty()
                if (r13 == 0) goto L_0x0083
                goto L_0x0046
            L_0x0083:
                int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r9 == 0) goto L_0x0096
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 == 0) goto L_0x0096
                java.util.concurrent.atomic.AtomicLong r7 = r0.requested
                long r8 = -r11
                r7.addAndGet(r8)
            L_0x0096:
                int r7 = r18.get()
                if (r7 != r6) goto L_0x00a6
                r0.consumed = r1
                int r6 = -r6
                int r6 = r0.addAndGet(r6)
                if (r6 != 0) goto L_0x000c
                return
            L_0x00a6:
                r6 = r7
                goto L_0x000c
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelRunOn.RunOnConditionalSubscriber.run():void");
        }
    }

    static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        final p<? super T> downstream;

        RunOnSubscriber(p<? super T> pVar, int i10, SpscArrayQueue<T> spscArrayQueue, h0.c cVar) {
            super(i10, spscArrayQueue, cVar);
            this.downstream = pVar;
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request((long) this.prefetch);
            }
        }

        public void run() {
            int i10;
            Throwable th2;
            int i11 = this.consumed;
            SpscArrayQueue<T> spscArrayQueue = this.queue;
            p<? super T> pVar = this.downstream;
            int i12 = this.limit;
            int i13 = 1;
            loop0:
            while (true) {
                long j10 = this.requested.get();
                long j11 = 0;
                while (true) {
                    i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                    if (i10 != 0) {
                        if (!this.cancelled) {
                            boolean z10 = this.done;
                            if (z10 && (th2 = this.error) != null) {
                                spscArrayQueue.clear();
                                pVar.onError(th2);
                                break loop0;
                            }
                            T poll = spscArrayQueue.poll();
                            boolean z11 = poll == null;
                            if (z10 && z11) {
                                break loop0;
                            } else if (z11) {
                                break;
                            } else {
                                pVar.onNext(poll);
                                j11++;
                                i11++;
                                if (i11 == i12) {
                                    this.upstream.request((long) i11);
                                    i11 = 0;
                                }
                            }
                        } else {
                            spscArrayQueue.clear();
                            return;
                        }
                    } else {
                        break;
                    }
                }
                if (i10 == 0) {
                    if (!this.cancelled) {
                        if (this.done) {
                            Throwable th3 = this.error;
                            if (th3 == null) {
                                if (spscArrayQueue.isEmpty()) {
                                    break;
                                }
                            } else {
                                spscArrayQueue.clear();
                                pVar.onError(th3);
                                break;
                            }
                        }
                    } else {
                        spscArrayQueue.clear();
                        return;
                    }
                }
                if (!(j11 == 0 || j10 == Long.MAX_VALUE)) {
                    this.requested.addAndGet(-j11);
                }
                int i14 = get();
                if (i14 == i13) {
                    this.consumed = i11;
                    i13 = addAndGet(-i13);
                    if (i13 == 0) {
                        return;
                    }
                } else {
                    i13 = i14;
                }
            }
            pVar.onComplete();
            this.worker.dispose();
        }
    }

    final class a implements i.a {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T>[] f89906a;

        /* renamed from: b  reason: collision with root package name */
        final p<T>[] f89907b;

        a(p<? super T>[] pVarArr, p<T>[] pVarArr2) {
            this.f89906a = pVarArr;
            this.f89907b = pVarArr2;
        }

        public void a(int i10, h0.c cVar) {
            ParallelRunOn.this.V(i10, this.f89906a, this.f89907b, cVar);
        }
    }

    public ParallelRunOn(io.reactivex.parallel.a<? extends T> aVar, h0 h0Var, int i10) {
        this.f89903a = aVar;
        this.f89904b = h0Var;
        this.f89905c = i10;
    }

    public int F() {
        return this.f89903a.F();
    }

    public void Q(p<? super T>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            h0 h0Var = this.f89904b;
            if (h0Var instanceof i) {
                ((i) h0Var).a(length, new a(pVarArr, pVarArr2));
            } else {
                for (int i10 = 0; i10 < length; i10++) {
                    V(i10, pVarArr, pVarArr2, this.f89904b.createWorker());
                }
            }
            this.f89903a.Q(pVarArr2);
        }
    }

    /* access modifiers changed from: package-private */
    public void V(int i10, p<? super T>[] pVarArr, p<T>[] pVarArr2, h0.c cVar) {
        pl.a aVar = pVarArr[i10];
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f89905c);
        if (aVar instanceof pl.a) {
            pVarArr2[i10] = new RunOnConditionalSubscriber(aVar, this.f89905c, spscArrayQueue, cVar);
        } else {
            pVarArr2[i10] = new RunOnSubscriber(aVar, this.f89905c, spscArrayQueue, cVar);
        }
    }
}
