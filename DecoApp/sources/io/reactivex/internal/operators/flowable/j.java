package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.e;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class j<T, U extends Collection<? super T>, B> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    final o<B> f88658c;

    /* renamed from: d  reason: collision with root package name */
    final Callable<U> f88659d;

    static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.subscribers.b<B> {

        /* renamed from: b  reason: collision with root package name */
        final b<T, U, B> f88660b;

        a(b<T, U, B> bVar) {
            this.f88660b = bVar;
        }

        public void onComplete() {
            this.f88660b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88660b.onError(th2);
        }

        public void onNext(B b10) {
            this.f88660b.n();
        }
    }

    static final class b<T, U extends Collection<? super T>, B> extends h<T, U, U> implements io.reactivex.o<T>, q, io.reactivex.disposables.b {

        /* renamed from: b2  reason: collision with root package name */
        final Callable<U> f88661b2;

        /* renamed from: i2  reason: collision with root package name */
        final o<B> f88662i2;

        /* renamed from: v2  reason: collision with root package name */
        q f88663v2;

        /* renamed from: w2  reason: collision with root package name */
        io.reactivex.disposables.b f88664w2;

        /* renamed from: x2  reason: collision with root package name */
        U f88665x2;

        b(p<? super U> pVar, Callable<U> callable, o<B> oVar) {
            super(pVar, new MpscLinkedQueue());
            this.f88661b2 = callable;
            this.f88662i2 = oVar;
        }

        public void cancel() {
            if (!this.f90306x1) {
                this.f90306x1 = true;
                this.f88664w2.dispose();
                this.f88663v2.cancel();
                if (g()) {
                    this.f90305v1.clear();
                }
            }
        }

        public void dispose() {
            cancel();
        }

        public boolean isDisposed() {
            return this.f90306x1;
        }

        /* renamed from: m */
        public boolean a(p<? super U> pVar, U u10) {
            this.f90304i1.onNext(u10);
            return true;
        }

        /* access modifiers changed from: package-private */
        public void n() {
            try {
                U u10 = (Collection) io.reactivex.internal.functions.a.g(this.f88661b2.call(), "The buffer supplied is null");
                synchronized (this) {
                    U u11 = this.f88665x2;
                    if (u11 != null) {
                        this.f88665x2 = u10;
                        j(u11, false, this);
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                this.f90304i1.onError(th2);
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
                U r0 = r3.f88665x2     // Catch:{ all -> 0x0022 }
                if (r0 != 0) goto L_0x0007
                monitor-exit(r3)     // Catch:{ all -> 0x0022 }
                return
            L_0x0007:
                r1 = 0
                r3.f88665x2 = r1     // Catch:{ all -> 0x0022 }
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.j.b.onComplete():void");
        }

        public void onError(Throwable th2) {
            cancel();
            this.f90304i1.onError(th2);
        }

        public void onNext(T t10) {
            synchronized (this) {
                U u10 = this.f88665x2;
                if (u10 != null) {
                    u10.add(t10);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88663v2, qVar)) {
                this.f88663v2 = qVar;
                try {
                    this.f88665x2 = (Collection) io.reactivex.internal.functions.a.g(this.f88661b2.call(), "The buffer supplied is null");
                    a aVar = new a(this);
                    this.f88664w2 = aVar;
                    this.f90304i1.onSubscribe(this);
                    if (!this.f90306x1) {
                        qVar.request(Long.MAX_VALUE);
                        this.f88662i2.subscribe(aVar);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f90306x1 = true;
                    qVar.cancel();
                    EmptySubscription.error(th2, this.f90304i1);
                }
            }
        }

        public void request(long j10) {
            l(j10);
        }
    }

    public j(io.reactivex.j<T> jVar, o<B> oVar, Callable<U> callable) {
        super(jVar);
        this.f88658c = oVar;
        this.f88659d = callable;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        this.f88548b.k6(new b(new e(pVar), this.f88659d, this.f88658c));
    }
}
