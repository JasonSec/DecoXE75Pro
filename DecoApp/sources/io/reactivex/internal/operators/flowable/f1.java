package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import ol.r;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class f1<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final r<? super T> f88617c;

    static final class a<T> implements o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88618a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f88619b;

        /* renamed from: c  reason: collision with root package name */
        q f88620c;

        /* renamed from: d  reason: collision with root package name */
        boolean f88621d;

        a(p<? super T> pVar, r<? super T> rVar) {
            this.f88618a = pVar;
            this.f88619b = rVar;
        }

        public void cancel() {
            this.f88620c.cancel();
        }

        public void onComplete() {
            if (!this.f88621d) {
                this.f88621d = true;
                this.f88618a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (!this.f88621d) {
                this.f88621d = true;
                this.f88618a.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            if (!this.f88621d) {
                this.f88618a.onNext(t10);
                try {
                    if (this.f88619b.test(t10)) {
                        this.f88621d = true;
                        this.f88620c.cancel();
                        this.f88618a.onComplete();
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88620c.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88620c, qVar)) {
                this.f88620c = qVar;
                this.f88618a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88620c.request(j10);
        }
    }

    public f1(j<T> jVar, r<? super T> rVar) {
        super(jVar);
        this.f88617c = rVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new a(pVar, this.f88617c));
    }
}
