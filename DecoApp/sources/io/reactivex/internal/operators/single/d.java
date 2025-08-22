package io.reactivex.internal.operators.single;

import io.reactivex.h0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.TimeUnit;

public final class d<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90068a;

    /* renamed from: b  reason: collision with root package name */
    final long f90069b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f90070c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f90071d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f90072e;

    final class a implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        private final SequentialDisposable f90073a;

        /* renamed from: b  reason: collision with root package name */
        final l0<? super T> f90074b;

        /* renamed from: io.reactivex.internal.operators.single.d$a$a  reason: collision with other inner class name */
        final class C0560a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final Throwable f90076a;

            C0560a(Throwable th2) {
                this.f90076a = th2;
            }

            public void run() {
                a.this.f90074b.onError(this.f90076a);
            }
        }

        final class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final T f90078a;

            b(T t10) {
                this.f90078a = t10;
            }

            public void run() {
                a.this.f90074b.onSuccess(this.f90078a);
            }
        }

        a(SequentialDisposable sequentialDisposable, l0<? super T> l0Var) {
            this.f90073a = sequentialDisposable;
            this.f90074b = l0Var;
        }

        public void onError(Throwable th2) {
            SequentialDisposable sequentialDisposable = this.f90073a;
            h0 h0Var = d.this.f90071d;
            C0560a aVar = new C0560a(th2);
            d dVar = d.this;
            sequentialDisposable.replace(h0Var.scheduleDirect(aVar, dVar.f90072e ? dVar.f90069b : 0, dVar.f90070c));
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f90073a.replace(bVar);
        }

        public void onSuccess(T t10) {
            SequentialDisposable sequentialDisposable = this.f90073a;
            h0 h0Var = d.this.f90071d;
            b bVar = new b(t10);
            d dVar = d.this;
            sequentialDisposable.replace(h0Var.scheduleDirect(bVar, dVar.f90069b, dVar.f90070c));
        }
    }

    public d(o0<? extends T> o0Var, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        this.f90068a = o0Var;
        this.f90069b = j10;
        this.f90070c = timeUnit;
        this.f90071d = h0Var;
        this.f90072e = z10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        l0Var.onSubscribe(sequentialDisposable);
        this.f90068a.a(new a(sequentialDisposable, l0Var));
    }
}
