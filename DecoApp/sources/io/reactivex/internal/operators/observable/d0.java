package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.z;
import pl.d;

public final class d0<T> extends q<T> implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89545a;

    /* renamed from: b  reason: collision with root package name */
    final long f89546b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89547a;

        /* renamed from: b  reason: collision with root package name */
        final long f89548b;

        /* renamed from: c  reason: collision with root package name */
        b f89549c;

        /* renamed from: d  reason: collision with root package name */
        long f89550d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89551e;

        a(t<? super T> tVar, long j10) {
            this.f89547a = tVar;
            this.f89548b = j10;
        }

        public void dispose() {
            this.f89549c.dispose();
        }

        public boolean isDisposed() {
            return this.f89549c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89551e) {
                this.f89551e = true;
                this.f89547a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89551e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89551e = true;
            this.f89547a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89551e) {
                long j10 = this.f89550d;
                if (j10 == this.f89548b) {
                    this.f89551e = true;
                    this.f89549c.dispose();
                    this.f89547a.onSuccess(t10);
                    return;
                }
                this.f89550d = j10 + 1;
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89549c, bVar)) {
                this.f89549c = bVar;
                this.f89547a.onSubscribe(this);
            }
        }
    }

    public d0(e0<T> e0Var, long j10) {
        this.f89545a = e0Var;
        this.f89546b = j10;
    }

    public z<T> b() {
        return io.reactivex.plugins.a.R(new c0(this.f89545a, this.f89546b, null, false));
    }

    public void s1(t<? super T> tVar) {
        this.f89545a.subscribe(new a(tVar, this.f89546b));
    }
}
