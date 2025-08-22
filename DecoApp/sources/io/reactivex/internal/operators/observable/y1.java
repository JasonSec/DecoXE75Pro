package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.observers.k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.l;
import io.reactivex.subjects.UnicastSubject;
import io.reactivex.z;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class y1<T> extends a<T, z<T>> {

    /* renamed from: b  reason: collision with root package name */
    final long f89858b;

    /* renamed from: c  reason: collision with root package name */
    final long f89859c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f89860d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f89861e;

    /* renamed from: f  reason: collision with root package name */
    final long f89862f;

    /* renamed from: g  reason: collision with root package name */
    final int f89863g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f89864h;

    static final class a<T> extends k<T, Object, z<T>> implements io.reactivex.disposables.b {
        final long K;
        final TimeUnit L;
        final h0 M;
        final int P;
        final boolean Q;
        final long S;
        final h0.c W;
        long X;
        long Y;
        io.reactivex.disposables.b Z;

        /* renamed from: b1  reason: collision with root package name */
        UnicastSubject<T> f89865b1;

        /* renamed from: i1  reason: collision with root package name */
        volatile boolean f89866i1;

        /* renamed from: v1  reason: collision with root package name */
        final SequentialDisposable f89867v1 = new SequentialDisposable();

        /* renamed from: io.reactivex.internal.operators.observable.y1$a$a  reason: collision with other inner class name */
        static final class C0555a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final long f89868a;

            /* renamed from: b  reason: collision with root package name */
            final a<?> f89869b;

            C0555a(long j10, a<?> aVar) {
                this.f89868a = j10;
                this.f89869b = aVar;
            }

            public void run() {
                a<?> aVar = this.f89869b;
                if (!aVar.H) {
                    aVar.G.offer(this);
                } else {
                    aVar.f89866i1 = true;
                }
                if (aVar.g()) {
                    aVar.m();
                }
            }
        }

        a(g0<? super z<T>> g0Var, long j10, TimeUnit timeUnit, h0 h0Var, int i10, long j11, boolean z10) {
            super(g0Var, new MpscLinkedQueue());
            this.K = j10;
            this.L = timeUnit;
            this.M = h0Var;
            this.P = i10;
            this.S = j11;
            this.Q = z10;
            this.W = z10 ? h0Var.createWorker() : null;
        }

        public void dispose() {
            this.H = true;
        }

        public boolean isDisposed() {
            return this.H;
        }

        /* access modifiers changed from: package-private */
        public void l() {
            DisposableHelper.dispose(this.f89867v1);
            h0.c cVar = this.W;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* access modifiers changed from: package-private */
        public void m() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.G;
            g0<? super V> g0Var = this.F;
            UnicastSubject<T> unicastSubject = this.f89865b1;
            int i10 = 1;
            while (!this.f89866i1) {
                boolean z10 = this.I;
                Object poll = mpscLinkedQueue.poll();
                boolean z11 = poll == null;
                boolean z12 = poll instanceof C0555a;
                if (z10 && (z11 || z12)) {
                    this.f89865b1 = null;
                    mpscLinkedQueue.clear();
                    Throwable th2 = this.J;
                    if (th2 != null) {
                        unicastSubject.onError(th2);
                    } else {
                        unicastSubject.onComplete();
                    }
                    l();
                    return;
                } else if (z11) {
                    i10 = f(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else if (z12) {
                    C0555a aVar = (C0555a) poll;
                    if (!this.Q || this.Y == aVar.f89868a) {
                        unicastSubject.onComplete();
                        this.X = 0;
                        unicastSubject = UnicastSubject.l(this.P);
                        this.f89865b1 = unicastSubject;
                        g0Var.onNext(unicastSubject);
                    }
                } else {
                    unicastSubject.onNext(NotificationLite.getValue(poll));
                    long j10 = this.X + 1;
                    if (j10 >= this.S) {
                        this.Y++;
                        this.X = 0;
                        unicastSubject.onComplete();
                        unicastSubject = UnicastSubject.l(this.P);
                        this.f89865b1 = unicastSubject;
                        this.F.onNext(unicastSubject);
                        if (this.Q) {
                            io.reactivex.disposables.b bVar = (io.reactivex.disposables.b) this.f89867v1.get();
                            bVar.dispose();
                            h0.c cVar = this.W;
                            C0555a aVar2 = new C0555a(this.Y, this);
                            long j11 = this.K;
                            io.reactivex.disposables.b schedulePeriodically = cVar.schedulePeriodically(aVar2, j11, j11, this.L);
                            if (!this.f89867v1.compareAndSet(bVar, schedulePeriodically)) {
                                schedulePeriodically.dispose();
                            }
                        }
                    } else {
                        this.X = j10;
                    }
                }
            }
            this.Z.dispose();
            mpscLinkedQueue.clear();
            l();
        }

        public void onComplete() {
            this.I = true;
            if (g()) {
                m();
            }
            this.F.onComplete();
        }

        public void onError(Throwable th2) {
            this.J = th2;
            this.I = true;
            if (g()) {
                m();
            }
            this.F.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89866i1) {
                if (a()) {
                    UnicastSubject<T> unicastSubject = this.f89865b1;
                    unicastSubject.onNext(t10);
                    long j10 = this.X + 1;
                    if (j10 >= this.S) {
                        this.Y++;
                        this.X = 0;
                        unicastSubject.onComplete();
                        UnicastSubject<T> l10 = UnicastSubject.l(this.P);
                        this.f89865b1 = l10;
                        this.F.onNext(l10);
                        if (this.Q) {
                            ((io.reactivex.disposables.b) this.f89867v1.get()).dispose();
                            h0.c cVar = this.W;
                            C0555a aVar = new C0555a(this.Y, this);
                            long j11 = this.K;
                            DisposableHelper.replace(this.f89867v1, cVar.schedulePeriodically(aVar, j11, j11, this.L));
                        }
                    } else {
                        this.X = j10;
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
                m();
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            io.reactivex.disposables.b bVar2;
            if (DisposableHelper.validate(this.Z, bVar)) {
                this.Z = bVar;
                g0<? super V> g0Var = this.F;
                g0Var.onSubscribe(this);
                if (!this.H) {
                    UnicastSubject<T> l10 = UnicastSubject.l(this.P);
                    this.f89865b1 = l10;
                    g0Var.onNext(l10);
                    C0555a aVar = new C0555a(this.Y, this);
                    if (this.Q) {
                        h0.c cVar = this.W;
                        long j10 = this.K;
                        bVar2 = cVar.schedulePeriodically(aVar, j10, j10, this.L);
                    } else {
                        h0 h0Var = this.M;
                        long j11 = this.K;
                        bVar2 = h0Var.schedulePeriodicallyDirect(aVar, j11, j11, this.L);
                    }
                    this.f89867v1.replace(bVar2);
                }
            }
        }
    }

    static final class b<T> extends k<T, Object, z<T>> implements g0<T>, io.reactivex.disposables.b, Runnable {
        static final Object Y = new Object();
        final long K;
        final TimeUnit L;
        final h0 M;
        final int P;
        io.reactivex.disposables.b Q;
        UnicastSubject<T> S;
        final SequentialDisposable W = new SequentialDisposable();
        volatile boolean X;

        b(g0<? super z<T>> g0Var, long j10, TimeUnit timeUnit, h0 h0Var, int i10) {
            super(g0Var, new MpscLinkedQueue());
            this.K = j10;
            this.L = timeUnit;
            this.M = h0Var;
            this.P = i10;
        }

        /* access modifiers changed from: package-private */
        public void d() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.G;
            g0<? super V> g0Var = this.F;
            UnicastSubject<T> unicastSubject = this.S;
            int i10 = 1;
            while (true) {
                boolean z10 = this.X;
                boolean z11 = this.I;
                Object poll = mpscLinkedQueue.poll();
                if (!z11 || !(poll == null || poll == Y)) {
                    if (poll == null) {
                        i10 = f(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else if (poll == Y) {
                        unicastSubject.onComplete();
                        if (!z10) {
                            unicastSubject = UnicastSubject.l(this.P);
                            this.S = unicastSubject;
                            g0Var.onNext(unicastSubject);
                        } else {
                            this.Q.dispose();
                        }
                    } else {
                        unicastSubject.onNext(NotificationLite.getValue(poll));
                    }
                }
            }
            this.S = null;
            mpscLinkedQueue.clear();
            Throwable th2 = this.J;
            if (th2 != null) {
                unicastSubject.onError(th2);
            } else {
                unicastSubject.onComplete();
            }
            this.W.dispose();
        }

        public void dispose() {
            this.H = true;
        }

        public boolean isDisposed() {
            return this.H;
        }

        public void onComplete() {
            this.I = true;
            if (g()) {
                d();
            }
            this.F.onComplete();
        }

        public void onError(Throwable th2) {
            this.J = th2;
            this.I = true;
            if (g()) {
                d();
            }
            this.F.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.X) {
                if (a()) {
                    this.S.onNext(t10);
                    if (f(-1) == 0) {
                        return;
                    }
                } else {
                    this.G.offer(NotificationLite.next(t10));
                    if (!g()) {
                        return;
                    }
                }
                d();
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.Q, bVar)) {
                this.Q = bVar;
                this.S = UnicastSubject.l(this.P);
                g0<? super V> g0Var = this.F;
                g0Var.onSubscribe(this);
                g0Var.onNext(this.S);
                if (!this.H) {
                    h0 h0Var = this.M;
                    long j10 = this.K;
                    this.W.replace(h0Var.schedulePeriodicallyDirect(this, j10, j10, this.L));
                }
            }
        }

        public void run() {
            if (this.H) {
                this.X = true;
            }
            this.G.offer(Y);
            if (g()) {
                d();
            }
        }
    }

    static final class c<T> extends k<T, Object, z<T>> implements io.reactivex.disposables.b, Runnable {
        final long K;
        final long L;
        final TimeUnit M;
        final h0.c P;
        final int Q;
        final List<UnicastSubject<T>> S = new LinkedList();
        io.reactivex.disposables.b W;
        volatile boolean X;

        final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final UnicastSubject<T> f89870a;

            a(UnicastSubject<T> unicastSubject) {
                this.f89870a = unicastSubject;
            }

            public void run() {
                c.this.d(this.f89870a);
            }
        }

        static final class b<T> {

            /* renamed from: a  reason: collision with root package name */
            final UnicastSubject<T> f89872a;

            /* renamed from: b  reason: collision with root package name */
            final boolean f89873b;

            b(UnicastSubject<T> unicastSubject, boolean z10) {
                this.f89872a = unicastSubject;
                this.f89873b = z10;
            }
        }

        c(g0<? super z<T>> g0Var, long j10, long j11, TimeUnit timeUnit, h0.c cVar, int i10) {
            super(g0Var, new MpscLinkedQueue());
            this.K = j10;
            this.L = j11;
            this.M = timeUnit;
            this.P = cVar;
            this.Q = i10;
        }

        /* access modifiers changed from: package-private */
        public void d(UnicastSubject<T> unicastSubject) {
            this.G.offer(new b(unicastSubject, false));
            if (g()) {
                k();
            }
        }

        public void dispose() {
            this.H = true;
        }

        public boolean isDisposed() {
            return this.H;
        }

        /* access modifiers changed from: package-private */
        public void k() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.G;
            g0<? super V> g0Var = this.F;
            List<UnicastSubject<T>> list = this.S;
            int i10 = 1;
            while (true) {
                if (this.X) {
                    this.W.dispose();
                    mpscLinkedQueue.clear();
                    break;
                }
                boolean z10 = this.I;
                Object poll = mpscLinkedQueue.poll();
                boolean z11 = poll == null;
                boolean z12 = poll instanceof b;
                if (!z10 || (!z11 && !z12)) {
                    if (z11) {
                        i10 = f(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else if (z12) {
                        b bVar = (b) poll;
                        if (!bVar.f89873b) {
                            list.remove(bVar.f89872a);
                            bVar.f89872a.onComplete();
                            if (list.isEmpty() && this.H) {
                                this.X = true;
                            }
                        } else if (!this.H) {
                            UnicastSubject l10 = UnicastSubject.l(this.Q);
                            list.add(l10);
                            g0Var.onNext(l10);
                            this.P.schedule(new a(l10), this.K, this.M);
                        }
                    } else {
                        for (UnicastSubject<T> onNext : list) {
                            onNext.onNext(poll);
                        }
                    }
                }
            }
            mpscLinkedQueue.clear();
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
            this.P.dispose();
        }

        public void onComplete() {
            this.I = true;
            if (g()) {
                k();
            }
            this.F.onComplete();
        }

        public void onError(Throwable th2) {
            this.J = th2;
            this.I = true;
            if (g()) {
                k();
            }
            this.F.onError(th2);
        }

        public void onNext(T t10) {
            if (a()) {
                for (UnicastSubject<T> onNext : this.S) {
                    onNext.onNext(t10);
                }
                if (f(-1) == 0) {
                    return;
                }
            } else {
                this.G.offer(t10);
                if (!g()) {
                    return;
                }
            }
            k();
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.W, bVar)) {
                this.W = bVar;
                this.F.onSubscribe(this);
                if (!this.H) {
                    UnicastSubject l10 = UnicastSubject.l(this.Q);
                    this.S.add(l10);
                    this.F.onNext(l10);
                    this.P.schedule(new a(l10), this.K, this.M);
                    h0.c cVar = this.P;
                    long j10 = this.L;
                    cVar.schedulePeriodically(this, j10, j10, this.M);
                }
            }
        }

        public void run() {
            b bVar = new b(UnicastSubject.l(this.Q), true);
            if (!this.H) {
                this.G.offer(bVar);
            }
            if (g()) {
                k();
            }
        }
    }

    public y1(e0<T> e0Var, long j10, long j11, TimeUnit timeUnit, h0 h0Var, long j12, int i10, boolean z10) {
        super(e0Var);
        this.f89858b = j10;
        this.f89859c = j11;
        this.f89860d = timeUnit;
        this.f89861e = h0Var;
        this.f89862f = j12;
        this.f89863g = i10;
        this.f89864h = z10;
    }

    public void subscribeActual(g0<? super z<T>> g0Var) {
        l lVar = new l(g0Var);
        long j10 = this.f89858b;
        long j11 = this.f89859c;
        if (j10 == j11) {
            long j12 = this.f89862f;
            if (j12 == Long.MAX_VALUE) {
                this.f89489a.subscribe(new b(lVar, this.f89858b, this.f89860d, this.f89861e, this.f89863g));
            } else {
                this.f89489a.subscribe(new a(lVar, j10, this.f89860d, this.f89861e, this.f89863g, j12, this.f89864h));
            }
        } else {
            this.f89489a.subscribe(new c(lVar, j10, j11, this.f89860d, this.f89861e.createWorker(), this.f89863g));
        }
    }
}
