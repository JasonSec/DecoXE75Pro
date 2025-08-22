package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.operators.single.v;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class SingleZipArray<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T>[] f90053a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super Object[], ? extends R> f90054b;

    static final class ZipCoordinator<T, R> extends AtomicInteger implements b {
        private static final long serialVersionUID = -5556924161382950569L;
        final l0<? super R> downstream;
        final ZipSingleObserver<T>[] observers;
        final Object[] values;
        final o<? super Object[], ? extends R> zipper;

        ZipCoordinator(l0<? super R> l0Var, int i10, o<? super Object[], ? extends R> oVar) {
            super(i10);
            this.downstream = l0Var;
            this.zipper = oVar;
            ZipSingleObserver<T>[] zipSingleObserverArr = new ZipSingleObserver[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                zipSingleObserverArr[i11] = new ZipSingleObserver<>(this, i11);
            }
            this.observers = zipSingleObserverArr;
            this.values = new Object[i10];
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            ZipSingleObserver<T>[] zipSingleObserverArr = this.observers;
            int length = zipSingleObserverArr.length;
            for (int i11 = 0; i11 < i10; i11++) {
                zipSingleObserverArr[i11].a();
            }
            while (true) {
                i10++;
                if (i10 < length) {
                    zipSingleObserverArr[i10].a();
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(Throwable th2, int i10) {
            if (getAndSet(0) > 0) {
                a(i10);
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void c(T t10, int i10) {
            this.values[i10] = t10;
            if (decrementAndGet() == 0) {
                try {
                    this.downstream.onSuccess(io.reactivex.internal.functions.a.g(this.zipper.apply(this.values), "The zipper returned a null value"));
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.downstream.onError(th2);
                }
            }
        }

        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipSingleObserver<T> a10 : this.observers) {
                    a10.a();
                }
            }
        }

        public boolean isDisposed() {
            return get() <= 0;
        }
    }

    static final class ZipSingleObserver<T> extends AtomicReference<b> implements l0<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        final int index;
        final ZipCoordinator<T, ?> parent;

        ZipSingleObserver(ZipCoordinator<T, ?> zipCoordinator, int i10) {
            this.parent = zipCoordinator;
            this.index = i10;
        }

        public void a() {
            DisposableHelper.dispose(this);
        }

        public void onError(Throwable th2) {
            this.parent.b(th2, this.index);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void onSuccess(T t10) {
            this.parent.c(t10, this.index);
        }
    }

    final class a implements o<T, R> {
        a() {
        }

        public R apply(T t10) throws Exception {
            return io.reactivex.internal.functions.a.g(SingleZipArray.this.f90054b.apply(new Object[]{t10}), "The zipper returned a null value");
        }
    }

    public SingleZipArray(o0<? extends T>[] o0VarArr, o<? super Object[], ? extends R> oVar) {
        this.f90053a = o0VarArr;
        this.f90054b = oVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        o0<? extends T>[] o0VarArr = this.f90053a;
        int length = o0VarArr.length;
        int i10 = 0;
        if (length == 1) {
            o0VarArr[0].a(new v.a(l0Var, new a()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(l0Var, length, this.f90054b);
        l0Var.onSubscribe(zipCoordinator);
        while (i10 < length && !zipCoordinator.isDisposed()) {
            o0<? extends T> o0Var = o0VarArr[i10];
            if (o0Var == null) {
                zipCoordinator.b(new NullPointerException("One of the sources is null"), i10);
                return;
            } else {
                o0Var.a(zipCoordinator.observers[i10]);
                i10++;
            }
        }
    }
}
