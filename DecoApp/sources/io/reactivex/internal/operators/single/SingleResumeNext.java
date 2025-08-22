package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class SingleResumeNext<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90031a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super Throwable, ? extends o0<? extends T>> f90032b;

    static final class ResumeMainSingleObserver<T> extends AtomicReference<b> implements l0<T>, b {
        private static final long serialVersionUID = -5314538511045349925L;
        final l0<? super T> downstream;
        final o<? super Throwable, ? extends o0<? extends T>> nextFunction;

        ResumeMainSingleObserver(l0<? super T> l0Var, o<? super Throwable, ? extends o0<? extends T>> oVar) {
            this.downstream = l0Var;
            this.nextFunction = oVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onError(Throwable th2) {
            try {
                ((o0) a.g(this.nextFunction.apply(th2), "The nextFunction returned a null SingleSource.")).a(new io.reactivex.internal.observers.o(this, this.downstream));
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
        }
    }

    public SingleResumeNext(o0<? extends T> o0Var, o<? super Throwable, ? extends o0<? extends T>> oVar) {
        this.f90031a = o0Var;
        this.f90032b = oVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90031a.a(new ResumeMainSingleObserver(l0Var, this.f90032b));
    }
}
