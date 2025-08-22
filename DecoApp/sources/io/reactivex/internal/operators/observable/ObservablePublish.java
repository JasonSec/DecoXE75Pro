package io.reactivex.internal.operators.observable;

import androidx.camera.view.o;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import pl.g;

public final class ObservablePublish<T> extends io.reactivex.observables.a<T> implements g<T>, d1<T> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89324a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<a<T>> f89325b;

    /* renamed from: c  reason: collision with root package name */
    final e0<T> f89326c;

    static final class InnerDisposable<T> extends AtomicReference<Object> implements io.reactivex.disposables.b {
        private static final long serialVersionUID = -1100270633763673112L;
        final g0<? super T> child;

        InnerDisposable(g0<? super T> g0Var) {
            this.child = g0Var;
        }

        /* access modifiers changed from: package-private */
        public void a(a<T> aVar) {
            if (!compareAndSet((Object) null, aVar)) {
                aVar.b(this);
            }
        }

        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((a) andSet).b(this);
            }
        }

        public boolean isDisposed() {
            return get() == this;
        }
    }

    static final class a<T> implements g0<T>, io.reactivex.disposables.b {

        /* renamed from: e  reason: collision with root package name */
        static final InnerDisposable[] f89327e = new InnerDisposable[0];

        /* renamed from: f  reason: collision with root package name */
        static final InnerDisposable[] f89328f = new InnerDisposable[0];

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<a<T>> f89329a;

        /* renamed from: b  reason: collision with root package name */
        final AtomicReference<InnerDisposable<T>[]> f89330b = new AtomicReference<>(f89327e);

        /* renamed from: c  reason: collision with root package name */
        final AtomicBoolean f89331c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.b> f89332d = new AtomicReference<>();

        a(AtomicReference<a<T>> atomicReference) {
            this.f89329a = atomicReference;
            this.f89331c = new AtomicBoolean();
        }

        /* access modifiers changed from: package-private */
        public boolean a(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = (InnerDisposable[]) this.f89330b.get();
                if (innerDisposableArr == f89328f) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[(length + 1)];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!o.a(this.f89330b, innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* access modifiers changed from: package-private */
        public void b(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = (InnerDisposable[]) this.f89330b.get();
                int length = innerDisposableArr.length;
                if (length != 0) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        } else if (innerDisposableArr[i10].equals(innerDisposable)) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            innerDisposableArr2 = f89327e;
                        } else {
                            InnerDisposable[] innerDisposableArr3 = new InnerDisposable[(length - 1)];
                            System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i10);
                            System.arraycopy(innerDisposableArr, i10 + 1, innerDisposableArr3, i10, (length - i10) - 1);
                            innerDisposableArr2 = innerDisposableArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!o.a(this.f89330b, innerDisposableArr, innerDisposableArr2));
        }

        public void dispose() {
            AtomicReference<InnerDisposable<T>[]> atomicReference = this.f89330b;
            InnerDisposable[] innerDisposableArr = f89328f;
            if (((InnerDisposable[]) atomicReference.getAndSet(innerDisposableArr)) != innerDisposableArr) {
                o.a(this.f89329a, this, (Object) null);
                DisposableHelper.dispose(this.f89332d);
            }
        }

        public boolean isDisposed() {
            return this.f89330b.get() == f89328f;
        }

        public void onComplete() {
            o.a(this.f89329a, this, (Object) null);
            for (InnerDisposable innerDisposable : (InnerDisposable[]) this.f89330b.getAndSet(f89328f)) {
                innerDisposable.child.onComplete();
            }
        }

        public void onError(Throwable th2) {
            o.a(this.f89329a, this, (Object) null);
            InnerDisposable[] innerDisposableArr = (InnerDisposable[]) this.f89330b.getAndSet(f89328f);
            if (innerDisposableArr.length != 0) {
                for (InnerDisposable innerDisposable : innerDisposableArr) {
                    innerDisposable.child.onError(th2);
                }
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            for (InnerDisposable innerDisposable : (InnerDisposable[]) this.f89330b.get()) {
                innerDisposable.child.onNext(t10);
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.f89332d, bVar);
        }
    }

    static final class b<T> implements e0<T> {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicReference<a<T>> f89333a;

        b(AtomicReference<a<T>> atomicReference) {
            this.f89333a = atomicReference;
        }

        public void subscribe(g0<? super T> g0Var) {
            InnerDisposable innerDisposable = new InnerDisposable(g0Var);
            g0Var.onSubscribe(innerDisposable);
            while (true) {
                a aVar = this.f89333a.get();
                if (aVar == null || aVar.isDisposed()) {
                    a aVar2 = new a(this.f89333a);
                    if (!o.a(this.f89333a, aVar, aVar2)) {
                        continue;
                    } else {
                        aVar = aVar2;
                    }
                }
                if (aVar.a(innerDisposable)) {
                    innerDisposable.a(aVar);
                    return;
                }
            }
        }
    }

    private ObservablePublish(e0<T> e0Var, e0<T> e0Var2, AtomicReference<a<T>> atomicReference) {
        this.f89326c = e0Var;
        this.f89324a = e0Var2;
        this.f89325b = atomicReference;
    }

    public static <T> io.reactivex.observables.a<T> r(e0<T> e0Var) {
        AtomicReference atomicReference = new AtomicReference();
        return io.reactivex.plugins.a.U(new ObservablePublish(new b(atomicReference), e0Var, atomicReference));
    }

    public e0<T> a() {
        return this.f89324a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(ol.g<? super io.reactivex.disposables.b> r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$a<T>> r0 = r4.f89325b
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.observable.ObservablePublish$a r0 = (io.reactivex.internal.operators.observable.ObservablePublish.a) r0
            if (r0 == 0) goto L_0x0010
            boolean r1 = r0.isDisposed()
            if (r1 == 0) goto L_0x0021
        L_0x0010:
            io.reactivex.internal.operators.observable.ObservablePublish$a r1 = new io.reactivex.internal.operators.observable.ObservablePublish$a
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$a<T>> r2 = r4.f89325b
            r1.<init>(r2)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$a<T>> r2 = r4.f89325b
            boolean r0 = androidx.camera.view.o.a(r2, r0, r1)
            if (r0 != 0) goto L_0x0020
            goto L_0x0000
        L_0x0020:
            r0 = r1
        L_0x0021:
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.f89331c
            boolean r1 = r1.get()
            r2 = 0
            if (r1 != 0) goto L_0x0034
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.f89331c
            r3 = 1
            boolean r1 = r1.compareAndSet(r2, r3)
            if (r1 == 0) goto L_0x0034
            r2 = r3
        L_0x0034:
            r5.accept(r0)     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x003e
            io.reactivex.e0<T> r5 = r4.f89324a
            r5.subscribe(r0)
        L_0x003e:
            return
        L_0x003f:
            r5 = move-exception
            io.reactivex.exceptions.a.b(r5)
            java.lang.RuntimeException r5 = io.reactivex.internal.util.ExceptionHelper.f(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservablePublish.j(ol.g):void");
    }

    public e0<T> source() {
        return this.f89324a;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89326c.subscribe(g0Var);
    }
}
