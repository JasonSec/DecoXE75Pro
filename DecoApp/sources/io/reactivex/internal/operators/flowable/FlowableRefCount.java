package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.flowables.a;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ol.g;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableRefCount<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final a<T> f88407b;

    /* renamed from: c  reason: collision with root package name */
    final int f88408c;

    /* renamed from: d  reason: collision with root package name */
    final long f88409d;

    /* renamed from: e  reason: collision with root package name */
    final TimeUnit f88410e;

    /* renamed from: f  reason: collision with root package name */
    final h0 f88411f;

    /* renamed from: g  reason: collision with root package name */
    RefConnection f88412g;

    static final class RefConnection extends AtomicReference<b> implements Runnable, g<b> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        final FlowableRefCount<?> parent;
        long subscriberCount;
        b timer;

        RefConnection(FlowableRefCount<?> flowableRefCount) {
            this.parent = flowableRefCount;
        }

        /* renamed from: a */
        public void accept(b bVar) throws Exception {
            DisposableHelper.replace(this, bVar);
            synchronized (this.parent) {
                if (this.disconnectedEarly) {
                    ((c) this.parent.f88407b).d(bVar);
                }
            }
        }

        public void run() {
            this.parent.R8(this);
        }
    }

    static final class RefCountSubscriber<T> extends AtomicBoolean implements o<T>, q {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final p<? super T> downstream;
        final FlowableRefCount<T> parent;
        q upstream;

        RefCountSubscriber(p<? super T> pVar, FlowableRefCount<T> flowableRefCount, RefConnection refConnection) {
            this.downstream = pVar;
            this.parent = flowableRefCount;
            this.connection = refConnection;
        }

        public void cancel() {
            this.upstream.cancel();
            if (compareAndSet(false, true)) {
                this.parent.N8(this.connection);
            }
        }

        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.Q8(this.connection);
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (compareAndSet(false, true)) {
                this.parent.Q8(this.connection);
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.upstream.request(j10);
        }
    }

    public FlowableRefCount(a<T> aVar) {
        this(aVar, 1, 0, TimeUnit.NANOSECONDS, (h0) null);
    }

    public FlowableRefCount(a<T> aVar, int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        this.f88407b = aVar;
        this.f88408c = i10;
        this.f88409d = j10;
        this.f88410e = timeUnit;
        this.f88411f = h0Var;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N8(io.reactivex.internal.operators.flowable.FlowableRefCount.RefConnection r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            io.reactivex.internal.operators.flowable.FlowableRefCount$RefConnection r0 = r5.f88412g     // Catch:{ all -> 0x003f }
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
            long r0 = r5.f88409d     // Catch:{ all -> 0x003f }
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0025
            r5.R8(r6)     // Catch:{ all -> 0x003f }
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            return
        L_0x0025:
            io.reactivex.internal.disposables.SequentialDisposable r0 = new io.reactivex.internal.disposables.SequentialDisposable     // Catch:{ all -> 0x003f }
            r0.<init>()     // Catch:{ all -> 0x003f }
            r6.timer = r0     // Catch:{ all -> 0x003f }
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            io.reactivex.h0 r1 = r5.f88411f
            long r2 = r5.f88409d
            java.util.concurrent.TimeUnit r4 = r5.f88410e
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.N8(io.reactivex.internal.operators.flowable.FlowableRefCount$RefConnection):void");
    }

    /* access modifiers changed from: package-private */
    public void O8(RefConnection refConnection) {
        b bVar = refConnection.timer;
        if (bVar != null) {
            bVar.dispose();
            refConnection.timer = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void P8(RefConnection refConnection) {
        a<T> aVar = this.f88407b;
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
    public void Q8(io.reactivex.internal.operators.flowable.FlowableRefCount.RefConnection r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            io.reactivex.flowables.a<T> r0 = r8.f88407b     // Catch:{ all -> 0x003b }
            boolean r0 = r0 instanceof io.reactivex.internal.operators.flowable.s0     // Catch:{ all -> 0x003b }
            r1 = 0
            r2 = 0
            r4 = 1
            if (r0 == 0) goto L_0x0024
            io.reactivex.internal.operators.flowable.FlowableRefCount$RefConnection r0 = r8.f88412g     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x0017
            if (r0 != r9) goto L_0x0017
            r8.f88412g = r1     // Catch:{ all -> 0x003b }
            r8.O8(r9)     // Catch:{ all -> 0x003b }
        L_0x0017:
            long r0 = r9.subscriberCount     // Catch:{ all -> 0x003b }
            long r0 = r0 - r4
            r9.subscriberCount = r0     // Catch:{ all -> 0x003b }
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0039
        L_0x0020:
            r8.P8(r9)     // Catch:{ all -> 0x003b }
            goto L_0x0039
        L_0x0024:
            io.reactivex.internal.operators.flowable.FlowableRefCount$RefConnection r0 = r8.f88412g     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x0039
            if (r0 != r9) goto L_0x0039
            r8.O8(r9)     // Catch:{ all -> 0x003b }
            long r6 = r9.subscriberCount     // Catch:{ all -> 0x003b }
            long r6 = r6 - r4
            r9.subscriberCount = r6     // Catch:{ all -> 0x003b }
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0039
            r8.f88412g = r1     // Catch:{ all -> 0x003b }
            goto L_0x0020
        L_0x0039:
            monitor-exit(r8)     // Catch:{ all -> 0x003b }
            return
        L_0x003b:
            r9 = move-exception
            monitor-exit(r8)     // Catch:{ all -> 0x003b }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRefCount.Q8(io.reactivex.internal.operators.flowable.FlowableRefCount$RefConnection):void");
    }

    /* access modifiers changed from: package-private */
    public void R8(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.subscriberCount == 0 && refConnection == this.f88412g) {
                this.f88412g = null;
                b bVar = (b) refConnection.get();
                DisposableHelper.dispose(refConnection);
                a<T> aVar = this.f88407b;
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
    public void l6(p<? super T> pVar) {
        RefConnection refConnection;
        boolean z10;
        b bVar;
        synchronized (this) {
            refConnection = this.f88412g;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.f88412g = refConnection;
            }
            long j10 = refConnection.subscriberCount;
            if (j10 == 0 && (bVar = refConnection.timer) != null) {
                bVar.dispose();
            }
            long j11 = j10 + 1;
            refConnection.subscriberCount = j11;
            if (refConnection.connected || j11 != ((long) this.f88408c)) {
                z10 = false;
            } else {
                z10 = true;
                refConnection.connected = true;
            }
        }
        this.f88407b.k6(new RefCountSubscriber(pVar, this, refConnection));
        if (z10) {
            this.f88407b.R8(refConnection);
        }
    }
}
