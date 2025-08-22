package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.subscribers.e;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class i<T, U extends Collection<? super T>, B> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    final Callable<? extends o<B>> f88642c;

    /* renamed from: d  reason: collision with root package name */
    final Callable<U> f88643d;

    static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.subscribers.b<B> {

        /* renamed from: b  reason: collision with root package name */
        final b<T, U, B> f88644b;

        /* renamed from: c  reason: collision with root package name */
        boolean f88645c;

        a(b<T, U, B> bVar) {
            this.f88644b = bVar;
        }

        public void onComplete() {
            if (!this.f88645c) {
                this.f88645c = true;
                this.f88644b.o();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88645c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88645c = true;
            this.f88644b.onError(th2);
        }

        public void onNext(B b10) {
            if (!this.f88645c) {
                this.f88645c = true;
                a();
                this.f88644b.o();
            }
        }
    }

    static final class b<T, U extends Collection<? super T>, B> extends h<T, U, U> implements io.reactivex.o<T>, q, io.reactivex.disposables.b {

        /* renamed from: b2  reason: collision with root package name */
        final Callable<U> f88646b2;

        /* renamed from: i2  reason: collision with root package name */
        final Callable<? extends o<B>> f88647i2;

        /* renamed from: v2  reason: collision with root package name */
        q f88648v2;

        /* renamed from: w2  reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.b> f88649w2 = new AtomicReference<>();

        /* renamed from: x2  reason: collision with root package name */
        U f88650x2;

        b(p<? super U> pVar, Callable<U> callable, Callable<? extends o<B>> callable2) {
            super(pVar, new MpscLinkedQueue());
            this.f88646b2 = callable;
            this.f88647i2 = callable2;
        }

        public void cancel() {
            if (!this.f90306x1) {
                this.f90306x1 = true;
                this.f88648v2.cancel();
                n();
                if (g()) {
                    this.f90305v1.clear();
                }
            }
        }

        public void dispose() {
            this.f88648v2.cancel();
            n();
        }

        public boolean isDisposed() {
            return this.f88649w2.get() == DisposableHelper.DISPOSED;
        }

        /* renamed from: m */
        public boolean a(p<? super U> pVar, U u10) {
            this.f90304i1.onNext(u10);
            return true;
        }

        /* access modifiers changed from: package-private */
        public void n() {
            DisposableHelper.dispose(this.f88649w2);
        }

        /* access modifiers changed from: package-private */
        public void o() {
            try {
                U u10 = (Collection) io.reactivex.internal.functions.a.g(this.f88646b2.call(), "The buffer supplied is null");
                try {
                    o oVar = (o) io.reactivex.internal.functions.a.g(this.f88647i2.call(), "The boundary publisher supplied is null");
                    a aVar = new a(this);
                    if (DisposableHelper.replace(this.f88649w2, aVar)) {
                        synchronized (this) {
                            U u11 = this.f88650x2;
                            if (u11 != null) {
                                this.f88650x2 = u10;
                                oVar.subscribe(aVar);
                                j(u11, false, this);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    io.reactivex.exceptions.a.b(th);
                    this.f90306x1 = true;
                    this.f88648v2.cancel();
                    this.f90304i1.onError(th);
                }
            } catch (Throwable th3) {
                th = th3;
                io.reactivex.exceptions.a.b(th);
                cancel();
                this.f90304i1.onError(th);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0019, code lost:
            io.reactivex.internal.util.n.e(r3.f90305v1, r3.f90304i1, false, r3, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x000b, code lost:
            r3.f90305v1.offer(r0);
            r3.f90307y1 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
            if (g() == false) goto L_?;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onComplete() {
            /*
                r3 = this;
                monitor-enter(r3)
                U r0 = r3.f88650x2     // Catch:{ all -> 0x0022 }
                if (r0 != 0) goto L_0x0007
                monitor-exit(r3)     // Catch:{ all -> 0x0022 }
                return
            L_0x0007:
                r1 = 0
                r3.f88650x2 = r1     // Catch:{ all -> 0x0022 }
                monitor-exit(r3)     // Catch:{ all -> 0x0022 }
                pl.n<U> r1 = r3.f90305v1
                r1.offer(r0)
                r0 = 1
                r3.f90307y1 = r0
                boolean r0 = r3.g()
                if (r0 == 0) goto L_0x0021
                pl.n<U> r0 = r3.f90305v1
                org.reactivestreams.p<? super V> r1 = r3.f90304i1
                r2 = 0
                io.reactivex.internal.util.n.e(r0, r1, r2, r3, r3)
            L_0x0021:
                return
            L_0x0022:
                r0 = move-exception
                monitor-exit(r3)     // Catch:{ all -> 0x0022 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.i.b.onComplete():void");
        }

        public void onError(Throwable th2) {
            cancel();
            this.f90304i1.onError(th2);
        }

        public void onNext(T t10) {
            synchronized (this) {
                U u10 = this.f88650x2;
                if (u10 != null) {
                    u10.add(t10);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88648v2, qVar)) {
                this.f88648v2 = qVar;
                p<? super V> pVar = this.f90304i1;
                try {
                    this.f88650x2 = (Collection) io.reactivex.internal.functions.a.g(this.f88646b2.call(), "The buffer supplied is null");
                    o oVar = (o) io.reactivex.internal.functions.a.g(this.f88647i2.call(), "The boundary publisher supplied is null");
                    a aVar = new a(this);
                    this.f88649w2.set(aVar);
                    pVar.onSubscribe(this);
                    if (!this.f90306x1) {
                        qVar.request(Long.MAX_VALUE);
                        oVar.subscribe(aVar);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f90306x1 = true;
                    qVar.cancel();
                    EmptySubscription.error(th2, pVar);
                }
            }
        }

        public void request(long j10) {
            l(j10);
        }
    }

    public i(j<T> jVar, Callable<? extends o<B>> callable, Callable<U> callable2) {
        super(jVar);
        this.f88642c = callable;
        this.f88643d = callable2;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        this.f88548b.k6(new b(new e(pVar), this.f88643d, this.f88642c));
    }
}
