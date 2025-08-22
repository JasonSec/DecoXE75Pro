package io.reactivex.subjects;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.functions.a;
import io.reactivex.l0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleSubject<T> extends i0<T> implements l0<T> {

    /* renamed from: e  reason: collision with root package name */
    static final SingleDisposable[] f90544e = new SingleDisposable[0];

    /* renamed from: f  reason: collision with root package name */
    static final SingleDisposable[] f90545f = new SingleDisposable[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<SingleDisposable<T>[]> f90546a = new AtomicReference<>(f90544e);

    /* renamed from: b  reason: collision with root package name */
    final AtomicBoolean f90547b = new AtomicBoolean();

    /* renamed from: c  reason: collision with root package name */
    T f90548c;

    /* renamed from: d  reason: collision with root package name */
    Throwable f90549d;

    static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements b {
        private static final long serialVersionUID = -7650903191002190468L;
        final l0<? super T> downstream;

        SingleDisposable(l0<? super T> l0Var, SingleSubject<T> singleSubject) {
            this.downstream = l0Var;
            lazySet(singleSubject);
        }

        public void dispose() {
            SingleSubject singleSubject = (SingleSubject) getAndSet((Object) null);
            if (singleSubject != null) {
                singleSubject.V1(this);
            }
        }

        public boolean isDisposed() {
            return get() == null;
        }
    }

    SingleSubject() {
    }

    @CheckReturnValue
    @NonNull
    public static <T> SingleSubject<T> O1() {
        return new SingleSubject<>();
    }

    /* access modifiers changed from: package-private */
    public boolean N1(@NonNull SingleDisposable<T> singleDisposable) {
        SingleDisposable[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = (SingleDisposable[]) this.f90546a.get();
            if (singleDisposableArr == f90545f) {
                return false;
            }
            int length = singleDisposableArr.length;
            singleDisposableArr2 = new SingleDisposable[(length + 1)];
            System.arraycopy(singleDisposableArr, 0, singleDisposableArr2, 0, length);
            singleDisposableArr2[length] = singleDisposable;
        } while (!o.a(this.f90546a, singleDisposableArr, singleDisposableArr2));
        return true;
    }

    @Nullable
    public Throwable P1() {
        if (this.f90546a.get() == f90545f) {
            return this.f90549d;
        }
        return null;
    }

    @Nullable
    public T Q1() {
        if (this.f90546a.get() == f90545f) {
            return this.f90548c;
        }
        return null;
    }

    public boolean R1() {
        return ((SingleDisposable[]) this.f90546a.get()).length != 0;
    }

    public boolean S1() {
        return this.f90546a.get() == f90545f && this.f90549d != null;
    }

    public boolean T1() {
        return this.f90546a.get() == f90545f && this.f90548c != null;
    }

    /* access modifiers changed from: package-private */
    public int U1() {
        return ((SingleDisposable[]) this.f90546a.get()).length;
    }

    /* access modifiers changed from: package-private */
    public void V1(@NonNull SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = (SingleDisposable[]) this.f90546a.get();
            int length = singleDisposableArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (singleDisposableArr[i10] == singleDisposable) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        singleDisposableArr2 = f90544e;
                    } else {
                        SingleDisposable[] singleDisposableArr3 = new SingleDisposable[(length - 1)];
                        System.arraycopy(singleDisposableArr, 0, singleDisposableArr3, 0, i10);
                        System.arraycopy(singleDisposableArr, i10 + 1, singleDisposableArr3, i10, (length - i10) - 1);
                        singleDisposableArr2 = singleDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90546a, singleDisposableArr, singleDisposableArr2));
    }

    /* access modifiers changed from: protected */
    public void b1(@NonNull l0<? super T> l0Var) {
        SingleDisposable singleDisposable = new SingleDisposable(l0Var, this);
        l0Var.onSubscribe(singleDisposable);
        if (!N1(singleDisposable)) {
            Throwable th2 = this.f90549d;
            if (th2 != null) {
                l0Var.onError(th2);
            } else {
                l0Var.onSuccess(this.f90548c);
            }
        } else if (singleDisposable.isDisposed()) {
            V1(singleDisposable);
        }
    }

    public void onError(@NonNull Throwable th2) {
        a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90547b.compareAndSet(false, true)) {
            this.f90549d = th2;
            for (SingleDisposable singleDisposable : (SingleDisposable[]) this.f90546a.getAndSet(f90545f)) {
                singleDisposable.downstream.onError(th2);
            }
            return;
        }
        io.reactivex.plugins.a.Y(th2);
    }

    public void onSubscribe(@NonNull b bVar) {
        if (this.f90546a.get() == f90545f) {
            bVar.dispose();
        }
    }

    public void onSuccess(@NonNull T t10) {
        a.g(t10, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90547b.compareAndSet(false, true)) {
            this.f90548c = t10;
            for (SingleDisposable singleDisposable : (SingleDisposable[]) this.f90546a.getAndSet(f90545f)) {
                singleDisposable.downstream.onSuccess(t10);
            }
        }
    }
}
