package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class SingleFlatMap<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90009a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends o0<? extends R>> f90010b;

    static final class SingleFlatMapCallback<T, R> extends AtomicReference<b> implements l0<T>, b {
        private static final long serialVersionUID = 3258103020495908596L;
        final l0<? super R> downstream;
        final o<? super T, ? extends o0<? extends R>> mapper;

        static final class a<R> implements l0<R> {

            /* renamed from: a  reason: collision with root package name */
            final AtomicReference<b> f90011a;

            /* renamed from: b  reason: collision with root package name */
            final l0<? super R> f90012b;

            a(AtomicReference<b> atomicReference, l0<? super R> l0Var) {
                this.f90011a = atomicReference;
                this.f90012b = l0Var;
            }

            public void onError(Throwable th2) {
                this.f90012b.onError(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.replace(this.f90011a, bVar);
            }

            public void onSuccess(R r10) {
                this.f90012b.onSuccess(r10);
            }
        }

        SingleFlatMapCallback(l0<? super R> l0Var, o<? super T, ? extends o0<? extends R>> oVar) {
            this.downstream = l0Var;
            this.mapper = oVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                o0 o0Var = (o0) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The single returned by the mapper is null");
                if (!isDisposed()) {
                    o0Var.a(new a(this, this.downstream));
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.downstream.onError(th2);
            }
        }
    }

    public SingleFlatMap(o0<? extends T> o0Var, o<? super T, ? extends o0<? extends R>> oVar) {
        this.f90010b = oVar;
        this.f90009a = o0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        this.f90009a.a(new SingleFlatMapCallback(l0Var, this.f90010b));
    }
}
