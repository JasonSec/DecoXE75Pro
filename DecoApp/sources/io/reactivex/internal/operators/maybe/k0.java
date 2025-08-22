package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import io.reactivex.internal.operators.maybe.c0;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.Arrays;
import ol.o;

public final class k0<T, R> extends q<R> {

    /* renamed from: a  reason: collision with root package name */
    final Iterable<? extends w<? extends T>> f89049a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super Object[], ? extends R> f89050b;

    final class a implements o<T, R> {
        a() {
        }

        public R apply(T t10) throws Exception {
            return io.reactivex.internal.functions.a.g(k0.this.f89050b.apply(new Object[]{t10}), "The zipper returned a null value");
        }
    }

    public k0(Iterable<? extends w<? extends T>> iterable, o<? super Object[], ? extends R> oVar) {
        this.f89049a = iterable;
        this.f89050b = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super R> tVar) {
        w[] wVarArr = new w[8];
        try {
            int i10 = 0;
            for (w wVar : this.f89049a) {
                if (wVar == null) {
                    EmptyDisposable.error((Throwable) new NullPointerException("One of the sources is null"), (t<?>) tVar);
                    return;
                }
                if (i10 == wVarArr.length) {
                    wVarArr = (w[]) Arrays.copyOf(wVarArr, (i10 >> 2) + i10);
                }
                int i11 = i10 + 1;
                wVarArr[i10] = wVar;
                i10 = i11;
            }
            if (i10 == 0) {
                EmptyDisposable.complete((t<?>) tVar);
            } else if (i10 == 1) {
                wVarArr[0].a(new c0.a(tVar, new a()));
            } else {
                MaybeZipArray.ZipCoordinator zipCoordinator = new MaybeZipArray.ZipCoordinator(tVar, i10, this.f89050b);
                tVar.onSubscribe(zipCoordinator);
                for (int i12 = 0; i12 < i10 && !zipCoordinator.isDisposed(); i12++) {
                    wVarArr[i12].a(zipCoordinator.observers[i12]);
                }
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (t<?>) tVar);
        }
    }
}
