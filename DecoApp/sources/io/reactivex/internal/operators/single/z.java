package io.reactivex.internal.operators.single;

import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.internal.operators.single.v;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.Arrays;
import java.util.NoSuchElementException;
import ol.o;

public final class z<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final Iterable<? extends o0<? extends T>> f90152a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super Object[], ? extends R> f90153b;

    final class a implements o<T, R> {
        a() {
        }

        public R apply(T t10) throws Exception {
            return io.reactivex.internal.functions.a.g(z.this.f90153b.apply(new Object[]{t10}), "The zipper returned a null value");
        }
    }

    public z(Iterable<? extends o0<? extends T>> iterable, o<? super Object[], ? extends R> oVar) {
        this.f90152a = iterable;
        this.f90153b = oVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        o0[] o0VarArr = new o0[8];
        try {
            int i10 = 0;
            for (o0 o0Var : this.f90152a) {
                if (o0Var == null) {
                    EmptyDisposable.error((Throwable) new NullPointerException("One of the sources is null"), (l0<?>) l0Var);
                    return;
                }
                if (i10 == o0VarArr.length) {
                    o0VarArr = (o0[]) Arrays.copyOf(o0VarArr, (i10 >> 2) + i10);
                }
                int i11 = i10 + 1;
                o0VarArr[i10] = o0Var;
                i10 = i11;
            }
            if (i10 == 0) {
                EmptyDisposable.error((Throwable) new NoSuchElementException(), (l0<?>) l0Var);
            } else if (i10 == 1) {
                o0VarArr[0].a(new v.a(l0Var, new a()));
            } else {
                SingleZipArray.ZipCoordinator zipCoordinator = new SingleZipArray.ZipCoordinator(l0Var, i10, this.f90153b);
                l0Var.onSubscribe(zipCoordinator);
                for (int i12 = 0; i12 < i10 && !zipCoordinator.isDisposed(); i12++) {
                    o0VarArr[i12].a(zipCoordinator.observers[i12]);
                }
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }
}
