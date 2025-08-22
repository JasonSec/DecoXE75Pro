package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.j;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.n;

public final class j1<T, B, V> extends a<T, j<T>> {

    /* renamed from: c  reason: collision with root package name */
    final o<B> f88668c;

    /* renamed from: d  reason: collision with root package name */
    final ol.o<? super B, ? extends o<V>> f88669d;

    /* renamed from: e  reason: collision with root package name */
    final int f88670e;

    static final class a<T, V> extends io.reactivex.subscribers.b<V> {

        /* renamed from: b  reason: collision with root package name */
        final c<T, ?, V> f88671b;

        /* renamed from: c  reason: collision with root package name */
        final UnicastProcessor<T> f88672c;

        /* renamed from: d  reason: collision with root package name */
        boolean f88673d;

        a(c<T, ?, V> cVar, UnicastProcessor<T> unicastProcessor) {
            this.f88671b = cVar;
            this.f88672c = unicastProcessor;
        }

        public void onComplete() {
            if (!this.f88673d) {
                this.f88673d = true;
                this.f88671b.m(this);
            }
        }

        public void onError(Throwable th2) {
            if (this.f88673d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88673d = true;
            this.f88671b.o(th2);
        }

        public void onNext(V v10) {
            a();
            onComplete();
        }
    }

    static final class b<T, B> extends io.reactivex.subscribers.b<B> {

        /* renamed from: b  reason: collision with root package name */
        final c<T, B, ?> f88674b;

        b(c<T, B, ?> cVar) {
            this.f88674b = cVar;
        }

        public void onComplete() {
            this.f88674b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88674b.o(th2);
        }

        public void onNext(B b10) {
            this.f88674b.q(b10);
        }
    }

    static final class c<T, B, V> extends h<T, Object, j<T>> implements q {
        final List<UnicastProcessor<T>> O2;
        final AtomicLong V2;

        /* renamed from: b2  reason: collision with root package name */
        final o<B> f88675b2;

        /* renamed from: i2  reason: collision with root package name */
        final ol.o<? super B, ? extends o<V>> f88676i2;

        /* renamed from: v2  reason: collision with root package name */
        final int f88677v2;

        /* renamed from: w2  reason: collision with root package name */
        final io.reactivex.disposables.a f88678w2;

        /* renamed from: w3  reason: collision with root package name */
        final AtomicBoolean f88679w3;

        /* renamed from: x2  reason: collision with root package name */
        q f88680x2;

        /* renamed from: y2  reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.b> f88681y2 = new AtomicReference<>();

        c(p<? super j<T>> pVar, o<B> oVar, ol.o<? super B, ? extends o<V>> oVar2, int i10) {
            super(pVar, new MpscLinkedQueue());
            AtomicLong atomicLong = new AtomicLong();
            this.V2 = atomicLong;
            this.f88679w3 = new AtomicBoolean();
            this.f88675b2 = oVar;
            this.f88676i2 = oVar2;
            this.f88677v2 = i10;
            this.f88678w2 = new io.reactivex.disposables.a();
            this.O2 = new ArrayList();
            atomicLong.lazySet(1);
        }

        public boolean a(p<? super j<T>> pVar, Object obj) {
            return false;
        }

        public void cancel() {
            if (this.f88679w3.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.f88681y2);
                if (this.V2.decrementAndGet() == 0) {
                    this.f88680x2.cancel();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void dispose() {
            this.f88678w2.dispose();
            DisposableHelper.dispose(this.f88681y2);
        }

        /* access modifiers changed from: package-private */
        public void m(a<T, V> aVar) {
            this.f88678w2.c(aVar);
            this.f90305v1.offer(new d(aVar.f88672c, null));
            if (g()) {
                n();
            }
        }

        /* access modifiers changed from: package-private */
        public void n() {
            MissingBackpressureException th2;
            n<U> nVar = this.f90305v1;
            p<? super V> pVar = this.f90304i1;
            List<UnicastProcessor<T>> list = this.O2;
            int i10 = 1;
            while (true) {
                boolean z10 = this.f90307y1;
                U poll = nVar.poll();
                boolean z11 = poll == null;
                if (z10 && z11) {
                    dispose();
                    Throwable th3 = this.V1;
                    if (th3 != null) {
                        for (UnicastProcessor<T> onError : list) {
                            onError.onError(th3);
                        }
                    } else {
                        for (UnicastProcessor<T> onComplete : list) {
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
                    UnicastProcessor<T> unicastProcessor = dVar.f88682a;
                    if (unicastProcessor != null) {
                        if (list.remove(unicastProcessor)) {
                            dVar.f88682a.onComplete();
                            if (this.V2.decrementAndGet() == 0) {
                                dispose();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f88679w3.get()) {
                        UnicastProcessor U8 = UnicastProcessor.U8(this.f88677v2);
                        long d10 = d();
                        if (d10 != 0) {
                            list.add(U8);
                            pVar.onNext(U8);
                            if (d10 != Long.MAX_VALUE) {
                                b(1);
                            }
                            try {
                                o oVar = (o) io.reactivex.internal.functions.a.g(this.f88676i2.apply(dVar.f88683b), "The publisher supplied is null");
                                a aVar = new a(this, U8);
                                if (this.f88678w2.b(aVar)) {
                                    this.V2.getAndIncrement();
                                    oVar.subscribe(aVar);
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                                cancel();
                            }
                        } else {
                            cancel();
                            th2 = new MissingBackpressureException("Could not deliver new window due to lack of requests");
                            pVar.onError(th2);
                        }
                    }
                } else {
                    for (UnicastProcessor<T> onNext : list) {
                        onNext.onNext(NotificationLite.getValue(poll));
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void o(Throwable th2) {
            this.f88680x2.cancel();
            this.f88678w2.dispose();
            DisposableHelper.dispose(this.f88681y2);
            this.f90304i1.onError(th2);
        }

        public void onComplete() {
            if (!this.f90307y1) {
                this.f90307y1 = true;
                if (g()) {
                    n();
                }
                if (this.V2.decrementAndGet() == 0) {
                    this.f88678w2.dispose();
                }
                this.f90304i1.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f90307y1) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.V1 = th2;
            this.f90307y1 = true;
            if (g()) {
                n();
            }
            if (this.V2.decrementAndGet() == 0) {
                this.f88678w2.dispose();
            }
            this.f90304i1.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f90307y1) {
                if (c()) {
                    for (UnicastProcessor<T> onNext : this.O2) {
                        onNext.onNext(t10);
                    }
                    if (f(-1) == 0) {
                        return;
                    }
                } else {
                    this.f90305v1.offer(NotificationLite.next(t10));
                    if (!g()) {
                        return;
                    }
                }
                n();
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88680x2, qVar)) {
                this.f88680x2 = qVar;
                this.f90304i1.onSubscribe(this);
                if (!this.f88679w3.get()) {
                    b bVar = new b(this);
                    if (androidx.camera.view.o.a(this.f88681y2, (Object) null, bVar)) {
                        qVar.request(Long.MAX_VALUE);
                        this.f88675b2.subscribe(bVar);
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void q(B b10) {
            this.f90305v1.offer(new d((UnicastProcessor) null, b10));
            if (g()) {
                n();
            }
        }

        public void request(long j10) {
            l(j10);
        }
    }

    static final class d<T, B> {

        /* renamed from: a  reason: collision with root package name */
        final UnicastProcessor<T> f88682a;

        /* renamed from: b  reason: collision with root package name */
        final B f88683b;

        d(UnicastProcessor<T> unicastProcessor, B b10) {
            this.f88682a = unicastProcessor;
            this.f88683b = b10;
        }
    }

    public j1(j<T> jVar, o<B> oVar, ol.o<? super B, ? extends o<V>> oVar2, int i10) {
        super(jVar);
        this.f88668c = oVar;
        this.f88669d = oVar2;
        this.f88670e = i10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super j<T>> pVar) {
        this.f88548b.k6(new c(new e(pVar), this.f88668c, this.f88669d, this.f88670e));
    }
}
