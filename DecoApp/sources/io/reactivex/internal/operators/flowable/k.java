package io.reactivex.internal.operators.flowable;

import androidx.camera.view.o;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.n;
import io.reactivex.j;
import io.reactivex.subscribers.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class k<T, U extends Collection<? super T>> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    final long f88684c;

    /* renamed from: d  reason: collision with root package name */
    final long f88685d;

    /* renamed from: e  reason: collision with root package name */
    final TimeUnit f88686e;

    /* renamed from: f  reason: collision with root package name */
    final h0 f88687f;

    /* renamed from: g  reason: collision with root package name */
    final Callable<U> f88688g;

    /* renamed from: h  reason: collision with root package name */
    final int f88689h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f88690i;

    static final class a<T, U extends Collection<? super T>> extends h<T, U, U> implements q, Runnable, io.reactivex.disposables.b {
        long E3;
        long M3;
        U O2;
        io.reactivex.disposables.b V2;

        /* renamed from: b2  reason: collision with root package name */
        final Callable<U> f88691b2;

        /* renamed from: i2  reason: collision with root package name */
        final long f88692i2;

        /* renamed from: v2  reason: collision with root package name */
        final TimeUnit f88693v2;

        /* renamed from: w2  reason: collision with root package name */
        final int f88694w2;

        /* renamed from: w3  reason: collision with root package name */
        q f88695w3;

        /* renamed from: x2  reason: collision with root package name */
        final boolean f88696x2;

        /* renamed from: y2  reason: collision with root package name */
        final h0.c f88697y2;

        a(p<? super U> pVar, Callable<U> callable, long j10, TimeUnit timeUnit, int i10, boolean z10, h0.c cVar) {
            super(pVar, new MpscLinkedQueue());
            this.f88691b2 = callable;
            this.f88692i2 = j10;
            this.f88693v2 = timeUnit;
            this.f88694w2 = i10;
            this.f88696x2 = z10;
            this.f88697y2 = cVar;
        }

        public void cancel() {
            if (!this.f90306x1) {
                this.f90306x1 = true;
                dispose();
            }
        }

        public void dispose() {
            synchronized (this) {
                this.O2 = null;
            }
            this.f88695w3.cancel();
            this.f88697y2.dispose();
        }

        public boolean isDisposed() {
            return this.f88697y2.isDisposed();
        }

        /* renamed from: m */
        public boolean a(p<? super U> pVar, U u10) {
            pVar.onNext(u10);
            return true;
        }

        public void onComplete() {
            U u10;
            synchronized (this) {
                u10 = this.O2;
                this.O2 = null;
            }
            if (u10 != null) {
                this.f90305v1.offer(u10);
                this.f90307y1 = true;
                if (g()) {
                    n.e(this.f90305v1, this.f90304i1, false, this, this);
                }
                this.f88697y2.dispose();
            }
        }

        public void onError(Throwable th2) {
            synchronized (this) {
                this.O2 = null;
            }
            this.f90304i1.onError(th2);
            this.f88697y2.dispose();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
            if (r7.f88696x2 == false) goto L_0x0028;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0023, code lost:
            r7.V2.dispose();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0028, code lost:
            k(r0, false, r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
            r8 = (java.util.Collection) io.reactivex.internal.functions.a.g(r7.f88691b2.call(), "The supplied buffer is null");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
            monitor-enter(r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
            r7.O2 = r8;
            r7.M3++;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0042, code lost:
            monitor-exit(r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
            if (r7.f88696x2 == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0047, code lost:
            r0 = r7.f88697y2;
            r4 = r7.f88692i2;
            r7.V2 = r0.schedulePeriodically(r7, r4, r4, r7.f88693v2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0059, code lost:
            r8 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x005a, code lost:
            io.reactivex.exceptions.a.b(r8);
            cancel();
            r7.f90304i1.onError(r8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0065, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onNext(T r8) {
            /*
                r7 = this;
                monitor-enter(r7)
                U r0 = r7.O2     // Catch:{ all -> 0x0066 }
                if (r0 != 0) goto L_0x0007
                monitor-exit(r7)     // Catch:{ all -> 0x0066 }
                return
            L_0x0007:
                r0.add(r8)     // Catch:{ all -> 0x0066 }
                int r8 = r0.size()     // Catch:{ all -> 0x0066 }
                int r1 = r7.f88694w2     // Catch:{ all -> 0x0066 }
                if (r8 >= r1) goto L_0x0014
                monitor-exit(r7)     // Catch:{ all -> 0x0066 }
                return
            L_0x0014:
                r8 = 0
                r7.O2 = r8     // Catch:{ all -> 0x0066 }
                long r1 = r7.E3     // Catch:{ all -> 0x0066 }
                r3 = 1
                long r1 = r1 + r3
                r7.E3 = r1     // Catch:{ all -> 0x0066 }
                monitor-exit(r7)     // Catch:{ all -> 0x0066 }
                boolean r8 = r7.f88696x2
                if (r8 == 0) goto L_0x0028
                io.reactivex.disposables.b r8 = r7.V2
                r8.dispose()
            L_0x0028:
                r8 = 0
                r7.k(r0, r8, r7)
                java.util.concurrent.Callable<U> r8 = r7.f88691b2     // Catch:{ all -> 0x0059 }
                java.lang.Object r8 = r8.call()     // Catch:{ all -> 0x0059 }
                java.lang.String r0 = "The supplied buffer is null"
                java.lang.Object r8 = io.reactivex.internal.functions.a.g(r8, r0)     // Catch:{ all -> 0x0059 }
                java.util.Collection r8 = (java.util.Collection) r8     // Catch:{ all -> 0x0059 }
                monitor-enter(r7)
                r7.O2 = r8     // Catch:{ all -> 0x0056 }
                long r0 = r7.M3     // Catch:{ all -> 0x0056 }
                long r0 = r0 + r3
                r7.M3 = r0     // Catch:{ all -> 0x0056 }
                monitor-exit(r7)     // Catch:{ all -> 0x0056 }
                boolean r8 = r7.f88696x2
                if (r8 == 0) goto L_0x0055
                io.reactivex.h0$c r0 = r7.f88697y2
                long r4 = r7.f88692i2
                java.util.concurrent.TimeUnit r6 = r7.f88693v2
                r1 = r7
                r2 = r4
                io.reactivex.disposables.b r8 = r0.schedulePeriodically(r1, r2, r4, r6)
                r7.V2 = r8
            L_0x0055:
                return
            L_0x0056:
                r8 = move-exception
                monitor-exit(r7)     // Catch:{ all -> 0x0056 }
                throw r8
            L_0x0059:
                r8 = move-exception
                io.reactivex.exceptions.a.b(r8)
                r7.cancel()
                org.reactivestreams.p<? super V> r0 = r7.f90304i1
                r0.onError(r8)
                return
            L_0x0066:
                r8 = move-exception
                monitor-exit(r7)     // Catch:{ all -> 0x0066 }
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.k.a.onNext(java.lang.Object):void");
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88695w3, qVar)) {
                this.f88695w3 = qVar;
                try {
                    this.O2 = (Collection) io.reactivex.internal.functions.a.g(this.f88691b2.call(), "The supplied buffer is null");
                    this.f90304i1.onSubscribe(this);
                    h0.c cVar = this.f88697y2;
                    long j10 = this.f88692i2;
                    this.V2 = cVar.schedulePeriodically(this, j10, j10, this.f88693v2);
                    qVar.request(Long.MAX_VALUE);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88697y2.dispose();
                    qVar.cancel();
                    EmptySubscription.error(th2, this.f90304i1);
                }
            }
        }

        public void request(long j10) {
            l(j10);
        }

        public void run() {
            try {
                U u10 = (Collection) io.reactivex.internal.functions.a.g(this.f88691b2.call(), "The supplied buffer is null");
                synchronized (this) {
                    U u11 = this.O2;
                    if (u11 != null) {
                        if (this.E3 == this.M3) {
                            this.O2 = u10;
                            k(u11, false, this);
                        }
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                this.f90304i1.onError(th2);
            }
        }
    }

    static final class b<T, U extends Collection<? super T>> extends h<T, U, U> implements q, Runnable, io.reactivex.disposables.b {
        final AtomicReference<io.reactivex.disposables.b> O2 = new AtomicReference<>();

        /* renamed from: b2  reason: collision with root package name */
        final Callable<U> f88698b2;

        /* renamed from: i2  reason: collision with root package name */
        final long f88699i2;

        /* renamed from: v2  reason: collision with root package name */
        final TimeUnit f88700v2;

        /* renamed from: w2  reason: collision with root package name */
        final h0 f88701w2;

        /* renamed from: x2  reason: collision with root package name */
        q f88702x2;

        /* renamed from: y2  reason: collision with root package name */
        U f88703y2;

        b(p<? super U> pVar, Callable<U> callable, long j10, TimeUnit timeUnit, h0 h0Var) {
            super(pVar, new MpscLinkedQueue());
            this.f88698b2 = callable;
            this.f88699i2 = j10;
            this.f88700v2 = timeUnit;
            this.f88701w2 = h0Var;
        }

        public void cancel() {
            this.f90306x1 = true;
            this.f88702x2.cancel();
            DisposableHelper.dispose(this.O2);
        }

        public void dispose() {
            cancel();
        }

        public boolean isDisposed() {
            return this.O2.get() == DisposableHelper.DISPOSED;
        }

        /* renamed from: m */
        public boolean a(p<? super U> pVar, U u10) {
            this.f90304i1.onNext(u10);
            return true;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
            if (g() == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
            io.reactivex.internal.util.n.e(r4.f90305v1, r4.f90304i1, false, (io.reactivex.disposables.b) null, r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0010, code lost:
            r4.f90305v1.offer(r0);
            r4.f90307y1 = true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onComplete() {
            /*
                r4 = this;
                java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.b> r0 = r4.O2
                io.reactivex.internal.disposables.DisposableHelper.dispose(r0)
                monitor-enter(r4)
                U r0 = r4.f88703y2     // Catch:{ all -> 0x0027 }
                if (r0 != 0) goto L_0x000c
                monitor-exit(r4)     // Catch:{ all -> 0x0027 }
                return
            L_0x000c:
                r1 = 0
                r4.f88703y2 = r1     // Catch:{ all -> 0x0027 }
                monitor-exit(r4)     // Catch:{ all -> 0x0027 }
                pl.n<U> r2 = r4.f90305v1
                r2.offer(r0)
                r0 = 1
                r4.f90307y1 = r0
                boolean r0 = r4.g()
                if (r0 == 0) goto L_0x0026
                pl.n<U> r0 = r4.f90305v1
                org.reactivestreams.p<? super V> r2 = r4.f90304i1
                r3 = 0
                io.reactivex.internal.util.n.e(r0, r2, r3, r1, r4)
            L_0x0026:
                return
            L_0x0027:
                r0 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x0027 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.k.b.onComplete():void");
        }

        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.O2);
            synchronized (this) {
                this.f88703y2 = null;
            }
            this.f90304i1.onError(th2);
        }

        public void onNext(T t10) {
            synchronized (this) {
                U u10 = this.f88703y2;
                if (u10 != null) {
                    u10.add(t10);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88702x2, qVar)) {
                this.f88702x2 = qVar;
                try {
                    this.f88703y2 = (Collection) io.reactivex.internal.functions.a.g(this.f88698b2.call(), "The supplied buffer is null");
                    this.f90304i1.onSubscribe(this);
                    if (!this.f90306x1) {
                        qVar.request(Long.MAX_VALUE);
                        h0 h0Var = this.f88701w2;
                        long j10 = this.f88699i2;
                        io.reactivex.disposables.b schedulePeriodicallyDirect = h0Var.schedulePeriodicallyDirect(this, j10, j10, this.f88700v2);
                        if (!o.a(this.O2, (Object) null, schedulePeriodicallyDirect)) {
                            schedulePeriodicallyDirect.dispose();
                        }
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    EmptySubscription.error(th2, this.f90304i1);
                }
            }
        }

        public void request(long j10) {
            l(j10);
        }

        public void run() {
            try {
                U u10 = (Collection) io.reactivex.internal.functions.a.g(this.f88698b2.call(), "The supplied buffer is null");
                synchronized (this) {
                    U u11 = this.f88703y2;
                    if (u11 != null) {
                        this.f88703y2 = u10;
                        j(u11, false, this);
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                this.f90304i1.onError(th2);
            }
        }
    }

    static final class c<T, U extends Collection<? super T>> extends h<T, U, U> implements q, Runnable {
        q O2;

        /* renamed from: b2  reason: collision with root package name */
        final Callable<U> f88704b2;

        /* renamed from: i2  reason: collision with root package name */
        final long f88705i2;

        /* renamed from: v2  reason: collision with root package name */
        final long f88706v2;

        /* renamed from: w2  reason: collision with root package name */
        final TimeUnit f88707w2;

        /* renamed from: x2  reason: collision with root package name */
        final h0.c f88708x2;

        /* renamed from: y2  reason: collision with root package name */
        final List<U> f88709y2 = new LinkedList();

        final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final U f88710a;

            a(U u10) {
                this.f88710a = u10;
            }

            public void run() {
                synchronized (c.this) {
                    c.this.f88709y2.remove(this.f88710a);
                }
                c cVar = c.this;
                cVar.k(this.f88710a, false, cVar.f88708x2);
            }
        }

        c(p<? super U> pVar, Callable<U> callable, long j10, long j11, TimeUnit timeUnit, h0.c cVar) {
            super(pVar, new MpscLinkedQueue());
            this.f88704b2 = callable;
            this.f88705i2 = j10;
            this.f88706v2 = j11;
            this.f88707w2 = timeUnit;
            this.f88708x2 = cVar;
        }

        public void cancel() {
            this.f90306x1 = true;
            this.O2.cancel();
            this.f88708x2.dispose();
            o();
        }

        /* renamed from: m */
        public boolean a(p<? super U> pVar, U u10) {
            pVar.onNext(u10);
            return true;
        }

        /* access modifiers changed from: package-private */
        public void o() {
            synchronized (this) {
                this.f88709y2.clear();
            }
        }

        public void onComplete() {
            ArrayList<Collection> arrayList;
            synchronized (this) {
                arrayList = new ArrayList<>(this.f88709y2);
                this.f88709y2.clear();
            }
            for (Collection offer : arrayList) {
                this.f90305v1.offer(offer);
            }
            this.f90307y1 = true;
            if (g()) {
                n.e(this.f90305v1, this.f90304i1, false, this.f88708x2, this);
            }
        }

        public void onError(Throwable th2) {
            this.f90307y1 = true;
            this.f88708x2.dispose();
            o();
            this.f90304i1.onError(th2);
        }

        public void onNext(T t10) {
            synchronized (this) {
                for (U add : this.f88709y2) {
                    add.add(t10);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.O2, qVar)) {
                this.O2 = qVar;
                try {
                    Collection collection = (Collection) io.reactivex.internal.functions.a.g(this.f88704b2.call(), "The supplied buffer is null");
                    this.f88709y2.add(collection);
                    this.f90304i1.onSubscribe(this);
                    qVar.request(Long.MAX_VALUE);
                    h0.c cVar = this.f88708x2;
                    long j10 = this.f88706v2;
                    cVar.schedulePeriodically(this, j10, j10, this.f88707w2);
                    this.f88708x2.schedule(new a(collection), this.f88705i2, this.f88707w2);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88708x2.dispose();
                    qVar.cancel();
                    EmptySubscription.error(th2, this.f90304i1);
                }
            }
        }

        public void request(long j10) {
            l(j10);
        }

        public void run() {
            if (!this.f90306x1) {
                try {
                    Collection collection = (Collection) io.reactivex.internal.functions.a.g(this.f88704b2.call(), "The supplied buffer is null");
                    synchronized (this) {
                        if (!this.f90306x1) {
                            this.f88709y2.add(collection);
                            this.f88708x2.schedule(new a(collection), this.f88705i2, this.f88707w2);
                        }
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
                    this.f90304i1.onError(th2);
                }
            }
        }
    }

    public k(j<T> jVar, long j10, long j11, TimeUnit timeUnit, h0 h0Var, Callable<U> callable, int i10, boolean z10) {
        super(jVar);
        this.f88684c = j10;
        this.f88685d = j11;
        this.f88686e = timeUnit;
        this.f88687f = h0Var;
        this.f88688g = callable;
        this.f88689h = i10;
        this.f88690i = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        if (this.f88684c == this.f88685d && this.f88689h == Integer.MAX_VALUE) {
            this.f88548b.k6(new b(new e(pVar), this.f88688g, this.f88684c, this.f88686e, this.f88687f));
            return;
        }
        h0.c createWorker = this.f88687f.createWorker();
        if (this.f88684c == this.f88685d) {
            this.f88548b.k6(new a(new e(pVar), this.f88688g, this.f88684c, this.f88686e, this.f88689h, this.f88690i, createWorker));
        } else {
            this.f88548b.k6(new c(new e(pVar), this.f88688g, this.f88684c, this.f88685d, this.f88686e, createWorker));
        }
    }
}
