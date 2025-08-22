package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

public final class c0<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89521b;

    /* renamed from: c  reason: collision with root package name */
    final T f89522c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f89523d;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89524a;

        /* renamed from: b  reason: collision with root package name */
        final long f89525b;

        /* renamed from: c  reason: collision with root package name */
        final T f89526c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f89527d;

        /* renamed from: e  reason: collision with root package name */
        b f89528e;

        /* renamed from: f  reason: collision with root package name */
        long f89529f;

        /* renamed from: g  reason: collision with root package name */
        boolean f89530g;

        a(g0<? super T> g0Var, long j10, T t10, boolean z10) {
            this.f89524a = g0Var;
            this.f89525b = j10;
            this.f89526c = t10;
            this.f89527d = z10;
        }

        public void dispose() {
            this.f89528e.dispose();
        }

        public boolean isDisposed() {
            return this.f89528e.isDisposed();
        }

        public void onComplete() {
            if (!this.f89530g) {
                this.f89530g = true;
                T t10 = this.f89526c;
                if (t10 != null || !this.f89527d) {
                    if (t10 != null) {
                        this.f89524a.onNext(t10);
                    }
                    this.f89524a.onComplete();
                    return;
                }
                this.f89524a.onError(new NoSuchElementException());
            }
        }

        public void onError(Throwable th2) {
            if (this.f89530g) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89530g = true;
            this.f89524a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89530g) {
                long j10 = this.f89529f;
                if (j10 == this.f89525b) {
                    this.f89530g = true;
                    this.f89528e.dispose();
                    this.f89524a.onNext(t10);
                    this.f89524a.onComplete();
                    return;
                }
                this.f89529f = j10 + 1;
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89528e, bVar)) {
                this.f89528e = bVar;
                this.f89524a.onSubscribe(this);
            }
        }
    }

    public c0(e0<T> e0Var, long j10, T t10, boolean z10) {
        super(e0Var);
        this.f89521b = j10;
        this.f89522c = t10;
        this.f89523d = z10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89521b, this.f89522c, this.f89523d));
    }
}
