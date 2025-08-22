package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.operators.maybe.c0;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class MaybeZipArray<T, R> extends q<R> {

    /* renamed from: a  reason: collision with root package name */
    final w<? extends T>[] f88984a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super Object[], ? extends R> f88985b;

    static final class ZipCoordinator<T, R> extends AtomicInteger implements b {
        private static final long serialVersionUID = -5556924161382950569L;
        final t<? super R> downstream;
        final ZipMaybeObserver<T>[] observers;
        final Object[] values;
        final o<? super Object[], ? extends R> zipper;

        ZipCoordinator(t<? super R> tVar, int i10, o<? super Object[], ? extends R> oVar) {
            super(i10);
            this.downstream = tVar;
            this.zipper = oVar;
            ZipMaybeObserver<T>[] zipMaybeObserverArr = new ZipMaybeObserver[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                zipMaybeObserverArr[i11] = new ZipMaybeObserver<>(this, i11);
            }
            this.observers = zipMaybeObserverArr;
            this.values = new Object[i10];
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            ZipMaybeObserver<T>[] zipMaybeObserverArr = this.observers;
            int length = zipMaybeObserverArr.length;
            for (int i11 = 0; i11 < i10; i11++) {
                zipMaybeObserverArr[i11].a();
            }
            while (true) {
                i10++;
                if (i10 < length) {
                    zipMaybeObserverArr[i10].a();
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(int i10) {
            if (getAndSet(0) > 0) {
                a(i10);
                this.downstream.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void c(Throwable th2, int i10) {
            if (getAndSet(0) > 0) {
                a(i10);
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        /* access modifiers changed from: package-private */
        public void d(T t10, int i10) {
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
                for (ZipMaybeObserver<T> a10 : this.observers) {
                    a10.a();
                }
            }
        }

        public boolean isDisposed() {
            return get() <= 0;
        }
    }

    static final class ZipMaybeObserver<T> extends AtomicReference<b> implements t<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        final int index;
        final ZipCoordinator<T, ?> parent;

        ZipMaybeObserver(ZipCoordinator<T, ?> zipCoordinator, int i10) {
            this.parent = zipCoordinator;
            this.index = i10;
        }

        public void a() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            this.parent.b(this.index);
        }

        public void onError(Throwable th2) {
            this.parent.c(th2, this.index);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void onSuccess(T t10) {
            this.parent.d(t10, this.index);
        }
    }

    final class a implements o<T, R> {
        a() {
        }

        public R apply(T t10) throws Exception {
            return io.reactivex.internal.functions.a.g(MaybeZipArray.this.f88985b.apply(new Object[]{t10}), "The zipper returned a null value");
        }
    }

    public MaybeZipArray(w<? extends T>[] wVarArr, o<? super Object[], ? extends R> oVar) {
        this.f88984a = wVarArr;
        this.f88985b = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super R> tVar) {
        w<? extends T>[] wVarArr = this.f88984a;
        int length = wVarArr.length;
        int i10 = 0;
        if (length == 1) {
            wVarArr[0].a(new c0.a(tVar, new a()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(tVar, length, this.f88985b);
        tVar.onSubscribe(zipCoordinator);
        while (i10 < length && !zipCoordinator.isDisposed()) {
            w<? extends T> wVar = wVarArr[i10];
            if (wVar == null) {
                zipCoordinator.c(new NullPointerException("One of the sources is null"), i10);
                return;
            } else {
                wVar.a(zipCoordinator.observers[i10]);
                i10++;
            }
        }
    }
}
