package io.reactivex.internal.operators.flowable;

import io.reactivex.h0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.subscribers.e;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.p;

public final class q<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88792c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88793d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f88794e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f88795f;

    static final class a<T> implements o<T>, org.reactivestreams.q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88796a;

        /* renamed from: b  reason: collision with root package name */
        final long f88797b;

        /* renamed from: c  reason: collision with root package name */
        final TimeUnit f88798c;

        /* renamed from: d  reason: collision with root package name */
        final h0.c f88799d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f88800e;

        /* renamed from: f  reason: collision with root package name */
        org.reactivestreams.q f88801f;

        /* renamed from: io.reactivex.internal.operators.flowable.q$a$a  reason: collision with other inner class name */
        final class C0550a implements Runnable {
            C0550a() {
            }

            public void run() {
                try {
                    a.this.f88796a.onComplete();
                } finally {
                    a.this.f88799d.dispose();
                }
            }
        }

        final class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final Throwable f88803a;

            b(Throwable th2) {
                this.f88803a = th2;
            }

            public void run() {
                try {
                    a.this.f88796a.onError(this.f88803a);
                } finally {
                    a.this.f88799d.dispose();
                }
            }
        }

        final class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final T f88805a;

            c(T t10) {
                this.f88805a = t10;
            }

            public void run() {
                a.this.f88796a.onNext(this.f88805a);
            }
        }

        a(p<? super T> pVar, long j10, TimeUnit timeUnit, h0.c cVar, boolean z10) {
            this.f88796a = pVar;
            this.f88797b = j10;
            this.f88798c = timeUnit;
            this.f88799d = cVar;
            this.f88800e = z10;
        }

        public void cancel() {
            this.f88801f.cancel();
            this.f88799d.dispose();
        }

        public void onComplete() {
            this.f88799d.schedule(new C0550a(), this.f88797b, this.f88798c);
        }

        public void onError(Throwable th2) {
            this.f88799d.schedule(new b(th2), this.f88800e ? this.f88797b : 0, this.f88798c);
        }

        public void onNext(T t10) {
            this.f88799d.schedule(new c(t10), this.f88797b, this.f88798c);
        }

        public void onSubscribe(org.reactivestreams.q qVar) {
            if (SubscriptionHelper.validate(this.f88801f, qVar)) {
                this.f88801f = qVar;
                this.f88796a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88801f.request(j10);
        }
    }

    public q(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        super(jVar);
        this.f88792c = j10;
        this.f88793d = timeUnit;
        this.f88794e = h0Var;
        this.f88795f = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(this.f88795f ? pVar : new e(pVar), this.f88792c, this.f88793d, this.f88794e.createWorker(), this.f88795f));
    }
}
