package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.o;
import ol.g;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class i<T> extends io.reactivex.parallel.a<T> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.parallel.a<T> f89976a;

    /* renamed from: b  reason: collision with root package name */
    final g<? super T> f89977b;

    /* renamed from: c  reason: collision with root package name */
    final g<? super T> f89978c;

    /* renamed from: d  reason: collision with root package name */
    final g<? super Throwable> f89979d;

    /* renamed from: e  reason: collision with root package name */
    final ol.a f89980e;

    /* renamed from: f  reason: collision with root package name */
    final ol.a f89981f;

    /* renamed from: g  reason: collision with root package name */
    final g<? super q> f89982g;

    /* renamed from: h  reason: collision with root package name */
    final ol.q f89983h;

    /* renamed from: i  reason: collision with root package name */
    final ol.a f89984i;

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f89985a;

        /* renamed from: b  reason: collision with root package name */
        final i<T> f89986b;

        /* renamed from: c  reason: collision with root package name */
        q f89987c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89988d;

        a(p<? super T> pVar, i<T> iVar) {
            this.f89985a = pVar;
            this.f89986b = iVar;
        }

        public void cancel() {
            try {
                this.f89986b.f89984i.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
            this.f89987c.cancel();
        }

        public void onComplete() {
            if (!this.f89988d) {
                this.f89988d = true;
                try {
                    this.f89986b.f89980e.run();
                    this.f89985a.onComplete();
                    try {
                        this.f89986b.f89981f.run();
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        io.reactivex.plugins.a.Y(th2);
                    }
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    this.f89985a.onError(th3);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f89988d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89988d = true;
            try {
                this.f89986b.f89979d.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f89985a.onError(th2);
            try {
                this.f89986b.f89981f.run();
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                io.reactivex.plugins.a.Y(th4);
            }
        }

        public void onNext(T t10) {
            if (!this.f89988d) {
                try {
                    this.f89986b.f89977b.accept(t10);
                    this.f89985a.onNext(t10);
                    try {
                        this.f89986b.f89978c.accept(t10);
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        onError(th2);
                    }
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    onError(th3);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f89987c, qVar)) {
                this.f89987c = qVar;
                try {
                    this.f89986b.f89982g.accept(qVar);
                    this.f89985a.onSubscribe(this);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    qVar.cancel();
                    this.f89985a.onSubscribe(EmptySubscription.INSTANCE);
                    onError(th2);
                }
            }
        }

        public void request(long j10) {
            try {
                this.f89986b.f89983h.a(j10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
            this.f89987c.request(j10);
        }
    }

    public i(io.reactivex.parallel.a<T> aVar, g<? super T> gVar, g<? super T> gVar2, g<? super Throwable> gVar3, ol.a aVar2, ol.a aVar3, g<? super q> gVar4, ol.q qVar, ol.a aVar4) {
        this.f89976a = aVar;
        this.f89977b = (g) io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        this.f89978c = (g) io.reactivex.internal.functions.a.g(gVar2, "onAfterNext is null");
        this.f89979d = (g) io.reactivex.internal.functions.a.g(gVar3, "onError is null");
        this.f89980e = (ol.a) io.reactivex.internal.functions.a.g(aVar2, "onComplete is null");
        this.f89981f = (ol.a) io.reactivex.internal.functions.a.g(aVar3, "onAfterTerminated is null");
        this.f89982g = (g) io.reactivex.internal.functions.a.g(gVar4, "onSubscribe is null");
        this.f89983h = (ol.q) io.reactivex.internal.functions.a.g(qVar, "onRequest is null");
        this.f89984i = (ol.a) io.reactivex.internal.functions.a.g(aVar4, "onCancel is null");
    }

    public int F() {
        return this.f89976a.F();
    }

    public void Q(p<? super T>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            for (int i10 = 0; i10 < length; i10++) {
                pVarArr2[i10] = new a(pVarArr[i10], this);
            }
            this.f89976a.Q(pVarArr2);
        }
    }
}
