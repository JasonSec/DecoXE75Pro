package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class UnicastProcessor<T> extends a<T> {

    /* renamed from: b  reason: collision with root package name */
    final a<T> f90480b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<Runnable> f90481c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f90482d;

    /* renamed from: e  reason: collision with root package name */
    volatile boolean f90483e;

    /* renamed from: f  reason: collision with root package name */
    Throwable f90484f;

    /* renamed from: g  reason: collision with root package name */
    final AtomicReference<p<? super T>> f90485g;

    /* renamed from: h  reason: collision with root package name */
    volatile boolean f90486h;

    /* renamed from: i  reason: collision with root package name */
    final AtomicBoolean f90487i;

    /* renamed from: j  reason: collision with root package name */
    final BasicIntQueueSubscription<T> f90488j;

    /* renamed from: k  reason: collision with root package name */
    final AtomicLong f90489k;

    /* renamed from: l  reason: collision with root package name */
    boolean f90490l;

    final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        private static final long serialVersionUID = -4896760517184205454L;

        UnicastQueueSubscription() {
        }

        public void cancel() {
            if (!UnicastProcessor.this.f90486h) {
                UnicastProcessor.this.f90486h = true;
                UnicastProcessor.this.Y8();
                UnicastProcessor.this.f90485g.lazySet((Object) null);
                if (UnicastProcessor.this.f90488j.getAndIncrement() == 0) {
                    UnicastProcessor.this.f90485g.lazySet((Object) null);
                    UnicastProcessor unicastProcessor = UnicastProcessor.this;
                    if (!unicastProcessor.f90490l) {
                        unicastProcessor.f90480b.clear();
                    }
                }
            }
        }

        public void clear() {
            UnicastProcessor.this.f90480b.clear();
        }

        public boolean isEmpty() {
            return UnicastProcessor.this.f90480b.isEmpty();
        }

        @Nullable
        public T poll() {
            return UnicastProcessor.this.f90480b.poll();
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(UnicastProcessor.this.f90489k, j10);
                UnicastProcessor.this.Z8();
            }
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.f90490l = true;
            return 2;
        }
    }

    UnicastProcessor(int i10) {
        this(i10, (Runnable) null, true);
    }

    UnicastProcessor(int i10, Runnable runnable) {
        this(i10, runnable, true);
    }

    UnicastProcessor(int i10, Runnable runnable, boolean z10) {
        this.f90480b = new a<>(io.reactivex.internal.functions.a.h(i10, "capacityHint"));
        this.f90481c = new AtomicReference<>(runnable);
        this.f90482d = z10;
        this.f90485g = new AtomicReference<>();
        this.f90487i = new AtomicBoolean();
        this.f90488j = new UnicastQueueSubscription();
        this.f90489k = new AtomicLong();
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> T8() {
        return new UnicastProcessor<>(j.Y());
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> U8(int i10) {
        return new UnicastProcessor<>(i10);
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> V8(int i10, Runnable runnable) {
        io.reactivex.internal.functions.a.g(runnable, "onTerminate");
        return new UnicastProcessor<>(i10, runnable);
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> W8(int i10, Runnable runnable, boolean z10) {
        io.reactivex.internal.functions.a.g(runnable, "onTerminate");
        return new UnicastProcessor<>(i10, runnable, z10);
    }

    @CheckReturnValue
    @NonNull
    public static <T> UnicastProcessor<T> X8(boolean z10) {
        return new UnicastProcessor<>(j.Y(), (Runnable) null, z10);
    }

    @Nullable
    public Throwable N8() {
        if (this.f90483e) {
            return this.f90484f;
        }
        return null;
    }

    public boolean O8() {
        return this.f90483e && this.f90484f == null;
    }

    public boolean P8() {
        return this.f90485g.get() != null;
    }

    public boolean Q8() {
        return this.f90483e && this.f90484f != null;
    }

    /* access modifiers changed from: package-private */
    public boolean S8(boolean z10, boolean z11, boolean z12, p<? super T> pVar, a<T> aVar) {
        if (this.f90486h) {
            aVar.clear();
            this.f90485g.lazySet((Object) null);
            return true;
        } else if (!z11) {
            return false;
        } else {
            if (z10 && this.f90484f != null) {
                aVar.clear();
                this.f90485g.lazySet((Object) null);
                pVar.onError(this.f90484f);
                return true;
            } else if (!z12) {
                return false;
            } else {
                Throwable th2 = this.f90484f;
                this.f90485g.lazySet((Object) null);
                if (th2 != null) {
                    pVar.onError(th2);
                } else {
                    pVar.onComplete();
                }
                return true;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void Y8() {
        Runnable andSet = this.f90481c.getAndSet((Object) null);
        if (andSet != null) {
            andSet.run();
        }
    }

    /* access modifiers changed from: package-private */
    public void Z8() {
        if (this.f90488j.getAndIncrement() == 0) {
            p pVar = this.f90485g.get();
            int i10 = 1;
            while (pVar == null) {
                i10 = this.f90488j.addAndGet(-i10);
                if (i10 != 0) {
                    pVar = this.f90485g.get();
                } else {
                    return;
                }
            }
            if (this.f90490l) {
                a9(pVar);
            } else {
                b9(pVar);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void a9(p<? super T> pVar) {
        a<T> aVar = this.f90480b;
        int i10 = 1;
        boolean z10 = !this.f90482d;
        while (!this.f90486h) {
            boolean z11 = this.f90483e;
            if (!z10 || !z11 || this.f90484f == null) {
                pVar.onNext(null);
                if (z11) {
                    this.f90485g.lazySet((Object) null);
                    Throwable th2 = this.f90484f;
                    if (th2 != null) {
                        pVar.onError(th2);
                        return;
                    } else {
                        pVar.onComplete();
                        return;
                    }
                } else {
                    i10 = this.f90488j.addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
            } else {
                aVar.clear();
                this.f90485g.lazySet((Object) null);
                pVar.onError(this.f90484f);
                return;
            }
        }
        this.f90485g.lazySet((Object) null);
    }

    /* access modifiers changed from: package-private */
    public void b9(p<? super T> pVar) {
        int i10;
        long j10;
        a<T> aVar = this.f90480b;
        boolean z10 = true;
        boolean z11 = !this.f90482d;
        int i11 = 1;
        while (true) {
            long j11 = this.f90489k.get();
            long j12 = 0;
            while (true) {
                i10 = (j11 > j12 ? 1 : (j11 == j12 ? 0 : -1));
                if (i10 == 0) {
                    j10 = j12;
                    p<? super T> pVar2 = pVar;
                    break;
                }
                boolean z12 = this.f90483e;
                T poll = aVar.poll();
                boolean z13 = poll == null ? z10 : false;
                T t10 = poll;
                j10 = j12;
                if (!S8(z11, z12, z13, pVar, aVar)) {
                    p<? super T> pVar3 = pVar;
                    if (z13) {
                        break;
                    }
                    pVar3.onNext(t10);
                    j12 = 1 + j10;
                    z10 = true;
                } else {
                    return;
                }
            }
            if (i10 == 0) {
                if (S8(z11, this.f90483e, aVar.isEmpty(), pVar, aVar)) {
                    return;
                }
            }
            if (!(j10 == 0 || j11 == Long.MAX_VALUE)) {
                this.f90489k.addAndGet(-j10);
            }
            i11 = this.f90488j.addAndGet(-i11);
            if (i11 != 0) {
                z10 = true;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        if (this.f90487i.get() || !this.f90487i.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), pVar);
            return;
        }
        pVar.onSubscribe(this.f90488j);
        this.f90485g.set(pVar);
        if (this.f90486h) {
            this.f90485g.lazySet((Object) null);
        } else {
            Z8();
        }
    }

    public void onComplete() {
        if (!this.f90483e && !this.f90486h) {
            this.f90483e = true;
            Y8();
            Z8();
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90483e || this.f90486h) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f90484f = th2;
        this.f90483e = true;
        Y8();
        Z8();
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f90483e && !this.f90486h) {
            this.f90480b.offer(t10);
            Z8();
        }
    }

    public void onSubscribe(q qVar) {
        if (this.f90483e || this.f90486h) {
            qVar.cancel();
        } else {
            qVar.request(Long.MAX_VALUE);
        }
    }
}
