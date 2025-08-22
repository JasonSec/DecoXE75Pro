package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

public final class q1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89736b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89737a;

        /* renamed from: b  reason: collision with root package name */
        boolean f89738b;

        /* renamed from: c  reason: collision with root package name */
        b f89739c;

        /* renamed from: d  reason: collision with root package name */
        long f89740d;

        a(g0<? super T> g0Var, long j10) {
            this.f89737a = g0Var;
            this.f89740d = j10;
        }

        public void dispose() {
            this.f89739c.dispose();
        }

        public boolean isDisposed() {
            return this.f89739c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89738b) {
                this.f89738b = true;
                this.f89739c.dispose();
                this.f89737a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89738b) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89738b = true;
            this.f89739c.dispose();
            this.f89737a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89738b) {
                long j10 = this.f89740d;
                long j11 = j10 - 1;
                this.f89740d = j11;
                if (j10 > 0) {
                    boolean z10 = j11 == 0;
                    this.f89737a.onNext(t10);
                    if (z10) {
                        onComplete();
                    }
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89739c, bVar)) {
                this.f89739c = bVar;
                if (this.f89740d == 0) {
                    this.f89738b = true;
                    bVar.dispose();
                    EmptyDisposable.complete((g0<?>) this.f89737a);
                    return;
                }
                this.f89737a.onSubscribe(this);
            }
        }
    }

    public q1(e0<T> e0Var, long j10) {
        super(e0Var);
        this.f89736b = j10;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89736b));
    }
}
