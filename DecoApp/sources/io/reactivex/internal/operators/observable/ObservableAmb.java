package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableAmb<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<? extends T>[] f89182a;

    /* renamed from: b  reason: collision with root package name */
    final Iterable<? extends e0<? extends T>> f89183b;

    static final class AmbInnerObserver<T> extends AtomicReference<b> implements g0<T> {
        private static final long serialVersionUID = -1185974347409665484L;
        final g0<? super T> downstream;
        final int index;
        final a<T> parent;
        boolean won;

        AmbInnerObserver(a<T> aVar, int i10, g0<? super T> g0Var) {
            this.parent = aVar;
            this.index = i10;
            this.downstream = g0Var;
        }

        public void a() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            if (!this.won) {
                if (this.parent.b(this.index)) {
                    this.won = true;
                } else {
                    return;
                }
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            if (!this.won) {
                if (this.parent.b(this.index)) {
                    this.won = true;
                } else {
                    io.reactivex.plugins.a.Y(th2);
                    return;
                }
            }
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.won) {
                if (this.parent.b(this.index)) {
                    this.won = true;
                } else {
                    ((b) get()).dispose();
                    return;
                }
            }
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    static final class a<T> implements b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89184a;

        /* renamed from: b  reason: collision with root package name */
        final AmbInnerObserver<T>[] f89185b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicInteger f89186c = new AtomicInteger();

        a(g0<? super T> g0Var, int i10) {
            this.f89184a = g0Var;
            this.f89185b = new AmbInnerObserver[i10];
        }

        public void a(e0<? extends T>[] e0VarArr) {
            AmbInnerObserver<T>[] ambInnerObserverArr = this.f89185b;
            int length = ambInnerObserverArr.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                ambInnerObserverArr[i10] = new AmbInnerObserver<>(this, i11, this.f89184a);
                i10 = i11;
            }
            this.f89186c.lazySet(0);
            this.f89184a.onSubscribe(this);
            for (int i12 = 0; i12 < length && this.f89186c.get() == 0; i12++) {
                e0VarArr[i12].subscribe(ambInnerObserverArr[i12]);
            }
        }

        public boolean b(int i10) {
            int i11 = this.f89186c.get();
            int i12 = 0;
            if (i11 != 0) {
                return i11 == i10;
            }
            if (!this.f89186c.compareAndSet(0, i10)) {
                return false;
            }
            AmbInnerObserver<T>[] ambInnerObserverArr = this.f89185b;
            int length = ambInnerObserverArr.length;
            while (i12 < length) {
                int i13 = i12 + 1;
                if (i13 != i10) {
                    ambInnerObserverArr[i12].a();
                }
                i12 = i13;
            }
            return true;
        }

        public void dispose() {
            if (this.f89186c.get() != -1) {
                this.f89186c.lazySet(-1);
                for (AmbInnerObserver<T> a10 : this.f89185b) {
                    a10.a();
                }
            }
        }

        public boolean isDisposed() {
            return this.f89186c.get() == -1;
        }
    }

    public ObservableAmb(e0<? extends T>[] e0VarArr, Iterable<? extends e0<? extends T>> iterable) {
        this.f89182a = e0VarArr;
        this.f89183b = iterable;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        int i10;
        e0<? extends T>[] e0VarArr = this.f89182a;
        if (e0VarArr == null) {
            e0VarArr = new e0[8];
            try {
                i10 = 0;
                for (e0<? extends T> e0Var : this.f89183b) {
                    if (e0Var == null) {
                        EmptyDisposable.error((Throwable) new NullPointerException("One of the sources is null"), (g0<?>) g0Var);
                        return;
                    }
                    if (i10 == e0VarArr.length) {
                        e0<? extends T>[] e0VarArr2 = new e0[((i10 >> 2) + i10)];
                        System.arraycopy(e0VarArr, 0, e0VarArr2, 0, i10);
                        e0VarArr = e0VarArr2;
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
            EmptyDisposable.complete((g0<?>) g0Var);
        } else if (i10 == 1) {
            e0VarArr[0].subscribe(g0Var);
        } else {
            new a(g0Var, i10).a(e0VarArr);
        }
    }
}
