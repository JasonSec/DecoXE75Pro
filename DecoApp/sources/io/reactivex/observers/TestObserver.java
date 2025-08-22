package io.reactivex.observers;

import androidx.camera.view.o;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.l0;
import io.reactivex.t;
import java.util.concurrent.atomic.AtomicReference;
import ol.g;
import pl.j;

public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements g0<T>, b, t<T>, l0<T>, d {

    /* renamed from: k  reason: collision with root package name */
    private final g0<? super T> f90370k;

    /* renamed from: l  reason: collision with root package name */
    private final AtomicReference<b> f90371l;

    /* renamed from: m  reason: collision with root package name */
    private j<T> f90372m;

    enum EmptyObserver implements g0<Object> {
        INSTANCE;

        public void onComplete() {
        }

        public void onError(Throwable th2) {
        }

        public void onNext(Object obj) {
        }

        public void onSubscribe(b bVar) {
        }
    }

    public TestObserver() {
        this(EmptyObserver.INSTANCE);
    }

    public TestObserver(g0<? super T> g0Var) {
        this.f90371l = new AtomicReference<>();
        this.f90370k = g0Var;
    }

    public static <T> TestObserver<T> i0() {
        return new TestObserver<>();
    }

    public static <T> TestObserver<T> j0(g0<? super T> g0Var) {
        return new TestObserver<>(g0Var);
    }

    static String k0(int i10) {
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
    public final TestObserver<T> c0() {
        if (this.f90372m != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    public final void cancel() {
        dispose();
    }

    /* access modifiers changed from: package-private */
    public final TestObserver<T> d0(int i10) {
        int i11 = this.f90367h;
        if (i11 == i10) {
            return this;
        }
        if (this.f90372m != null) {
            throw new AssertionError("Fusion mode different. Expected: " + k0(i10) + ", actual: " + k0(i11));
        }
        throw T("Upstream is not fuseable");
    }

    public final void dispose() {
        DisposableHelper.dispose(this.f90371l);
    }

    /* access modifiers changed from: package-private */
    public final TestObserver<T> e0() {
        if (this.f90372m == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    /* renamed from: f0 */
    public final TestObserver<T> q() {
        if (this.f90371l.get() != null) {
            throw T("Subscribed!");
        } else if (this.f90362c.isEmpty()) {
            return this;
        } else {
            throw T("Not subscribed but errors found");
        }
    }

    public final TestObserver<T> g0(g<? super TestObserver<T>> gVar) {
        try {
            gVar.accept(this);
            return this;
        } catch (Throwable th2) {
            throw ExceptionHelper.f(th2);
        }
    }

    /* renamed from: h0 */
    public final TestObserver<T> t() {
        if (this.f90371l.get() != null) {
            return this;
        }
        throw T("Not subscribed!");
    }

    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f90371l.get());
    }

    public final boolean l0() {
        return this.f90371l.get() != null;
    }

    public final boolean m0() {
        return isDisposed();
    }

    /* access modifiers changed from: package-private */
    public final TestObserver<T> n0(int i10) {
        this.f90366g = i10;
        return this;
    }

    public void onComplete() {
        if (!this.f90365f) {
            this.f90365f = true;
            if (this.f90371l.get() == null) {
                this.f90362c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f90364e = Thread.currentThread();
            this.f90363d++;
            this.f90370k.onComplete();
        } finally {
            this.f90360a.countDown();
        }
    }

    public void onError(Throwable th2) {
        if (!this.f90365f) {
            this.f90365f = true;
            if (this.f90371l.get() == null) {
                this.f90362c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f90364e = Thread.currentThread();
            if (th2 == null) {
                this.f90362c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.f90362c.add(th2);
            }
            this.f90370k.onError(th2);
        } finally {
            this.f90360a.countDown();
        }
    }

    public void onNext(T t10) {
        if (!this.f90365f) {
            this.f90365f = true;
            if (this.f90371l.get() == null) {
                this.f90362c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f90364e = Thread.currentThread();
        if (this.f90367h == 2) {
            while (true) {
                try {
                    T poll = this.f90372m.poll();
                    if (poll != null) {
                        this.f90361b.add(poll);
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    this.f90362c.add(th2);
                    this.f90372m.dispose();
                    return;
                }
            }
        } else {
            this.f90361b.add(t10);
            if (t10 == null) {
                this.f90362c.add(new NullPointerException("onNext received a null value"));
            }
            this.f90370k.onNext(t10);
        }
    }

    public void onSubscribe(b bVar) {
        this.f90364e = Thread.currentThread();
        if (bVar == null) {
            this.f90362c.add(new NullPointerException("onSubscribe received a null Subscription"));
        } else if (!o.a(this.f90371l, (Object) null, bVar)) {
            bVar.dispose();
            if (this.f90371l.get() != DisposableHelper.DISPOSED) {
                this.f90362c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + bVar));
            }
        } else {
            int i10 = this.f90366g;
            if (i10 != 0 && (bVar instanceof j)) {
                j<T> jVar = (j) bVar;
                this.f90372m = jVar;
                int requestFusion = jVar.requestFusion(i10);
                this.f90367h = requestFusion;
                if (requestFusion == 1) {
                    this.f90365f = true;
                    this.f90364e = Thread.currentThread();
                    while (true) {
                        try {
                            T poll = this.f90372m.poll();
                            if (poll != null) {
                                this.f90361b.add(poll);
                            } else {
                                this.f90363d++;
                                this.f90371l.lazySet(DisposableHelper.DISPOSED);
                                return;
                            }
                        } catch (Throwable th2) {
                            this.f90362c.add(th2);
                            return;
                        }
                    }
                }
            }
            this.f90370k.onSubscribe(bVar);
        }
    }

    public void onSuccess(T t10) {
        onNext(t10);
        onComplete();
    }
}
