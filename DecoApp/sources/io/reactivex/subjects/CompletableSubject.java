package io.reactivex.subjects;

import androidx.camera.view.o;
import io.reactivex.a;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.d;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableSubject extends a implements d {

    /* renamed from: d  reason: collision with root package name */
    static final CompletableDisposable[] f90523d = new CompletableDisposable[0];

    /* renamed from: e  reason: collision with root package name */
    static final CompletableDisposable[] f90524e = new CompletableDisposable[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<CompletableDisposable[]> f90525a = new AtomicReference<>(f90523d);

    /* renamed from: b  reason: collision with root package name */
    final AtomicBoolean f90526b = new AtomicBoolean();

    /* renamed from: c  reason: collision with root package name */
    Throwable f90527c;

    static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements b {
        private static final long serialVersionUID = -7650903191002190468L;
        final d downstream;

        CompletableDisposable(d dVar, CompletableSubject completableSubject) {
            this.downstream = dVar;
            lazySet(completableSubject);
        }

        public void dispose() {
            CompletableSubject completableSubject = (CompletableSubject) getAndSet((Object) null);
            if (completableSubject != null) {
                completableSubject.s1(this);
            }
        }

        public boolean isDisposed() {
            return get() == null;
        }
    }

    CompletableSubject() {
    }

    @CheckReturnValue
    @NonNull
    public static CompletableSubject m1() {
        return new CompletableSubject();
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        CompletableDisposable completableDisposable = new CompletableDisposable(dVar, this);
        dVar.onSubscribe(completableDisposable);
        if (!l1(completableDisposable)) {
            Throwable th2 = this.f90527c;
            if (th2 != null) {
                dVar.onError(th2);
            } else {
                dVar.onComplete();
            }
        } else if (completableDisposable.isDisposed()) {
            s1(completableDisposable);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean l1(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f90525a.get();
            if (completableDisposableArr == f90524e) {
                return false;
            }
            int length = completableDisposableArr.length;
            completableDisposableArr2 = new CompletableDisposable[(length + 1)];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
        } while (!o.a(this.f90525a, completableDisposableArr, completableDisposableArr2));
        return true;
    }

    @Nullable
    public Throwable n1() {
        if (this.f90525a.get() == f90524e) {
            return this.f90527c;
        }
        return null;
    }

    public boolean o1() {
        return this.f90525a.get() == f90524e && this.f90527c == null;
    }

    public void onComplete() {
        if (this.f90526b.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.f90525a.getAndSet(f90524e)) {
                completableDisposable.downstream.onComplete();
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f90526b.compareAndSet(false, true)) {
            this.f90527c = th2;
            for (CompletableDisposable completableDisposable : this.f90525a.getAndSet(f90524e)) {
                completableDisposable.downstream.onError(th2);
            }
            return;
        }
        io.reactivex.plugins.a.Y(th2);
    }

    public void onSubscribe(b bVar) {
        if (this.f90525a.get() == f90524e) {
            bVar.dispose();
        }
    }

    public boolean p1() {
        return this.f90525a.get().length != 0;
    }

    public boolean q1() {
        return this.f90525a.get() == f90524e && this.f90527c != null;
    }

    /* access modifiers changed from: package-private */
    public int r1() {
        return this.f90525a.get().length;
    }

    /* access modifiers changed from: package-private */
    public void s1(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f90525a.get();
            int length = completableDisposableArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (completableDisposableArr[i10] == completableDisposable) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        completableDisposableArr2 = f90523d;
                    } else {
                        CompletableDisposable[] completableDisposableArr3 = new CompletableDisposable[(length - 1)];
                        System.arraycopy(completableDisposableArr, 0, completableDisposableArr3, 0, i10);
                        System.arraycopy(completableDisposableArr, i10 + 1, completableDisposableArr3, i10, (length - i10) - 1);
                        completableDisposableArr2 = completableDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90525a, completableDisposableArr, completableDisposableArr2));
    }
}
