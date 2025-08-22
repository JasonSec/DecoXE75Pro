package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.z;
import java.util.NoSuchElementException;
import pl.d;

public final class e0<T> extends i0<T> implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    final io.reactivex.e0<T> f89557a;

    /* renamed from: b  reason: collision with root package name */
    final long f89558b;

    /* renamed from: c  reason: collision with root package name */
    final T f89559c;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f89560a;

        /* renamed from: b  reason: collision with root package name */
        final long f89561b;

        /* renamed from: c  reason: collision with root package name */
        final T f89562c;

        /* renamed from: d  reason: collision with root package name */
        b f89563d;

        /* renamed from: e  reason: collision with root package name */
        long f89564e;

        /* renamed from: f  reason: collision with root package name */
        boolean f89565f;

        a(l0<? super T> l0Var, long j10, T t10) {
            this.f89560a = l0Var;
            this.f89561b = j10;
            this.f89562c = t10;
        }

        public void dispose() {
            this.f89563d.dispose();
        }

        public boolean isDisposed() {
            return this.f89563d.isDisposed();
        }

        public void onComplete() {
            if (!this.f89565f) {
                this.f89565f = true;
                T t10 = this.f89562c;
                if (t10 != null) {
                    this.f89560a.onSuccess(t10);
                } else {
                    this.f89560a.onError(new NoSuchElementException());
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f89565f) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89565f = true;
            this.f89560a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89565f) {
                long j10 = this.f89564e;
                if (j10 == this.f89561b) {
                    this.f89565f = true;
                    this.f89563d.dispose();
                    this.f89560a.onSuccess(t10);
                    return;
                }
                this.f89564e = j10 + 1;
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89563d, bVar)) {
                this.f89563d = bVar;
                this.f89560a.onSubscribe(this);
            }
        }
    }

    public e0(io.reactivex.e0<T> e0Var, long j10, T t10) {
        this.f89557a = e0Var;
        this.f89558b = j10;
        this.f89559c = t10;
    }

    public z<T> b() {
        return io.reactivex.plugins.a.R(new c0(this.f89557a, this.f89558b, this.f89559c, true));
    }

    public void b1(l0<? super T> l0Var) {
        this.f89557a.subscribe(new a(l0Var, this.f89558b, this.f89559c));
    }
}
