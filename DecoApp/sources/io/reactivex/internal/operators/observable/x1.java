package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.l;
import io.reactivex.subjects.UnicastSubject;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class x1<T, B, V> extends a<T, z<T>> {

    /* renamed from: b  reason: collision with root package name */
    final e0<B> f89835b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super B, ? extends e0<V>> f89836c;

    /* renamed from: d  reason: collision with root package name */
    final int f89837d;

    static final class a<T, V> extends io.reactivex.observers.d<V> {

        /* renamed from: b  reason: collision with root package name */
        final c<T, ?, V> f89838b;

        /* renamed from: c  reason: collision with root package name */
        final UnicastSubject<T> f89839c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89840d;

        a(c<T, ?, V> cVar, UnicastSubject<T> unicastSubject) {
            this.f89838b = cVar;
            this.f89839c = unicastSubject;
        }

        public void onComplete() {
            if (!this.f89840d) {
                this.f89840d = true;
                this.f89838b.d(this);
            }
        }

        public void onError(Throwable th2) {
            if (this.f89840d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89840d = true;
            this.f89838b.m(th2);
        }

        public void onNext(V v10) {
            dispose();
            onComplete();
        }
    }

    static final class b<T, B> extends io.reactivex.observers.d<B> {

        /* renamed from: b  reason: collision with root package name */
        final c<T, B, ?> f89841b;

        b(c<T, B, ?> cVar) {
            this.f89841b = cVar;
        }

        public void onComplete() {
            this.f89841b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89841b.m(th2);
        }

        public void onNext(B b10) {
            this.f89841b.n(b10);
        }
    }

    static final class c<T, B, V> extends k<T, Object, z<T>> implements io.reactivex.disposables.b {
        final e0<B> K;
        final o<? super B, ? extends e0<V>> L;
        final int M;
        final io.reactivex.disposables.a P;
        io.reactivex.disposables.b Q;
        final AtomicReference<io.reactivex.disposables.b> S = new AtomicReference<>();
        final List<UnicastSubject<T>> W;
        final AtomicLong X;
        final AtomicBoolean Y;

        c(g0<? super z<T>> g0Var, e0<B> e0Var, o<? super B, ? extends e0<V>> oVar, int i10) {
            super(g0Var, new MpscLinkedQueue());
            AtomicLong atomicLong = new AtomicLong();
            this.X = atomicLong;
            this.Y = new AtomicBoolean();
            this.K = e0Var;
            this.L = oVar;
            this.M = i10;
            this.P = new io.reactivex.disposables.a();
            this.W = new ArrayList();
            atomicLong.lazySet(1);
        }

        /* access modifiers changed from: package-private */
        public void d(a<T, V> aVar) {
            this.P.c(aVar);
            this.G.offer(new d(aVar.f89839c, null));
            if (g()) {
                l();
            }
        }

        public void dispose() {
            if (this.Y.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.S);
                if (this.X.decrementAndGet() == 0) {
                    this.Q.dispose();
                }
            }
        }

        public boolean isDisposed() {
            return this.Y.get();
        }

        public void j(g0<? super z<T>> g0Var, Object obj) {
        }

        /* access modifiers changed from: package-private */
        public void k() {
            this.P.dispose();
            DisposableHelper.dispose(this.S);
        }

        /* access modifiers changed from: package-private */
        public void l() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.G;
            g0<? super V> g0Var = this.F;
            List<UnicastSubject<T>> list = this.W;
            int i10 = 1;
            while (true) {
                boolean z10 = this.I;
                Object poll = mpscLinkedQueue.poll();
                boolean z11 = poll == null;
                if (z10 && z11) {
                    k();
                    Throwable th2 = this.J;
                    if (th2 != null) {
                        for (UnicastSubject<T> onError : list) {
                            onError.onError(th2);
                        }
                    } else {
                        for (UnicastSubject<T> onComplete : list) {
                            onComplete.onComplete();
                        }
                    }
                    list.clear();
                    return;
                } else if (z11) {
                    i10 = f(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else if (poll instanceof d) {
                    d dVar = (d) poll;
                    UnicastSubject<T> unicastSubject = dVar.f89842a;
                    if (unicastSubject != null) {
                        if (list.remove(unicastSubject)) {
                            dVar.f89842a.onComplete();
                            if (this.X.decrementAndGet() == 0) {
                                k();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.Y.get()) {
                        UnicastSubject l10 = UnicastSubject.l(this.M);
                        list.add(l10);
                        g0Var.onNext(l10);
                        try {
                            e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.L.apply(dVar.f89843b), "The ObservableSource supplied is null");
                            a aVar = new a(this, l10);
                            if (this.P.b(aVar)) {
                                this.X.getAndIncrement();
                                e0Var.subscribe(aVar);
                            }
                        } catch (Throwable th3) {
                            io.reactivex.exceptions.a.b(th3);
                            this.Y.set(true);
                            g0Var.onError(th3);
                        }
                    }
                } else {
                    for (UnicastSubject<T> onNext : list) {
                        onNext.onNext(NotificationLite.getValue(poll));
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void m(Throwable th2) {
            this.Q.dispose();
            this.P.dispose();
            onError(th2);
        }

        /* access modifiers changed from: package-private */
        public void n(B b10) {
            this.G.offer(new d((UnicastSubject) null, b10));
            if (g()) {
                l();
            }
        }

        public void onComplete() {
            if (!this.I) {
                this.I = true;
                if (g()) {
                    l();
                }
                if (this.X.decrementAndGet() == 0) {
                    this.P.dispose();
                }
                this.F.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.I) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.J = th2;
            this.I = true;
            if (g()) {
                l();
            }
            if (this.X.decrementAndGet() == 0) {
                this.P.dispose();
            }
            this.F.onError(th2);
        }

        public void onNext(T t10) {
            if (a()) {
                for (UnicastSubject<T> onNext : this.W) {
                    onNext.onNext(t10);
                }
                if (f(-1) == 0) {
                    return;
                }
            } else {
                this.G.offer(NotificationLite.next(t10));
                if (!g()) {
                    return;
                }
            }
            l();
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.Q, bVar)) {
                this.Q = bVar;
                this.F.onSubscribe(this);
                if (!this.Y.get()) {
                    b bVar2 = new b(this);
                    if (androidx.camera.view.o.a(this.S, (Object) null, bVar2)) {
                        this.K.subscribe(bVar2);
                    }
                }
            }
        }
    }

    static final class d<T, B> {

        /* renamed from: a  reason: collision with root package name */
        final UnicastSubject<T> f89842a;

        /* renamed from: b  reason: collision with root package name */
        final B f89843b;

        d(UnicastSubject<T> unicastSubject, B b10) {
            this.f89842a = unicastSubject;
            this.f89843b = b10;
        }
    }

    public x1(e0<T> e0Var, e0<B> e0Var2, o<? super B, ? extends e0<V>> oVar, int i10) {
        super(e0Var);
        this.f89835b = e0Var2;
        this.f89836c = oVar;
        this.f89837d = i10;
    }

    public void subscribeActual(g0<? super z<T>> g0Var) {
        this.f89489a.subscribe(new c(new l(g0Var), this.f89835b, this.f89836c, this.f89837d));
    }
}
