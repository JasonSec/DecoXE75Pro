package io.reactivex.subjects;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.a;
import io.reactivex.q;
import io.reactivex.t;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSubject<T> extends q<T> implements t<T> {

    /* renamed from: e  reason: collision with root package name */
    static final MaybeDisposable[] f90528e = new MaybeDisposable[0];

    /* renamed from: f  reason: collision with root package name */
    static final MaybeDisposable[] f90529f = new MaybeDisposable[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<MaybeDisposable<T>[]> f90530a = new AtomicReference<>(f90528e);

    /* renamed from: b  reason: collision with root package name */
    final AtomicBoolean f90531b = new AtomicBoolean();

    /* renamed from: c  reason: collision with root package name */
    T f90532c;

    /* renamed from: d  reason: collision with root package name */
    Throwable f90533d;

    static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements b {
        private static final long serialVersionUID = -7650903191002190468L;
        final t<? super T> downstream;

        MaybeDisposable(t<? super T> tVar, MaybeSubject<T> maybeSubject) {
            this.downstream = tVar;
            lazySet(maybeSubject);
        }

        public void dispose() {
            MaybeSubject maybeSubject = (MaybeSubject) getAndSet((Object) null);
            if (maybeSubject != null) {
                maybeSubject.p2(this);
            }
        }

        public boolean isDisposed() {
            return get() == null;
        }
    }

    MaybeSubject() {
    }

    @CheckReturnValue
    @NonNull
    public static <T> MaybeSubject<T> h2() {
        return new MaybeSubject<>();
    }

    /* access modifiers changed from: package-private */
    public boolean g2(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = (MaybeDisposable[]) this.f90530a.get();
            if (maybeDisposableArr == f90529f) {
                return false;
            }
            int length = maybeDisposableArr.length;
            maybeDisposableArr2 = new MaybeDisposable[(length + 1)];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
        } while (!o.a(this.f90530a, maybeDisposableArr, maybeDisposableArr2));
        return true;
    }

    @Nullable
    public Throwable i2() {
        if (this.f90530a.get() == f90529f) {
            return this.f90533d;
        }
        return null;
    }

    @Nullable
    public T j2() {
        if (this.f90530a.get() == f90529f) {
            return this.f90532c;
        }
        return null;
    }

    public boolean k2() {
        return this.f90530a.get() == f90529f && this.f90532c == null && this.f90533d == null;
    }

    public boolean l2() {
        return ((MaybeDisposable[]) this.f90530a.get()).length != 0;
    }

    public boolean m2() {
        return this.f90530a.get() == f90529f && this.f90533d != null;
    }

    public boolean n2() {
        return this.f90530a.get() == f90529f && this.f90532c != null;
    }

    /* access modifiers changed from: package-private */
    public int o2() {
        return ((MaybeDisposable[]) this.f90530a.get()).length;
    }

    public void onComplete() {
        if (this.f90531b.compareAndSet(false, true)) {
            for (MaybeDisposable maybeDisposable : (MaybeDisposable[]) this.f90530a.getAndSet(f90529f)) {
                maybeDisposable.downstream.onComplete();
            }
        }
    }

    public void onError(Throwable th2) {
        a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90531b.compareAndSet(false, true)) {
            this.f90533d = th2;
            for (MaybeDisposable maybeDisposable : (MaybeDisposable[]) this.f90530a.getAndSet(f90529f)) {
                maybeDisposable.downstream.onError(th2);
            }
            return;
        }
        io.reactivex.plugins.a.Y(th2);
    }

    public void onSubscribe(b bVar) {
        if (this.f90530a.get() == f90529f) {
            bVar.dispose();
        }
    }

    public void onSuccess(T t10) {
        a.g(t10, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90531b.compareAndSet(false, true)) {
            this.f90532c = t10;
            for (MaybeDisposable maybeDisposable : (MaybeDisposable[]) this.f90530a.getAndSet(f90529f)) {
                maybeDisposable.downstream.onSuccess(t10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void p2(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = (MaybeDisposable[]) this.f90530a.get();
            int length = maybeDisposableArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (maybeDisposableArr[i10] == maybeDisposable) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        maybeDisposableArr2 = f90528e;
                    } else {
                        MaybeDisposable[] maybeDisposableArr3 = new MaybeDisposable[(length - 1)];
                        System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr3, 0, i10);
                        System.arraycopy(maybeDisposableArr, i10 + 1, maybeDisposableArr3, i10, (length - i10) - 1);
                        maybeDisposableArr2 = maybeDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90530a, maybeDisposableArr, maybeDisposableArr2));
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        MaybeDisposable maybeDisposable = new MaybeDisposable(tVar, this);
        tVar.onSubscribe(maybeDisposable);
        if (!g2(maybeDisposable)) {
            Throwable th2 = this.f90533d;
            if (th2 != null) {
                tVar.onError(th2);
                return;
            }
            T t10 = this.f90532c;
            if (t10 == null) {
                tVar.onComplete();
            } else {
                tVar.onSuccess(t10);
            }
        } else if (maybeDisposable.isDisposed()) {
            p2(maybeDisposable);
        }
    }
}
