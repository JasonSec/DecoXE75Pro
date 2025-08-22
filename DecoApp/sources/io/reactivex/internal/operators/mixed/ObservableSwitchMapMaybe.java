package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.a;
import io.reactivex.t;
import io.reactivex.w;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class ObservableSwitchMapMaybe<T, R> extends z<R> {

    /* renamed from: a  reason: collision with root package name */
    final z<T> f89168a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends w<? extends R>> f89169b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89170c;

    static final class SwitchMapMaybeMainObserver<T, R> extends AtomicInteger implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        static final SwitchMapMaybeObserver<Object> f89171a = new SwitchMapMaybeObserver<>((SwitchMapMaybeMainObserver) null);
        private static final long serialVersionUID = -5402190102429853762L;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final g0<? super R> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicReference<SwitchMapMaybeObserver<R>> inner = new AtomicReference<>();
        final o<? super T, ? extends w<? extends R>> mapper;
        b upstream;

        static final class SwitchMapMaybeObserver<R> extends AtomicReference<b> implements t<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            volatile R item;
            final SwitchMapMaybeMainObserver<?, R> parent;

            SwitchMapMaybeObserver(SwitchMapMaybeMainObserver<?, R> switchMapMaybeMainObserver) {
                this.parent = switchMapMaybeMainObserver;
            }

            /* access modifiers changed from: package-private */
            public void a() {
                DisposableHelper.dispose(this);
            }

            public void onComplete() {
                this.parent.c(this);
            }

            public void onError(Throwable th2) {
                this.parent.d(this, th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            public void onSuccess(R r10) {
                this.item = r10;
                this.parent.b();
            }
        }

        SwitchMapMaybeMainObserver(g0<? super R> g0Var, o<? super T, ? extends w<? extends R>> oVar, boolean z10) {
            this.downstream = g0Var;
            this.mapper = oVar;
            this.delayErrors = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver = f89171a;
            SwitchMapMaybeObserver<Object> andSet = atomicReference.getAndSet(switchMapMaybeObserver);
            if (andSet != null && andSet != switchMapMaybeObserver) {
                andSet.a();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (getAndIncrement() == 0) {
                g0<? super R> g0Var = this.downstream;
                AtomicThrowable atomicThrowable = this.errors;
                AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
                int i10 = 1;
                while (!this.cancelled) {
                    if (atomicThrowable.get() == null || this.delayErrors) {
                        boolean z10 = this.done;
                        SwitchMapMaybeObserver switchMapMaybeObserver = atomicReference.get();
                        boolean z11 = switchMapMaybeObserver == null;
                        if (z10 && z11) {
                            Throwable terminate = atomicThrowable.terminate();
                            if (terminate != null) {
                                g0Var.onError(terminate);
                                return;
                            } else {
                                g0Var.onComplete();
                                return;
                            }
                        } else if (z11 || switchMapMaybeObserver.item == null) {
                            i10 = addAndGet(-i10);
                            if (i10 == 0) {
                                return;
                            }
                        } else {
                            androidx.camera.view.o.a(atomicReference, switchMapMaybeObserver, (Object) null);
                            g0Var.onNext(switchMapMaybeObserver.item);
                        }
                    } else {
                        g0Var.onError(atomicThrowable.terminate());
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c(SwitchMapMaybeObserver<R> switchMapMaybeObserver) {
            if (androidx.camera.view.o.a(this.inner, switchMapMaybeObserver, (Object) null)) {
                b();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(SwitchMapMaybeObserver<R> switchMapMaybeObserver, Throwable th2) {
            if (!androidx.camera.view.o.a(this.inner, switchMapMaybeObserver, (Object) null) || !this.errors.addThrowable(th2)) {
                a.Y(th2);
                return;
            }
            if (!this.delayErrors) {
                this.upstream.dispose();
                a();
            }
            b();
        }

        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            a();
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            this.done = true;
            b();
        }

        public void onError(Throwable th2) {
            if (this.errors.addThrowable(th2)) {
                if (!this.delayErrors) {
                    a();
                }
                this.done = true;
                b();
                return;
            }
            a.Y(th2);
        }

        public void onNext(T t10) {
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver;
            SwitchMapMaybeObserver switchMapMaybeObserver2 = this.inner.get();
            if (switchMapMaybeObserver2 != null) {
                switchMapMaybeObserver2.a();
            }
            try {
                w wVar = (w) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null MaybeSource");
                SwitchMapMaybeObserver switchMapMaybeObserver3 = new SwitchMapMaybeObserver(this);
                do {
                    switchMapMaybeObserver = this.inner.get();
                    if (switchMapMaybeObserver == f89171a) {
                        return;
                    }
                } while (!androidx.camera.view.o.a(this.inner, switchMapMaybeObserver, switchMapMaybeObserver3));
                wVar.a(switchMapMaybeObserver3);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.dispose();
                this.inner.getAndSet(f89171a);
                onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableSwitchMapMaybe(z<T> zVar, o<? super T, ? extends w<? extends R>> oVar, boolean z10) {
        this.f89168a = zVar;
        this.f89169b = oVar;
        this.f89170c = z10;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        if (!b.b(this.f89168a, this.f89169b, g0Var)) {
            this.f89168a.subscribe(new SwitchMapMaybeMainObserver(g0Var, this.f89169b, this.f89170c));
        }
    }
}
