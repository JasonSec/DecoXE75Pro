package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.z;
import ol.r;
import pl.d;

public final class f<T> extends i0<Boolean> implements d<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89573a;

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89574b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super Boolean> f89575a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89576b;

        /* renamed from: c  reason: collision with root package name */
        b f89577c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89578d;

        a(l0<? super Boolean> l0Var, r<? super T> rVar) {
            this.f89575a = l0Var;
            this.f89576b = rVar;
        }

        public void dispose() {
            this.f89577c.dispose();
        }

        public boolean isDisposed() {
            return this.f89577c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89578d) {
                this.f89578d = true;
                this.f89575a.onSuccess(Boolean.TRUE);
            }
        }

        public void onError(Throwable th2) {
            if (this.f89578d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89578d = true;
            this.f89575a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89578d) {
                try {
                    if (!this.f89576b.test(t10)) {
                        this.f89578d = true;
                        this.f89577c.dispose();
                        this.f89575a.onSuccess(Boolean.FALSE);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89577c.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89577c, bVar)) {
                this.f89577c = bVar;
                this.f89575a.onSubscribe(this);
            }
        }
    }

    public f(e0<T> e0Var, r<? super T> rVar) {
        this.f89573a = e0Var;
        this.f89574b = rVar;
    }

    public z<Boolean> b() {
        return io.reactivex.plugins.a.R(new e(this.f89573a, this.f89574b));
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        this.f89573a.subscribe(new a(l0Var, this.f89574b));
    }
}
