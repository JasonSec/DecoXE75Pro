package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

public final class k<T> implements g0<T>, b {

    /* renamed from: a  reason: collision with root package name */
    final g0<? super T> f90386a;

    /* renamed from: b  reason: collision with root package name */
    b f90387b;

    /* renamed from: c  reason: collision with root package name */
    boolean f90388c;

    public k(@NonNull g0<? super T> g0Var) {
        this.f90386a = g0Var;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f90386a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f90386a.onError(nullPointerException);
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            a.b(th3);
            io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th3));
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f90388c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f90386a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f90386a.onError(nullPointerException);
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            a.b(th3);
            io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th3));
        }
    }

    public void dispose() {
        this.f90387b.dispose();
    }

    public boolean isDisposed() {
        return this.f90387b.isDisposed();
    }

    public void onComplete() {
        if (!this.f90388c) {
            this.f90388c = true;
            if (this.f90387b == null) {
                a();
                return;
            }
            try {
                this.f90386a.onComplete();
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }
    }

    public void onError(@NonNull Throwable th2) {
        if (this.f90388c) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f90388c = true;
        if (this.f90387b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.f90386a.onSubscribe(EmptyDisposable.INSTANCE);
                try {
                    this.f90386a.onError(new CompositeException(th2, nullPointerException));
                } catch (Throwable th3) {
                    a.b(th3);
                    io.reactivex.plugins.a.Y(new CompositeException(th2, nullPointerException, th3));
                }
            } catch (Throwable th4) {
                a.b(th4);
                io.reactivex.plugins.a.Y(new CompositeException(th2, nullPointerException, th4));
            }
        } else {
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f90386a.onError(th2);
            } catch (Throwable th5) {
                a.b(th5);
                io.reactivex.plugins.a.Y(new CompositeException(th2, th5));
            }
        }
    }

    public void onNext(@NonNull T t10) {
        CompositeException compositeException;
        if (!this.f90388c) {
            if (this.f90387b == null) {
                b();
            } else if (t10 == null) {
                NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                try {
                    this.f90387b.dispose();
                    onError(nullPointerException);
                } catch (Throwable th2) {
                    a.b(th2);
                    compositeException = new CompositeException(nullPointerException, th2);
                    onError(compositeException);
                }
            } else {
                try {
                    this.f90386a.onNext(t10);
                } catch (Throwable th3) {
                    a.b(th3);
                    compositeException = new CompositeException(th, th3);
                    onError(compositeException);
                }
            }
        }
    }

    public void onSubscribe(@NonNull b bVar) {
        if (DisposableHelper.validate(this.f90387b, bVar)) {
            this.f90387b = bVar;
            try {
                this.f90386a.onSubscribe(this);
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(new CompositeException(th, th2));
            }
        }
    }
}
