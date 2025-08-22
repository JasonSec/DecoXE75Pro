package io.reactivex.subjects;

import androidx.camera.view.o;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class PublishSubject<T> extends c<T> {

    /* renamed from: c  reason: collision with root package name */
    static final PublishDisposable[] f90534c = new PublishDisposable[0];

    /* renamed from: d  reason: collision with root package name */
    static final PublishDisposable[] f90535d = new PublishDisposable[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<PublishDisposable<T>[]> f90536a = new AtomicReference<>(f90535d);

    /* renamed from: b  reason: collision with root package name */
    Throwable f90537b;

    static final class PublishDisposable<T> extends AtomicBoolean implements b {
        private static final long serialVersionUID = 3562861878281475070L;
        final g0<? super T> downstream;
        final PublishSubject<T> parent;

        PublishDisposable(g0<? super T> g0Var, PublishSubject<T> publishSubject) {
            this.downstream = g0Var;
            this.parent = publishSubject;
        }

        public void a() {
            if (!get()) {
                this.downstream.onComplete();
            }
        }

        public void b(Throwable th2) {
            if (get()) {
                a.Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        public void c(T t10) {
            if (!get()) {
                this.downstream.onNext(t10);
            }
        }

        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.m(this);
            }
        }

        public boolean isDisposed() {
            return get();
        }
    }

    PublishSubject() {
    }

    @CheckReturnValue
    @NonNull
    public static <T> PublishSubject<T> l() {
        return new PublishSubject<>();
    }

    @Nullable
    public Throwable f() {
        if (this.f90536a.get() == f90534c) {
            return this.f90537b;
        }
        return null;
    }

    public boolean g() {
        return this.f90536a.get() == f90534c && this.f90537b == null;
    }

    public boolean h() {
        return ((PublishDisposable[]) this.f90536a.get()).length != 0;
    }

    public boolean i() {
        return this.f90536a.get() == f90534c && this.f90537b != null;
    }

    /* access modifiers changed from: package-private */
    public boolean k(PublishDisposable<T> publishDisposable) {
        PublishDisposable[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = (PublishDisposable[]) this.f90536a.get();
            if (publishDisposableArr == f90534c) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[(length + 1)];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!o.a(this.f90536a, publishDisposableArr, publishDisposableArr2));
        return true;
    }

    /* access modifiers changed from: package-private */
    public void m(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = (PublishDisposable[]) this.f90536a.get();
            if (publishDisposableArr != f90534c && publishDisposableArr != f90535d) {
                int length = publishDisposableArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (publishDisposableArr[i10] == publishDisposable) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        publishDisposableArr2 = f90535d;
                    } else {
                        PublishDisposable[] publishDisposableArr3 = new PublishDisposable[(length - 1)];
                        System.arraycopy(publishDisposableArr, 0, publishDisposableArr3, 0, i10);
                        System.arraycopy(publishDisposableArr, i10 + 1, publishDisposableArr3, i10, (length - i10) - 1);
                        publishDisposableArr2 = publishDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f90536a, publishDisposableArr, publishDisposableArr2));
    }

    public void onComplete() {
        PublishDisposable<T>[] publishDisposableArr = this.f90536a.get();
        PublishDisposable<T>[] publishDisposableArr2 = f90534c;
        if (publishDisposableArr != publishDisposableArr2) {
            for (PublishDisposable a10 : (PublishDisposable[]) this.f90536a.getAndSet(publishDisposableArr2)) {
                a10.a();
            }
        }
    }

    public void onError(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishDisposable<T>[] publishDisposableArr = this.f90536a.get();
        PublishDisposable<T>[] publishDisposableArr2 = f90534c;
        if (publishDisposableArr == publishDisposableArr2) {
            a.Y(th2);
            return;
        }
        this.f90537b = th2;
        for (PublishDisposable b10 : (PublishDisposable[]) this.f90536a.getAndSet(publishDisposableArr2)) {
            b10.b(th2);
        }
    }

    public void onNext(T t10) {
        io.reactivex.internal.functions.a.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable c10 : (PublishDisposable[]) this.f90536a.get()) {
            c10.c(t10);
        }
    }

    public void onSubscribe(b bVar) {
        if (this.f90536a.get() == f90534c) {
            bVar.dispose();
        }
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        PublishDisposable publishDisposable = new PublishDisposable(g0Var, this);
        g0Var.onSubscribe(publishDisposable);
        if (!k(publishDisposable)) {
            Throwable th2 = this.f90537b;
            if (th2 != null) {
                g0Var.onError(th2);
            } else {
                g0Var.onComplete();
            }
        } else if (publishDisposable.isDisposed()) {
            m(publishDisposable);
        }
    }
}
