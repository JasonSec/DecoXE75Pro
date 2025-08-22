package io.reactivex.subscribers;

import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.o;
import io.reactivex.observers.BaseTestConsumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.g;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements o<T>, q, b {

    /* renamed from: k  reason: collision with root package name */
    private final p<? super T> f90582k;

    /* renamed from: l  reason: collision with root package name */
    private volatile boolean f90583l;

    /* renamed from: m  reason: collision with root package name */
    private final AtomicReference<q> f90584m;

    /* renamed from: n  reason: collision with root package name */
    private final AtomicLong f90585n;

    /* renamed from: o  reason: collision with root package name */
    private l<T> f90586o;

    enum EmptySubscriber implements o<Object> {
        INSTANCE;

        public void onComplete() {
        }

        public void onError(Throwable th2) {
        }

        public void onNext(Object obj) {
        }

        public void onSubscribe(q qVar) {
        }
    }

    public TestSubscriber() {
        this(EmptySubscriber.INSTANCE, Long.MAX_VALUE);
    }

    public TestSubscriber(long j10) {
        this(EmptySubscriber.INSTANCE, j10);
    }

    public TestSubscriber(p<? super T> pVar) {
        this(pVar, Long.MAX_VALUE);
    }

    public TestSubscriber(p<? super T> pVar, long j10) {
        if (j10 >= 0) {
            this.f90582k = pVar;
            this.f90584m = new AtomicReference<>();
            this.f90585n = new AtomicLong(j10);
            return;
        }
        throw new IllegalArgumentException("Negative initial request not allowed");
    }

    public static <T> TestSubscriber<T> i0() {
        return new TestSubscriber<>();
    }

    public static <T> TestSubscriber<T> j0(long j10) {
        return new TestSubscriber<>(j10);
    }

    public static <T> TestSubscriber<T> k0(p<? super T> pVar) {
        return new TestSubscriber<>(pVar);
    }

    static String l0(int i10) {
        if (i10 == 0) {
            return "NONE";
        }
        if (i10 == 1) {
            return "SYNC";
        }
        if (i10 == 2) {
            return "ASYNC";
        }
        return "Unknown(" + i10 + ")";
    }

    /* access modifiers changed from: package-private */
    public final TestSubscriber<T> c0() {
        if (this.f90586o != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    public final void cancel() {
        if (!this.f90583l) {
            this.f90583l = true;
            SubscriptionHelper.cancel(this.f90584m);
        }
    }

    /* access modifiers changed from: package-private */
    public final TestSubscriber<T> d0(int i10) {
        int i11 = this.f90367h;
        if (i11 == i10) {
            return this;
        }
        if (this.f90586o != null) {
            throw new AssertionError("Fusion mode different. Expected: " + l0(i10) + ", actual: " + l0(i11));
        }
        throw T("Upstream is not fuseable");
    }

    public final void dispose() {
        cancel();
    }

    /* access modifiers changed from: package-private */
    public final TestSubscriber<T> e0() {
        if (this.f90586o == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    /* renamed from: f0 */
    public final TestSubscriber<T> q() {
        if (this.f90584m.get() != null) {
            throw T("Subscribed!");
        } else if (this.f90362c.isEmpty()) {
            return this;
        } else {
            throw T("Not subscribed but errors found");
        }
    }

    public final TestSubscriber<T> g0(g<? super TestSubscriber<T>> gVar) {
        try {
            gVar.accept(this);
            return this;
        } catch (Throwable th2) {
            throw ExceptionHelper.f(th2);
        }
    }

    /* renamed from: h0 */
    public final TestSubscriber<T> t() {
        if (this.f90584m.get() != null) {
            return this;
        }
        throw T("Not subscribed!");
    }

    public final boolean isDisposed() {
        return this.f90583l;
    }

    public final boolean m0() {
        return this.f90584m.get() != null;
    }

    public final boolean n0() {
        return this.f90583l;
    }

    /* access modifiers changed from: protected */
    public void o0() {
    }

    public void onComplete() {
        if (!this.f90365f) {
            this.f90365f = true;
            if (this.f90584m.get() == null) {
                this.f90362c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f90364e = Thread.currentThread();
            this.f90363d++;
            this.f90582k.onComplete();
        } finally {
            this.f90360a.countDown();
        }
    }

    public void onError(Throwable th2) {
        if (!this.f90365f) {
            this.f90365f = true;
            if (this.f90584m.get() == null) {
                this.f90362c.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f90364e = Thread.currentThread();
            this.f90362c.add(th2);
            if (th2 == null) {
                this.f90362c.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.f90582k.onError(th2);
        } finally {
            this.f90360a.countDown();
        }
    }

    public void onNext(T t10) {
        if (!this.f90365f) {
            this.f90365f = true;
            if (this.f90584m.get() == null) {
                this.f90362c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f90364e = Thread.currentThread();
        if (this.f90367h == 2) {
            while (true) {
                try {
                    T poll = this.f90586o.poll();
                    if (poll != null) {
                        this.f90361b.add(poll);
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    this.f90362c.add(th2);
                    this.f90586o.cancel();
                    return;
                }
            }
        } else {
            this.f90361b.add(t10);
            if (t10 == null) {
                this.f90362c.add(new NullPointerException("onNext received a null value"));
            }
            this.f90582k.onNext(t10);
        }
    }

    public void onSubscribe(q qVar) {
        this.f90364e = Thread.currentThread();
        if (qVar == null) {
            this.f90362c.add(new NullPointerException("onSubscribe received a null Subscription"));
        } else if (!androidx.camera.view.o.a(this.f90584m, (Object) null, qVar)) {
            qVar.cancel();
            if (this.f90584m.get() != SubscriptionHelper.CANCELLED) {
                this.f90362c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + qVar));
            }
        } else {
            int i10 = this.f90366g;
            if (i10 != 0 && (qVar instanceof l)) {
                l<T> lVar = (l) qVar;
                this.f90586o = lVar;
                int requestFusion = lVar.requestFusion(i10);
                this.f90367h = requestFusion;
                if (requestFusion == 1) {
                    this.f90365f = true;
                    this.f90364e = Thread.currentThread();
                    while (true) {
                        try {
                            T poll = this.f90586o.poll();
                            if (poll != null) {
                                this.f90361b.add(poll);
                            } else {
                                this.f90363d++;
                                return;
                            }
                        } catch (Throwable th2) {
                            this.f90362c.add(th2);
                            return;
                        }
                    }
                }
            }
            this.f90582k.onSubscribe(qVar);
            long andSet = this.f90585n.getAndSet(0);
            if (andSet != 0) {
                qVar.request(andSet);
            }
            o0();
        }
    }

    public final TestSubscriber<T> p0(long j10) {
        request(j10);
        return this;
    }

    /* access modifiers changed from: package-private */
    public final TestSubscriber<T> q0(int i10) {
        this.f90366g = i10;
        return this;
    }

    public final void request(long j10) {
        SubscriptionHelper.deferredRequest(this.f90584m, this.f90585n, j10);
    }
}
