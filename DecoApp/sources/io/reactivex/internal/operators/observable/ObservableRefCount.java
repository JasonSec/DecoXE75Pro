package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.c;
import io.reactivex.observables.a;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ol.g;

public final class ObservableRefCount<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final a<T> f89345a;

    /* renamed from: b  reason: collision with root package name */
    final int f89346b;

    /* renamed from: c  reason: collision with root package name */
    final long f89347c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f89348d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f89349e;

    /* renamed from: f  reason: collision with root package name */
    RefConnection f89350f;

    static final class RefConnection extends AtomicReference<b> implements Runnable, g<b> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        final ObservableRefCount<?> parent;
        long subscriberCount;
        b timer;

        RefConnection(ObservableRefCount<?> observableRefCount) {
            this.parent = observableRefCount;
        }

        /* renamed from: a */
        public void accept(b bVar) throws Exception {
            DisposableHelper.replace(this, bVar);
            synchronized (this.parent) {
                if (this.disconnectedEarly) {
                    ((c) this.parent.f89345a).d(bVar);
                }
            }
        }

        public void run() {
            this.parent.j(this);
        }
    }

    static final class RefCountObserver<T> extends AtomicBoolean implements g0<T>, b {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final g0<? super T> downstream;
        final ObservableRefCount<T> parent;
        b upstream;

        RefCountObserver(g0<? super T> g0Var, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.downstream = g0Var;
            this.parent = observableRefCount;
            this.connection = refConnection;
        }

        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.parent.f(this.connection);
            }
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.i(this.connection);
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (compareAndSet(false, true)) {
                this.parent.i(this.connection);
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableRefCount(a<T> aVar) {
        this(aVar, 1, 0, TimeUnit.NANOSECONDS, (h0) null);
    }

    public ObservableRefCount(a<T> aVar, int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        this.f89345a = aVar;
        this.f89346b = i10;
        this.f89347c = j10;
        this.f89348d = timeUnit;
        this.f89349e = h0Var;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(io.reactivex.internal.operators.observable.ObservableRefCount.RefConnection r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            io.reactivex.internal.operators.observable.ObservableRefCount$RefConnection r0 = r5.f89350f     // Catch:{ all -> 0x003f }
            if (r0 == 0) goto L_0x003d
            if (r0 == r6) goto L_0x0008
            goto L_0x003d
        L_0x0008:
            long r0 = r6.subscriberCount     // Catch:{ all -> 0x003f }
            r2 = 1
            long r0 = r0 - r2
            r6.subscriberCount = r0     // Catch:{ all -> 0x003f }
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x003b
            boolean r0 = r6.connected     // Catch:{ all -> 0x003f }
            if (r0 != 0) goto L_0x001a
            goto L_0x003b
        L_0x001a:
            long r0 = r5.f89347c     // Catch:{ all -> 0x003f }
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0025
            r5.j(r6)     // Catch:{ all -> 0x003f }
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            return
        L_0x0025:
            io.reactivex.internal.disposables.SequentialDisposable r0 = new io.reactivex.internal.disposables.SequentialDisposable     // Catch:{ all -> 0x003f }
            r0.<init>()     // Catch:{ all -> 0x003f }
            r6.timer = r0     // Catch:{ all -> 0x003f }
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            io.reactivex.h0 r1 = r5.f89349e
            long r2 = r5.f89347c
            java.util.concurrent.TimeUnit r4 = r5.f89348d
            io.reactivex.disposables.b r6 = r1.scheduleDirect(r6, r2, r4)
            r0.replace(r6)
            return
        L_0x003b:
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            return
        L_0x003d:
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            return
        L_0x003f:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableRefCount.f(io.reactivex.internal.operators.observable.ObservableRefCount$RefConnection):void");
    }

    /* access modifiers changed from: package-private */
    public void g(RefConnection refConnection) {
        b bVar = refConnection.timer;
        if (bVar != null) {
            bVar.dispose();
            refConnection.timer = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void h(RefConnection refConnection) {
        a<T> aVar = this.f89345a;
        if (aVar instanceof b) {
            ((b) aVar).dispose();
        } else if (aVar instanceof c) {
            ((c) aVar).d((b) refConnection.get());
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001e, code lost:
        if (r0 == 0) goto L_0x0020;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i(io.reactivex.internal.operators.observable.ObservableRefCount.RefConnection r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            io.reactivex.observables.a<T> r0 = r8.f89345a     // Catch:{ all -> 0x003b }
            boolean r0 = r0 instanceof io.reactivex.internal.operators.observable.d1     // Catch:{ all -> 0x003b }
            r1 = 0
            r2 = 0
            r4 = 1
            if (r0 == 0) goto L_0x0024
            io.reactivex.internal.operators.observable.ObservableRefCount$RefConnection r0 = r8.f89350f     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x0017
            if (r0 != r9) goto L_0x0017
            r8.f89350f = r1     // Catch:{ all -> 0x003b }
            r8.g(r9)     // Catch:{ all -> 0x003b }
        L_0x0017:
            long r0 = r9.subscriberCount     // Catch:{ all -> 0x003b }
            long r0 = r0 - r4
            r9.subscriberCount = r0     // Catch:{ all -> 0x003b }
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0039
        L_0x0020:
            r8.h(r9)     // Catch:{ all -> 0x003b }
            goto L_0x0039
        L_0x0024:
            io.reactivex.internal.operators.observable.ObservableRefCount$RefConnection r0 = r8.f89350f     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x0039
            if (r0 != r9) goto L_0x0039
            r8.g(r9)     // Catch:{ all -> 0x003b }
            long r6 = r9.subscriberCount     // Catch:{ all -> 0x003b }
            long r6 = r6 - r4
            r9.subscriberCount = r6     // Catch:{ all -> 0x003b }
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0039
            r8.f89350f = r1     // Catch:{ all -> 0x003b }
            goto L_0x0020
        L_0x0039:
            monitor-exit(r8)     // Catch:{ all -> 0x003b }
            return
        L_0x003b:
            r9 = move-exception
            monitor-exit(r8)     // Catch:{ all -> 0x003b }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableRefCount.i(io.reactivex.internal.operators.observable.ObservableRefCount$RefConnection):void");
    }

    /* access modifiers changed from: package-private */
    public void j(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.subscriberCount == 0 && refConnection == this.f89350f) {
                this.f89350f = null;
                b bVar = (b) refConnection.get();
                DisposableHelper.dispose(refConnection);
                a<T> aVar = this.f89345a;
                if (aVar instanceof b) {
                    ((b) aVar).dispose();
                } else if (aVar instanceof c) {
                    if (bVar == null) {
                        refConnection.disconnectedEarly = true;
                    } else {
                        ((c) aVar).d(bVar);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        RefConnection refConnection;
        boolean z10;
        b bVar;
        synchronized (this) {
            refConnection = this.f89350f;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.f89350f = refConnection;
            }
            long j10 = refConnection.subscriberCount;
            if (j10 == 0 && (bVar = refConnection.timer) != null) {
                bVar.dispose();
            }
            long j11 = j10 + 1;
            refConnection.subscriberCount = j11;
            if (refConnection.connected || j11 != ((long) this.f89346b)) {
                z10 = false;
            } else {
                z10 = true;
                refConnection.connected = true;
            }
        }
        this.f89345a.subscribe(new RefCountObserver(g0Var, this, refConnection));
        if (z10) {
            this.f89345a.j(refConnection);
        }
    }
}
