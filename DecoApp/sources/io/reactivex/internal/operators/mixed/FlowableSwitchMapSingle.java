package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableSwitchMapSingle<T, R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final j<T> f89131b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends o0<? extends R>> f89132c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f89133d;

    static final class SwitchMapSingleSubscriber<T, R> extends AtomicInteger implements io.reactivex.o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        static final SwitchMapSingleObserver<Object> f89134a = new SwitchMapSingleObserver<>((SwitchMapSingleSubscriber) null);
        private static final long serialVersionUID = -5402190102429853762L;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final p<? super R> downstream;
        long emitted;
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicReference<SwitchMapSingleObserver<R>> inner = new AtomicReference<>();
        final o<? super T, ? extends o0<? extends R>> mapper;
        final AtomicLong requested = new AtomicLong();
        q upstream;

        static final class SwitchMapSingleObserver<R> extends AtomicReference<b> implements l0<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            volatile R item;
            final SwitchMapSingleSubscriber<?, R> parent;

            SwitchMapSingleObserver(SwitchMapSingleSubscriber<?, R> switchMapSingleSubscriber) {
                this.parent = switchMapSingleSubscriber;
            }

            /* access modifiers changed from: package-private */
            public void a() {
                DisposableHelper.dispose(this);
            }

            public void onError(Throwable th2) {
                this.parent.c(this, th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            public void onSuccess(R r10) {
                this.item = r10;
                this.parent.b();
            }
        }

        SwitchMapSingleSubscriber(p<? super R> pVar, o<? super T, ? extends o0<? extends R>> oVar, boolean z10) {
            this.downstream = pVar;
            this.mapper = oVar;
            this.delayErrors = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
            SwitchMapSingleObserver<Object> switchMapSingleObserver = f89134a;
            SwitchMapSingleObserver<Object> andSet = atomicReference.getAndSet(switchMapSingleObserver);
            if (andSet != null && andSet != switchMapSingleObserver) {
                andSet.a();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (getAndIncrement() == 0) {
                p<? super R> pVar = this.downstream;
                AtomicThrowable atomicThrowable = this.errors;
                AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
                AtomicLong atomicLong = this.requested;
                long j10 = this.emitted;
                int i10 = 1;
                while (!this.cancelled) {
                    if (atomicThrowable.get() == null || this.delayErrors) {
                        boolean z10 = this.done;
                        SwitchMapSingleObserver switchMapSingleObserver = atomicReference.get();
                        boolean z11 = switchMapSingleObserver == null;
                        if (z10 && z11) {
                            Throwable terminate = atomicThrowable.terminate();
                            if (terminate != null) {
                                pVar.onError(terminate);
                                return;
                            } else {
                                pVar.onComplete();
                                return;
                            }
                        } else if (z11 || switchMapSingleObserver.item == null || j10 == atomicLong.get()) {
                            this.emitted = j10;
                            i10 = addAndGet(-i10);
                            if (i10 == 0) {
                                return;
                            }
                        } else {
                            androidx.camera.view.o.a(atomicReference, switchMapSingleObserver, (Object) null);
                            pVar.onNext(switchMapSingleObserver.item);
                            j10++;
                        }
                    } else {
                        pVar.onError(atomicThrowable.terminate());
                        return;
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c(SwitchMapSingleObserver<R> switchMapSingleObserver, Throwable th2) {
            if (!androidx.camera.view.o.a(this.inner, switchMapSingleObserver, (Object) null) || !this.errors.addThrowable(th2)) {
                a.Y(th2);
                return;
            }
            if (!this.delayErrors) {
                this.upstream.cancel();
                a();
            }
            b();
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            a();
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
            SwitchMapSingleObserver<Object> switchMapSingleObserver;
            SwitchMapSingleObserver switchMapSingleObserver2 = this.inner.get();
            if (switchMapSingleObserver2 != null) {
                switchMapSingleObserver2.a();
            }
            try {
                o0 o0Var = (o0) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null SingleSource");
                SwitchMapSingleObserver switchMapSingleObserver3 = new SwitchMapSingleObserver(this);
                do {
                    switchMapSingleObserver = this.inner.get();
                    if (switchMapSingleObserver == f89134a) {
                        return;
                    }
                } while (!androidx.camera.view.o.a(this.inner, switchMapSingleObserver, switchMapSingleObserver3));
                o0Var.a(switchMapSingleObserver3);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.upstream.cancel();
                this.inner.getAndSet(f89134a);
                onError(th2);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }

        public void request(long j10) {
            io.reactivex.internal.util.b.a(this.requested, j10);
            b();
        }
    }

    public FlowableSwitchMapSingle(j<T> jVar, o<? super T, ? extends o0<? extends R>> oVar, boolean z10) {
        this.f89131b = jVar;
        this.f89132c = oVar;
        this.f89133d = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f89131b.k6(new SwitchMapSingleSubscriber(pVar, this.f89132c, this.f89133d));
    }
}
