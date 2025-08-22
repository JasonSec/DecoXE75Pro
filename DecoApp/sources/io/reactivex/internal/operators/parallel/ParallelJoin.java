package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.parallel.a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.n;

public final class ParallelJoin<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final a<? extends T> f89895b;

    /* renamed from: c  reason: collision with root package name */
    final int f89896c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f89897d;

    static final class JoinInnerSubscriber<T> extends AtomicReference<q> implements o<T> {
        private static final long serialVersionUID = 8410034718427740355L;
        final int limit;
        final JoinSubscriptionBase<T> parent;
        final int prefetch;
        long produced;
        volatile n<T> queue;

        JoinInnerSubscriber(JoinSubscriptionBase<T> joinSubscriptionBase, int i10) {
            this.parent = joinSubscriptionBase;
            this.prefetch = i10;
            this.limit = i10 - (i10 >> 2);
        }

        public boolean a() {
            return SubscriptionHelper.cancel(this);
        }

        /* access modifiers changed from: package-private */
        public n<T> b() {
            n<T> nVar = this.queue;
            if (nVar != null) {
                return nVar;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.prefetch);
            this.queue = spscArrayQueue;
            return spscArrayQueue;
        }

        public void c(long j10) {
            long j11 = this.produced + j10;
            if (j11 >= ((long) this.limit)) {
                this.produced = 0;
                ((q) get()).request(j11);
                return;
            }
            this.produced = j11;
        }

        public void d() {
            long j10 = this.produced + 1;
            if (j10 == ((long) this.limit)) {
                this.produced = 0;
                ((q) get()).request(j10);
                return;
            }
            this.produced = j10;
        }

        public void onComplete() {
            this.parent.d();
        }

        public void onError(Throwable th2) {
            this.parent.e(th2);
        }

        public void onNext(T t10) {
            this.parent.f(this, t10);
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, (long) this.prefetch);
        }
    }

    static final class JoinSubscription<T> extends JoinSubscriptionBase<T> {
        private static final long serialVersionUID = 6312374661811000451L;

        JoinSubscription(p<? super T> pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        /* access modifiers changed from: package-private */
        public void c() {
            if (getAndIncrement() == 0) {
                g();
            }
        }

        public void d() {
            this.done.decrementAndGet();
            c();
        }

        public void e(Throwable th2) {
            if (this.errors.compareAndSet((Object) null, th2)) {
                a();
                c();
            } else if (th2 != this.errors.get()) {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void f(JoinInnerSubscriber<T> joinInnerSubscriber, T t10) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.requested.get() != 0) {
                    this.downstream.onNext(t10);
                    if (this.requested.get() != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    joinInnerSubscriber.c(1);
                } else if (!joinInnerSubscriber.b().offer(t10)) {
                    a();
                    MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                    if (this.errors.compareAndSet((Object) null, missingBackpressureException)) {
                        this.downstream.onError(missingBackpressureException);
                        return;
                    } else {
                        io.reactivex.plugins.a.Y(missingBackpressureException);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!joinInnerSubscriber.b().offer(t10)) {
                a();
                e(new MissingBackpressureException("Queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            g();
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x005d, code lost:
            if (r12 == false) goto L_0x0065;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x005f, code lost:
            if (r15 == false) goto L_0x0065;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0061, code lost:
            r3.onComplete();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0064, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0065, code lost:
            if (r15 == false) goto L_0x0011;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void g() {
            /*
                r18 = this;
                r0 = r18
                io.reactivex.internal.operators.parallel.ParallelJoin$JoinInnerSubscriber<T>[] r1 = r0.subscribers
                int r2 = r1.length
                org.reactivestreams.p<? super T> r3 = r0.downstream
                r5 = 1
            L_0x0008:
                java.util.concurrent.atomic.AtomicLong r6 = r0.requested
                long r6 = r6.get()
                r8 = 0
                r10 = r8
            L_0x0011:
                int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r12 == 0) goto L_0x0067
                boolean r12 = r0.cancelled
                if (r12 == 0) goto L_0x001d
                r18.b()
                return
            L_0x001d:
                io.reactivex.internal.util.AtomicThrowable r12 = r0.errors
                java.lang.Object r12 = r12.get()
                java.lang.Throwable r12 = (java.lang.Throwable) r12
                if (r12 == 0) goto L_0x002e
                r18.b()
                r3.onError(r12)
                return
            L_0x002e:
                java.util.concurrent.atomic.AtomicInteger r12 = r0.done
                int r12 = r12.get()
                if (r12 != 0) goto L_0x0038
                r12 = 1
                goto L_0x0039
            L_0x0038:
                r12 = 0
            L_0x0039:
                r14 = 0
                r15 = 1
            L_0x003b:
                int r4 = r1.length
                if (r14 >= r4) goto L_0x005d
                r4 = r1[r14]
                pl.n<T> r13 = r4.queue
                if (r13 == 0) goto L_0x005a
                java.lang.Object r13 = r13.poll()
                if (r13 == 0) goto L_0x005a
                r3.onNext(r13)
                r4.d()
                r16 = 1
                long r10 = r10 + r16
                int r4 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r4 != 0) goto L_0x0059
                goto L_0x0067
            L_0x0059:
                r15 = 0
            L_0x005a:
                int r14 = r14 + 1
                goto L_0x003b
            L_0x005d:
                if (r12 == 0) goto L_0x0065
                if (r15 == 0) goto L_0x0065
                r3.onComplete()
                return
            L_0x0065:
                if (r15 == 0) goto L_0x0011
            L_0x0067:
                int r4 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r4 != 0) goto L_0x00ac
                boolean r4 = r0.cancelled
                if (r4 == 0) goto L_0x0073
                r18.b()
                return
            L_0x0073:
                io.reactivex.internal.util.AtomicThrowable r4 = r0.errors
                java.lang.Object r4 = r4.get()
                java.lang.Throwable r4 = (java.lang.Throwable) r4
                if (r4 == 0) goto L_0x0084
                r18.b()
                r3.onError(r4)
                return
            L_0x0084:
                java.util.concurrent.atomic.AtomicInteger r4 = r0.done
                int r4 = r4.get()
                if (r4 != 0) goto L_0x008e
                r4 = 1
                goto L_0x008f
            L_0x008e:
                r4 = 0
            L_0x008f:
                r12 = 0
            L_0x0090:
                if (r12 >= r2) goto L_0x00a3
                r13 = r1[r12]
                pl.n<T> r13 = r13.queue
                if (r13 == 0) goto L_0x00a0
                boolean r13 = r13.isEmpty()
                if (r13 != 0) goto L_0x00a0
                r13 = 0
                goto L_0x00a4
            L_0x00a0:
                int r12 = r12 + 1
                goto L_0x0090
            L_0x00a3:
                r13 = 1
            L_0x00a4:
                if (r4 == 0) goto L_0x00ac
                if (r13 == 0) goto L_0x00ac
                r3.onComplete()
                return
            L_0x00ac:
                int r4 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r4 == 0) goto L_0x00bf
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r4 == 0) goto L_0x00bf
                java.util.concurrent.atomic.AtomicLong r4 = r0.requested
                long r6 = -r10
                r4.addAndGet(r6)
            L_0x00bf:
                int r4 = r18.get()
                if (r4 != r5) goto L_0x00cd
                int r4 = -r5
                int r4 = r0.addAndGet(r4)
                if (r4 != 0) goto L_0x00cd
                return
            L_0x00cd:
                r5 = r4
                goto L_0x0008
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscription.g():void");
        }
    }

    static abstract class JoinSubscriptionBase<T> extends AtomicInteger implements q {
        private static final long serialVersionUID = 3100232009247827843L;
        volatile boolean cancelled;
        final AtomicInteger done = new AtomicInteger();
        final p<? super T> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicLong requested = new AtomicLong();
        final JoinInnerSubscriber<T>[] subscribers;

        JoinSubscriptionBase(p<? super T> pVar, int i10, int i11) {
            this.downstream = pVar;
            JoinInnerSubscriber<T>[] joinInnerSubscriberArr = new JoinInnerSubscriber[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                joinInnerSubscriberArr[i12] = new JoinInnerSubscriber<>(this, i11);
            }
            this.subscribers = joinInnerSubscriberArr;
            this.done.lazySet(i10);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            for (JoinInnerSubscriber<T> a10 : this.subscribers) {
                a10.a();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            for (JoinInnerSubscriber<T> joinInnerSubscriber : this.subscribers) {
                joinInnerSubscriber.queue = null;
            }
        }

        /* access modifiers changed from: package-private */
        public abstract void c();

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                a();
                if (getAndIncrement() == 0) {
                    b();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public abstract void d();

        /* access modifiers changed from: package-private */
        public abstract void e(Throwable th2);

        /* access modifiers changed from: package-private */
        public abstract void f(JoinInnerSubscriber<T> joinInnerSubscriber, T t10);

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
                c();
            }
        }
    }

    static final class JoinSubscriptionDelayError<T> extends JoinSubscriptionBase<T> {
        private static final long serialVersionUID = -5737965195918321883L;

        JoinSubscriptionDelayError(p<? super T> pVar, int i10, int i11) {
            super(pVar, i10, i11);
        }

        /* access modifiers changed from: package-private */
        public void c() {
            if (getAndIncrement() == 0) {
                g();
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.done.decrementAndGet();
            c();
        }

        /* access modifiers changed from: package-private */
        public void e(Throwable th2) {
            this.errors.addThrowable(th2);
            this.done.decrementAndGet();
            c();
        }

        /* access modifiers changed from: package-private */
        public void f(JoinInnerSubscriber<T> joinInnerSubscriber, T t10) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                if (!joinInnerSubscriber.b().offer(t10) && joinInnerSubscriber.a()) {
                    this.errors.addThrowable(new MissingBackpressureException("Queue full?!"));
                    this.done.decrementAndGet();
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            } else {
                if (this.requested.get() != 0) {
                    this.downstream.onNext(t10);
                    if (this.requested.get() != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    joinInnerSubscriber.c(1);
                } else if (!joinInnerSubscriber.b().offer(t10)) {
                    joinInnerSubscriber.a();
                    this.errors.addThrowable(new MissingBackpressureException("Queue full?!"));
                    this.done.decrementAndGet();
                    g();
                    return;
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            g();
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x004b, code lost:
            if (r12 == false) goto L_0x0067;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x004d, code lost:
            if (r15 == false) goto L_0x0067;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0057, code lost:
            if (((java.lang.Throwable) r0.errors.get()) == null) goto L_0x0063;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0059, code lost:
            r3.onError(r0.errors.terminate());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0063, code lost:
            r3.onComplete();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0067, code lost:
            if (r15 == false) goto L_0x0011;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:85:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void g() {
            /*
                r18 = this;
                r0 = r18
                io.reactivex.internal.operators.parallel.ParallelJoin$JoinInnerSubscriber<T>[] r1 = r0.subscribers
                int r2 = r1.length
                org.reactivestreams.p<? super T> r3 = r0.downstream
                r5 = 1
            L_0x0008:
                java.util.concurrent.atomic.AtomicLong r6 = r0.requested
                long r6 = r6.get()
                r8 = 0
                r10 = r8
            L_0x0011:
                int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r12 == 0) goto L_0x0069
                boolean r12 = r0.cancelled
                if (r12 == 0) goto L_0x001d
                r18.b()
                return
            L_0x001d:
                java.util.concurrent.atomic.AtomicInteger r12 = r0.done
                int r12 = r12.get()
                if (r12 != 0) goto L_0x0027
                r12 = 1
                goto L_0x0028
            L_0x0027:
                r12 = 0
            L_0x0028:
                r14 = 0
                r15 = 1
            L_0x002a:
                if (r14 >= r2) goto L_0x004b
                r4 = r1[r14]
                pl.n<T> r13 = r4.queue
                if (r13 == 0) goto L_0x0048
                java.lang.Object r13 = r13.poll()
                if (r13 == 0) goto L_0x0048
                r3.onNext(r13)
                r4.d()
                r16 = 1
                long r10 = r10 + r16
                int r4 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r4 != 0) goto L_0x0047
                goto L_0x0069
            L_0x0047:
                r15 = 0
            L_0x0048:
                int r14 = r14 + 1
                goto L_0x002a
            L_0x004b:
                if (r12 == 0) goto L_0x0067
                if (r15 == 0) goto L_0x0067
                io.reactivex.internal.util.AtomicThrowable r1 = r0.errors
                java.lang.Object r1 = r1.get()
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                if (r1 == 0) goto L_0x0063
                io.reactivex.internal.util.AtomicThrowable r1 = r0.errors
                java.lang.Throwable r1 = r1.terminate()
                r3.onError(r1)
                goto L_0x0066
            L_0x0063:
                r3.onComplete()
            L_0x0066:
                return
            L_0x0067:
                if (r15 == 0) goto L_0x0011
            L_0x0069:
                int r4 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r4 != 0) goto L_0x00b1
                boolean r4 = r0.cancelled
                if (r4 == 0) goto L_0x0075
                r18.b()
                return
            L_0x0075:
                java.util.concurrent.atomic.AtomicInteger r4 = r0.done
                int r4 = r4.get()
                if (r4 != 0) goto L_0x007f
                r4 = 1
                goto L_0x0080
            L_0x007f:
                r4 = 0
            L_0x0080:
                r12 = 0
            L_0x0081:
                if (r12 >= r2) goto L_0x0094
                r13 = r1[r12]
                pl.n<T> r13 = r13.queue
                if (r13 == 0) goto L_0x0091
                boolean r13 = r13.isEmpty()
                if (r13 != 0) goto L_0x0091
                r13 = 0
                goto L_0x0095
            L_0x0091:
                int r12 = r12 + 1
                goto L_0x0081
            L_0x0094:
                r13 = 1
            L_0x0095:
                if (r4 == 0) goto L_0x00b1
                if (r13 == 0) goto L_0x00b1
                io.reactivex.internal.util.AtomicThrowable r1 = r0.errors
                java.lang.Object r1 = r1.get()
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                if (r1 == 0) goto L_0x00ad
                io.reactivex.internal.util.AtomicThrowable r1 = r0.errors
                java.lang.Throwable r1 = r1.terminate()
                r3.onError(r1)
                goto L_0x00b0
            L_0x00ad:
                r3.onComplete()
            L_0x00b0:
                return
            L_0x00b1:
                int r4 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r4 == 0) goto L_0x00c4
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r4 == 0) goto L_0x00c4
                java.util.concurrent.atomic.AtomicLong r4 = r0.requested
                long r6 = -r10
                r4.addAndGet(r6)
            L_0x00c4:
                int r4 = r18.get()
                if (r4 != r5) goto L_0x00d2
                int r4 = -r5
                int r4 = r0.addAndGet(r4)
                if (r4 != 0) goto L_0x00d2
                return
            L_0x00d2:
                r5 = r4
                goto L_0x0008
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionDelayError.g():void");
        }
    }

    public ParallelJoin(a<? extends T> aVar, int i10, boolean z10) {
        this.f89895b = aVar;
        this.f89896c = i10;
        this.f89897d = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        JoinSubscriptionBase joinSubscriptionDelayError = this.f89897d ? new JoinSubscriptionDelayError(pVar, this.f89895b.F(), this.f89896c) : new JoinSubscription(pVar, this.f89895b.F(), this.f89896c);
        pVar.onSubscribe(joinSubscriptionDelayError);
        this.f89895b.Q(joinSubscriptionDelayError.subscribers);
    }
}
