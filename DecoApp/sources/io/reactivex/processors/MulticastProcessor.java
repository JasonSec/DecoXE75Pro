package io.reactivex.processors;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;
import pl.o;

@BackpressureSupport(BackpressureKind.FULL)
@SchedulerSupport("none")
public final class MulticastProcessor<T> extends a<T> {

    /* renamed from: n  reason: collision with root package name */
    static final MulticastSubscription[] f90437n = new MulticastSubscription[0];

    /* renamed from: o  reason: collision with root package name */
    static final MulticastSubscription[] f90438o = new MulticastSubscription[0];

    /* renamed from: b  reason: collision with root package name */
    final AtomicInteger f90439b = new AtomicInteger();

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<q> f90440c = new AtomicReference<>();

    /* renamed from: d  reason: collision with root package name */
    final AtomicReference<MulticastSubscription<T>[]> f90441d = new AtomicReference<>(f90437n);

    /* renamed from: e  reason: collision with root package name */
    final AtomicBoolean f90442e;

    /* renamed from: f  reason: collision with root package name */
    final int f90443f;

    /* renamed from: g  reason: collision with root package name */
    final int f90444g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f90445h;

    /* renamed from: i  reason: collision with root package name */
    volatile o<T> f90446i;

    /* renamed from: j  reason: collision with root package name */
    volatile boolean f90447j;

    /* renamed from: k  reason: collision with root package name */
    volatile Throwable f90448k;

    /* renamed from: l  reason: collision with root package name */
    int f90449l;

    /* renamed from: m  reason: collision with root package name */
    int f90450m;

    static final class MulticastSubscription<T> extends AtomicLong implements q {
        private static final long serialVersionUID = -363282618957264509L;
        final p<? super T> downstream;
        long emitted;
        final MulticastProcessor<T> parent;

        MulticastSubscription(p<? super T> pVar, MulticastProcessor<T> multicastProcessor) {
            this.downstream = pVar;
            this.parent = multicastProcessor;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void b(Throwable th2) {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onError(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public void c(T t10) {
            if (get() != Long.MIN_VALUE) {
                this.emitted++;
                this.downstream.onNext(t10);
            }
        }

        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.Z8(this);
            }
        }

        public void request(long j10) {
            long j11;
            long j12;
            if (SubscriptionHelper.validate(j10)) {
                do {
                    j11 = get();
                    if (j11 != Long.MIN_VALUE) {
                        j12 = Long.MAX_VALUE;
                        if (j11 != Long.MAX_VALUE) {
                            long j13 = j11 + j10;
                            if (j13 >= 0) {
                                j12 = j13;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } while (!compareAndSet(j11, j12));
                this.parent.X8();
            }
        }
    }

    MulticastProcessor(int i10, boolean z10) {
        a.h(i10, "bufferSize");
        this.f90443f = i10;
        this.f90444g = i10 - (i10 >> 2);
        this.f90445h = z10;
        this.f90442e = new AtomicBoolean();
    }

    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> T8() {
        return new MulticastProcessor<>(j.Y(), false);
    }

    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> U8(int i10) {
        return new MulticastProcessor<>(i10, false);
    }

    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> V8(int i10, boolean z10) {
        return new MulticastProcessor<>(i10, z10);
    }

    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> W8(boolean z10) {
        return new MulticastProcessor<>(j.Y(), z10);
    }

    public Throwable N8() {
        if (this.f90442e.get()) {
            return this.f90448k;
        }
        return null;
    }

    public boolean O8() {
        return this.f90442e.get() && this.f90448k == null;
    }

    public boolean P8() {
        return ((MulticastSubscription[]) this.f90441d.get()).length != 0;
    }

    public boolean Q8() {
        return this.f90442e.get() && this.f90448k != null;
    }

    /* access modifiers changed from: package-private */
    public boolean S8(MulticastSubscription<T> multicastSubscription) {
        MulticastSubscription[] multicastSubscriptionArr;
        MulticastSubscription[] multicastSubscriptionArr2;
        do {
            multicastSubscriptionArr = (MulticastSubscription[]) this.f90441d.get();
            if (multicastSubscriptionArr == f90438o) {
                return false;
            }
            int length = multicastSubscriptionArr.length;
            multicastSubscriptionArr2 = new MulticastSubscription[(length + 1)];
            System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
            multicastSubscriptionArr2[length] = multicastSubscription;
        } while (!androidx.camera.view.o.a(this.f90441d, multicastSubscriptionArr, multicastSubscriptionArr2));
        return true;
    }

    /* access modifiers changed from: package-private */
    public void X8() {
        int i10;
        T t10;
        if (this.f90439b.getAndIncrement() == 0) {
            AtomicReference<MulticastSubscription<T>[]> atomicReference = this.f90441d;
            int i11 = this.f90449l;
            int i12 = this.f90444g;
            int i13 = this.f90450m;
            int i14 = 1;
            while (true) {
                o<T> oVar = this.f90446i;
                if (oVar != null) {
                    MulticastSubscription[] multicastSubscriptionArr = (MulticastSubscription[]) atomicReference.get();
                    if (multicastSubscriptionArr.length != 0) {
                        int length = multicastSubscriptionArr.length;
                        long j10 = -1;
                        long j11 = -1;
                        int i15 = 0;
                        while (i15 < length) {
                            MulticastSubscription multicastSubscription = multicastSubscriptionArr[i15];
                            long j12 = multicastSubscription.get();
                            if (j12 >= 0) {
                                j11 = j11 == j10 ? j12 - multicastSubscription.emitted : Math.min(j11, j12 - multicastSubscription.emitted);
                            }
                            i15++;
                            j10 = -1;
                        }
                        int i16 = i11;
                        while (true) {
                            i10 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
                            if (i10 <= 0) {
                                break;
                            }
                            MulticastSubscription[] multicastSubscriptionArr2 = (MulticastSubscription[]) atomicReference.get();
                            if (multicastSubscriptionArr2 == f90438o) {
                                oVar.clear();
                                return;
                            } else if (multicastSubscriptionArr != multicastSubscriptionArr2) {
                                break;
                            } else {
                                boolean z10 = this.f90447j;
                                try {
                                    t10 = oVar.poll();
                                } catch (Throwable th2) {
                                    Throwable th3 = th2;
                                    io.reactivex.exceptions.a.b(th3);
                                    SubscriptionHelper.cancel(this.f90440c);
                                    this.f90448k = th3;
                                    this.f90447j = true;
                                    t10 = null;
                                    z10 = true;
                                }
                                boolean z11 = t10 == null;
                                if (z10 && z11) {
                                    Throwable th4 = this.f90448k;
                                    if (th4 != null) {
                                        for (MulticastSubscription b10 : (MulticastSubscription[]) atomicReference.getAndSet(f90438o)) {
                                            b10.b(th4);
                                        }
                                        return;
                                    }
                                    for (MulticastSubscription a10 : (MulticastSubscription[]) atomicReference.getAndSet(f90438o)) {
                                        a10.a();
                                    }
                                    return;
                                } else if (z11) {
                                    break;
                                } else {
                                    for (MulticastSubscription c10 : multicastSubscriptionArr) {
                                        c10.c(t10);
                                    }
                                    j11--;
                                    if (i13 != 1 && (i16 = i16 + 1) == i12) {
                                        this.f90440c.get().request((long) i12);
                                        i16 = 0;
                                    }
                                }
                            }
                        }
                        if (i10 == 0) {
                            MulticastSubscription[] multicastSubscriptionArr3 = (MulticastSubscription[]) atomicReference.get();
                            MulticastSubscription[] multicastSubscriptionArr4 = f90438o;
                            if (multicastSubscriptionArr3 == multicastSubscriptionArr4) {
                                oVar.clear();
                                return;
                            }
                            if (multicastSubscriptionArr == multicastSubscriptionArr3) {
                                if (this.f90447j && oVar.isEmpty()) {
                                    Throwable th5 = this.f90448k;
                                    if (th5 != null) {
                                        for (MulticastSubscription b11 : (MulticastSubscription[]) atomicReference.getAndSet(multicastSubscriptionArr4)) {
                                            b11.b(th5);
                                        }
                                        return;
                                    }
                                    for (MulticastSubscription a11 : (MulticastSubscription[]) atomicReference.getAndSet(multicastSubscriptionArr4)) {
                                        a11.a();
                                    }
                                    return;
                                }
                            }
                            i11 = i16;
                        }
                        i11 = i16;
                    }
                }
                this.f90449l = i11;
                i14 = this.f90439b.addAndGet(-i14);
                if (i14 == 0) {
                    return;
                }
            }
        }
    }

    public boolean Y8(T t10) {
        if (this.f90442e.get()) {
            return false;
        }
        a.g(t10, "offer called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90450m != 0 || !this.f90446i.offer(t10)) {
            return false;
        }
        X8();
        return true;
    }

    /* access modifiers changed from: package-private */
    public void Z8(MulticastSubscription<T> multicastSubscription) {
        while (true) {
            MulticastSubscription<T>[] multicastSubscriptionArr = (MulticastSubscription[]) this.f90441d.get();
            int length = multicastSubscriptionArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (multicastSubscriptionArr[i10] == multicastSubscription) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length != 1) {
                        MulticastSubscription[] multicastSubscriptionArr2 = new MulticastSubscription[(length - 1)];
                        System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, i10);
                        System.arraycopy(multicastSubscriptionArr, i10 + 1, multicastSubscriptionArr2, i10, (length - i10) - 1);
                        if (androidx.camera.view.o.a(this.f90441d, multicastSubscriptionArr, multicastSubscriptionArr2)) {
                            return;
                        }
                    } else if (this.f90445h) {
                        if (androidx.camera.view.o.a(this.f90441d, multicastSubscriptionArr, f90438o)) {
                            SubscriptionHelper.cancel(this.f90440c);
                            this.f90442e.set(true);
                            return;
                        }
                    } else if (androidx.camera.view.o.a(this.f90441d, multicastSubscriptionArr, f90437n)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void a9() {
        if (SubscriptionHelper.setOnce(this.f90440c, EmptySubscription.INSTANCE)) {
            this.f90446i = new SpscArrayQueue(this.f90443f);
        }
    }

    public void b9() {
        if (SubscriptionHelper.setOnce(this.f90440c, EmptySubscription.INSTANCE)) {
            this.f90446i = new io.reactivex.internal.queue.a(this.f90443f);
        }
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        Throwable th2;
        MulticastSubscription multicastSubscription = new MulticastSubscription(pVar, this);
        pVar.onSubscribe(multicastSubscription);
        if (S8(multicastSubscription)) {
            if (multicastSubscription.get() == Long.MIN_VALUE) {
                Z8(multicastSubscription);
            } else {
                X8();
            }
        } else if ((this.f90442e.get() || !this.f90445h) && (th2 = this.f90448k) != null) {
            pVar.onError(th2);
        } else {
            pVar.onComplete();
        }
    }

    public void onComplete() {
        if (this.f90442e.compareAndSet(false, true)) {
            this.f90447j = true;
            X8();
        }
    }

    public void onError(Throwable th2) {
        a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90442e.compareAndSet(false, true)) {
            this.f90448k = th2;
            this.f90447j = true;
            X8();
            return;
        }
        io.reactivex.plugins.a.Y(th2);
    }

    public void onNext(T t10) {
        if (!this.f90442e.get()) {
            if (this.f90450m == 0) {
                a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                if (!this.f90446i.offer(t10)) {
                    SubscriptionHelper.cancel(this.f90440c);
                    onError(new MissingBackpressureException());
                    return;
                }
            }
            X8();
        }
    }

    public void onSubscribe(q qVar) {
        if (SubscriptionHelper.setOnce(this.f90440c, qVar)) {
            if (qVar instanceof l) {
                l lVar = (l) qVar;
                int requestFusion = lVar.requestFusion(3);
                if (requestFusion == 1) {
                    this.f90450m = requestFusion;
                    this.f90446i = lVar;
                    this.f90447j = true;
                    X8();
                    return;
                } else if (requestFusion == 2) {
                    this.f90450m = requestFusion;
                    this.f90446i = lVar;
                    qVar.request((long) this.f90443f);
                    return;
                }
            }
            this.f90446i = new SpscArrayQueue(this.f90443f);
            qVar.request((long) this.f90443f);
        }
    }
}
