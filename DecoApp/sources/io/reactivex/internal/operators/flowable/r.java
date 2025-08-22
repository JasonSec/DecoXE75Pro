package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.y;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class r<T, R> extends a<T, R> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends y<R>> f88809c;

    static final class a<T, R> implements io.reactivex.o<T>, q {

        /* renamed from: a  reason: collision with root package name */
        final p<? super R> f88810a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends y<R>> f88811b;

        /* renamed from: c  reason: collision with root package name */
        boolean f88812c;

        /* renamed from: d  reason: collision with root package name */
        q f88813d;

        a(p<? super R> pVar, o<? super T, ? extends y<R>> oVar) {
            this.f88810a = pVar;
            this.f88811b = oVar;
        }

        public void cancel() {
            this.f88813d.cancel();
        }

        public void onComplete() {
            if (!this.f88812c) {
                this.f88812c = true;
                this.f88810a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88812c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f88812c = true;
            this.f88810a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f88812c) {
                try {
                    y yVar = (y) io.reactivex.internal.functions.a.g(this.f88811b.apply(t10), "The selector returned a null Notification");
                    if (yVar.g()) {
                        this.f88813d.cancel();
                        onError(yVar.d());
                    } else if (yVar.f()) {
                        this.f88813d.cancel();
                        onComplete();
                    } else {
                        this.f88810a.onNext(yVar.e());
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88813d.cancel();
                    onError(th2);
                }
            } else if (t10 instanceof y) {
                y yVar2 = (y) t10;
                if (yVar2.g()) {
                    io.reactivex.plugins.a.Y(yVar2.d());
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.f88813d, qVar)) {
                this.f88813d = qVar;
                this.f88810a.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.f88813d.request(j10);
        }
    }

    public r(j<T> jVar, o<? super T, ? extends y<R>> oVar) {
        super(jVar);
        this.f88809c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f88548b.k6(new a(pVar, this.f88809c));
    }
}
