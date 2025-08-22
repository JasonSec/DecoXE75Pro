package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicInteger;

public final class n<T> extends i0<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90119a;

    /* renamed from: b  reason: collision with root package name */
    final o0<? extends T> f90120b;

    static class a<T> implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        final int f90121a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.disposables.a f90122b;

        /* renamed from: c  reason: collision with root package name */
        final Object[] f90123c;

        /* renamed from: d  reason: collision with root package name */
        final l0<? super Boolean> f90124d;

        /* renamed from: e  reason: collision with root package name */
        final AtomicInteger f90125e;

        a(int i10, io.reactivex.disposables.a aVar, Object[] objArr, l0<? super Boolean> l0Var, AtomicInteger atomicInteger) {
            this.f90121a = i10;
            this.f90122b = aVar;
            this.f90123c = objArr;
            this.f90124d = l0Var;
            this.f90125e = atomicInteger;
        }

        public void onError(Throwable th2) {
            int i10;
            do {
                i10 = this.f90125e.get();
                if (i10 >= 2) {
                    io.reactivex.plugins.a.Y(th2);
                    return;
                }
            } while (!this.f90125e.compareAndSet(i10, 2));
            this.f90122b.dispose();
            this.f90124d.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f90122b.b(bVar);
        }

        public void onSuccess(T t10) {
            this.f90123c[this.f90121a] = t10;
            if (this.f90125e.incrementAndGet() == 2) {
                l0<? super Boolean> l0Var = this.f90124d;
                Object[] objArr = this.f90123c;
                l0Var.onSuccess(Boolean.valueOf(io.reactivex.internal.functions.a.c(objArr[0], objArr[1])));
            }
        }
    }

    public n(o0<? extends T> o0Var, o0<? extends T> o0Var2) {
        this.f90119a = o0Var;
        this.f90120b = o0Var2;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        AtomicInteger atomicInteger = new AtomicInteger();
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        l0Var.onSubscribe(aVar);
        io.reactivex.disposables.a aVar2 = aVar;
        Object[] objArr = {null, null};
        l0<? super Boolean> l0Var2 = l0Var;
        AtomicInteger atomicInteger2 = atomicInteger;
        this.f90119a.a(new a(0, aVar2, objArr, l0Var2, atomicInteger2));
        this.f90120b.a(new a(1, aVar2, objArr, l0Var2, atomicInteger2));
    }
}
