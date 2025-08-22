package io.reactivex.subjects;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

public final class AsyncSubject<T> extends c<T> {

    /* renamed from: d  reason: collision with root package name */
    static final AsyncDisposable[] f90518d = new AsyncDisposable[0];

    /* renamed from: e  reason: collision with root package name */
    static final AsyncDisposable[] f90519e = new AsyncDisposable[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<AsyncDisposable<T>[]> f90520a = new AtomicReference<>(f90518d);

    /* renamed from: b  reason: collision with root package name */
    Throwable f90521b;

    /* renamed from: c  reason: collision with root package name */
    T f90522c;

    static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncSubject<T> parent;

        AsyncDisposable(g0<? super T> g0Var, AsyncSubject<T> asyncSubject) {
            super(g0Var);
            this.parent = asyncSubject;
        }

        public void dispose() {
            if (super.tryDispose()) {
                this.parent.q(this);
            }
        }

        /* access modifiers changed from: package-private */
        public void onComplete() {
            if (!isDisposed()) {
                this.downstream.onComplete();
            }
        }

        /* access modifiers changed from: package-private */
        public void onError(Throwable th2) {
            if (isDisposed()) {
                a.Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }
    }

    AsyncSubject() {
    }

    @CheckReturnValue
    @NonNull
    public static <T> AsyncSubject<T> l() {
        return new AsyncSubject<>();
    }

    public Throwable f() {
        if (this.f90520a.get() == f90519e) {
            return this.f90521b;
        }
        return null;
    }

    public boolean g() {
        return this.f90520a.get() == f90519e && this.f90521b == null;
    }

    public boolean h() {
        return ((AsyncDisposable[]) this.f90520a.get()).length != 0;
    }

    public boolean i() {
        return this.f90520a.get() == f90519e && this.f90521b != null;
    }

    /* access modifiers changed from: package-private */
    public boolean k(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = (AsyncDisposable[]) this.f90520a.get();
            if (asyncDisposableArr == f90519e) {
                return false;
            }
            int length = asyncDisposableArr.length;
            asyncDisposableArr2 = new AsyncDisposable[(length + 1)];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
        } while (!o.a(this.f90520a, asyncDisposableArr, asyncDisposableArr2));
        return true;
    }

    @Nullable
    public T m() {
        if (this.f90520a.get() == f90519e) {
            return this.f90522c;
        }
        return null;
    }

    @Deprecated
    public Object[] n() {
        Object m10 = m();
        if (m10 == null) {
            return new Object[0];
        }
        return new Object[]{m10};
    }

    @Deprecated
    public T[] o(T[] tArr) {
        T m10 = m();
        if (m10 == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = Arrays.copyOf(tArr, 1);
        }
        tArr[0] = m10;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }

    public void onComplete() {
        AsyncDisposable<T>[] asyncDisposableArr = this.f90520a.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f90519e;
        if (asyncDisposableArr != asyncDisposableArr2) {
            T t10 = this.f90522c;
            AsyncDisposable[] asyncDisposableArr3 = (AsyncDisposable[]) this.f90520a.getAndSet(asyncDisposableArr2);
            int i10 = 0;
            if (t10 == null) {
                int length = asyncDisposableArr3.length;
                while (i10 < length) {
                    asyncDisposableArr3[i10].onComplete();
                    i10++;
                }
                return;
            }
            int length2 = asyncDisposableArr3.length;
            while (i10 < length2) {
                asyncDisposableArr3[i10].complete(t10);
                i10++;
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncDisposable<T>[] asyncDisposableArr = this.f90520a.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f90519e;
        if (asyncDisposableArr == asyncDisposableArr2) {
            a.Y(th2);
            return;
        }
        this.f90522c = null;
        this.f90521b = th2;
        for (AsyncDisposable onError : (AsyncDisposable[]) this.f90520a.getAndSet(asyncDisposableArr2)) {
            onError.onError(th2);
        }
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90520a.get() != f90519e) {
            this.f90522c = t10;
        }
    }

    public void onSubscribe(b bVar) {
        if (this.f90520a.get() == f90519e) {
            bVar.dispose();
        }
    }

    public boolean p() {
        return this.f90520a.get() == f90519e && this.f90522c != null;
    }

    /* access modifiers changed from: package-private */
    public void q(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = (AsyncDisposable[]) this.f90520a.get();
            int length = asyncDisposableArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (asyncDisposableArr[i10] == asyncDisposable) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        asyncDisposableArr2 = f90518d;
                    } else {
                        AsyncDisposable[] asyncDisposableArr3 = new AsyncDisposable[(length - 1)];
                        System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr3, 0, i10);
                        System.arraycopy(asyncDisposableArr, i10 + 1, asyncDisposableArr3, i10, (length - i10) - 1);
                        asyncDisposableArr2 = asyncDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90520a, asyncDisposableArr, asyncDisposableArr2));
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        AsyncDisposable asyncDisposable = new AsyncDisposable(g0Var, this);
        g0Var.onSubscribe(asyncDisposable);
        if (!k(asyncDisposable)) {
            Throwable th2 = this.f90521b;
            if (th2 != null) {
                g0Var.onError(th2);
                return;
            }
            T t10 = this.f90522c;
            if (t10 != null) {
                asyncDisposable.complete(t10);
            } else {
                asyncDisposable.onComplete();
            }
        } else if (asyncDisposable.isDisposed()) {
            q(asyncDisposable);
        }
    }
}
