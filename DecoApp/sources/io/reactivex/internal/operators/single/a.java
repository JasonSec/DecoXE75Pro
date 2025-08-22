package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicBoolean;

public final class a<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    private final o0<? extends T>[] f90056a;

    /* renamed from: b  reason: collision with root package name */
    private final Iterable<? extends o0<? extends T>> f90057b;

    /* renamed from: io.reactivex.internal.operators.single.a$a  reason: collision with other inner class name */
    static final class C0559a<T> implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        final io.reactivex.disposables.a f90058a;

        /* renamed from: b  reason: collision with root package name */
        final l0<? super T> f90059b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicBoolean f90060c;

        /* renamed from: d  reason: collision with root package name */
        b f90061d;

        C0559a(l0<? super T> l0Var, io.reactivex.disposables.a aVar, AtomicBoolean atomicBoolean) {
            this.f90059b = l0Var;
            this.f90058a = aVar;
            this.f90060c = atomicBoolean;
        }

        public void onError(Throwable th2) {
            if (this.f90060c.compareAndSet(false, true)) {
                this.f90058a.c(this.f90061d);
                this.f90058a.dispose();
                this.f90059b.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onSubscribe(b bVar) {
            this.f90061d = bVar;
            this.f90058a.b(bVar);
        }

        public void onSuccess(T t10) {
            if (this.f90060c.compareAndSet(false, true)) {
                this.f90058a.c(this.f90061d);
                this.f90058a.dispose();
                this.f90059b.onSuccess(t10);
            }
        }
    }

    public a(o0<? extends T>[] o0VarArr, Iterable<? extends o0<? extends T>> iterable) {
        this.f90056a = o0VarArr;
        this.f90057b = iterable;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        int i10;
        o0<? extends T>[] o0VarArr = this.f90056a;
        if (o0VarArr == null) {
            o0VarArr = new o0[8];
            try {
                i10 = 0;
                for (o0<? extends T> o0Var : this.f90057b) {
                    if (o0Var == null) {
                        EmptyDisposable.error((Throwable) new NullPointerException("One of the sources is null"), (l0<?>) l0Var);
                        return;
                    }
                    if (i10 == o0VarArr.length) {
                        o0<? extends T>[] o0VarArr2 = new o0[((i10 >> 2) + i10)];
                        System.arraycopy(o0VarArr, 0, o0VarArr2, 0, i10);
                        o0VarArr = o0VarArr2;
                    }
                    int i11 = i10 + 1;
                    o0VarArr[i10] = o0Var;
                    i10 = i11;
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptyDisposable.error(th2, (l0<?>) l0Var);
                return;
            }
        } else {
            i10 = o0VarArr.length;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        l0Var.onSubscribe(aVar);
        int i12 = 0;
        while (i12 < i10) {
            o0<? extends T> o0Var2 = o0VarArr[i12];
            if (!aVar.isDisposed()) {
                if (o0Var2 == null) {
                    aVar.dispose();
                    NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        l0Var.onError(nullPointerException);
                        return;
                    } else {
                        io.reactivex.plugins.a.Y(nullPointerException);
                        return;
                    }
                } else {
                    o0Var2.a(new C0559a(l0Var, aVar, atomicBoolean));
                    i12++;
                }
            } else {
                return;
            }
        }
    }
}
