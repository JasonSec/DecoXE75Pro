package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.g;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import ol.o;

public final class ObservableWithLatestFromMany<T, R> extends a<T, R> {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    final e0<?>[] f89475b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    final Iterable<? extends e0<?>> f89476c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final o<? super Object[], R> f89477d;

    static final class WithLatestFromObserver<T, R> extends AtomicInteger implements g0<T>, b {
        private static final long serialVersionUID = 1577321883966341961L;
        final o<? super Object[], R> combiner;
        volatile boolean done;
        final g0<? super R> downstream;
        final AtomicThrowable error;
        final WithLatestInnerObserver[] observers;
        final AtomicReference<b> upstream;
        final AtomicReferenceArray<Object> values;

        WithLatestFromObserver(g0<? super R> g0Var, o<? super Object[], R> oVar, int i10) {
            this.downstream = g0Var;
            this.combiner = oVar;
            WithLatestInnerObserver[] withLatestInnerObserverArr = new WithLatestInnerObserver[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                withLatestInnerObserverArr[i11] = new WithLatestInnerObserver(this, i11);
            }
            this.observers = withLatestInnerObserverArr;
            this.values = new AtomicReferenceArray<>(i10);
            this.upstream = new AtomicReference<>();
            this.error = new AtomicThrowable();
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.observers;
            for (int i11 = 0; i11 < withLatestInnerObserverArr.length; i11++) {
                if (i11 != i10) {
                    withLatestInnerObserverArr[i11].a();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(int i10, boolean z10) {
            if (!z10) {
                this.done = true;
                a(i10);
                g.a(this.downstream, this, this.error);
            }
        }

        /* access modifiers changed from: package-private */
        public void c(int i10, Throwable th2) {
            this.done = true;
            DisposableHelper.dispose(this.upstream);
            a(i10);
            g.c(this.downstream, th2, this, this.error);
        }

        /* access modifiers changed from: package-private */
        public void d(int i10, Object obj) {
            this.values.set(i10, obj);
        }

        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            for (WithLatestInnerObserver a10 : this.observers) {
                a10.a();
            }
        }

        /* access modifiers changed from: package-private */
        public void e(e0<?>[] e0VarArr, int i10) {
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.observers;
            AtomicReference<b> atomicReference = this.upstream;
            for (int i11 = 0; i11 < i10 && !DisposableHelper.isDisposed(atomicReference.get()) && !this.done; i11++) {
                e0VarArr[i11].subscribe(withLatestInnerObserverArr[i11]);
            }
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                a(-1);
                g.a(this.downstream, this, this.error);
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.done = true;
            a(-1);
            g.c(this.downstream, th2, this, this.error);
        }

        public void onNext(T t10) {
            if (!this.done) {
                AtomicReferenceArray<Object> atomicReferenceArray = this.values;
                int length = atomicReferenceArray.length();
                Object[] objArr = new Object[(length + 1)];
                int i10 = 0;
                objArr[0] = t10;
                while (i10 < length) {
                    Object obj = atomicReferenceArray.get(i10);
                    if (obj != null) {
                        i10++;
                        objArr[i10] = obj;
                    } else {
                        return;
                    }
                }
                try {
                    g.e(this.downstream, io.reactivex.internal.functions.a.g(this.combiner.apply(objArr), "combiner returned a null value"), this, this.error);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }
    }

    static final class WithLatestInnerObserver extends AtomicReference<b> implements g0<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        boolean hasValue;
        final int index;
        final WithLatestFromObserver<?, ?> parent;

        WithLatestInnerObserver(WithLatestFromObserver<?, ?> withLatestFromObserver, int i10) {
            this.parent = withLatestFromObserver;
            this.index = i10;
        }

        public void a() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            this.parent.b(this.index, this.hasValue);
        }

        public void onError(Throwable th2) {
            this.parent.c(this.index, th2);
        }

        public void onNext(Object obj) {
            if (!this.hasValue) {
                this.hasValue = true;
            }
            this.parent.d(this.index, obj);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    final class a implements o<T, R> {
        a() {
        }

        public R apply(T t10) throws Exception {
            return io.reactivex.internal.functions.a.g(ObservableWithLatestFromMany.this.f89477d.apply(new Object[]{t10}), "The combiner returned a null value");
        }
    }

    public ObservableWithLatestFromMany(@NonNull e0<T> e0Var, @NonNull Iterable<? extends e0<?>> iterable, @NonNull o<? super Object[], R> oVar) {
        super(e0Var);
        this.f89475b = null;
        this.f89476c = iterable;
        this.f89477d = oVar;
    }

    public ObservableWithLatestFromMany(@NonNull e0<T> e0Var, @NonNull e0<?>[] e0VarArr, @NonNull o<? super Object[], R> oVar) {
        super(e0Var);
        this.f89475b = e0VarArr;
        this.f89476c = null;
        this.f89477d = oVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        int i10;
        e0<?>[] e0VarArr = this.f89475b;
        if (e0VarArr == null) {
            e0VarArr = new e0[8];
            try {
                i10 = 0;
                for (e0<?> e0Var : this.f89476c) {
                    if (i10 == e0VarArr.length) {
                        e0VarArr = (e0[]) Arrays.copyOf(e0VarArr, (i10 >> 1) + i10);
                    }
                    int i11 = i10 + 1;
                    e0VarArr[i10] = e0Var;
                    i10 = i11;
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptyDisposable.error(th2, (g0<?>) g0Var);
                return;
            }
        } else {
            i10 = e0VarArr.length;
        }
        if (i10 == 0) {
            new x0(this.f89489a, new a()).subscribeActual(g0Var);
            return;
        }
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(g0Var, this.f89477d, i10);
        g0Var.onSubscribe(withLatestFromObserver);
        withLatestFromObserver.e(e0VarArr, i10);
        this.f89489a.subscribe(withLatestFromObserver);
    }
}
