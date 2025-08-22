package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.g0;
import io.reactivex.internal.observers.b;
import io.reactivex.z;

public final class j0<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final T[] f89625a;

    static final class a<T> extends b<T> {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89626a;

        /* renamed from: b  reason: collision with root package name */
        final T[] f89627b;

        /* renamed from: c  reason: collision with root package name */
        int f89628c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89629d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f89630e;

        a(g0<? super T> g0Var, T[] tArr) {
            this.f89626a = g0Var;
            this.f89627b = tArr;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            T[] tArr = this.f89627b;
            int length = tArr.length;
            for (int i10 = 0; i10 < length && !isDisposed(); i10++) {
                T t10 = tArr[i10];
                if (t10 == null) {
                    g0<? super T> g0Var = this.f89626a;
                    g0Var.onError(new NullPointerException("The element at index " + i10 + " is null"));
                    return;
                }
                this.f89626a.onNext(t10);
            }
            if (!isDisposed()) {
                this.f89626a.onComplete();
            }
        }

        public void clear() {
            this.f89628c = this.f89627b.length;
        }

        public void dispose() {
            this.f89630e = true;
        }

        public boolean isDisposed() {
            return this.f89630e;
        }

        public boolean isEmpty() {
            return this.f89628c == this.f89627b.length;
        }

        @Nullable
        public T poll() {
            int i10 = this.f89628c;
            T[] tArr = this.f89627b;
            if (i10 == tArr.length) {
                return null;
            }
            this.f89628c = i10 + 1;
            return io.reactivex.internal.functions.a.g(tArr[i10], "The array element is null");
        }

        public int requestFusion(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            this.f89629d = true;
            return 1;
        }
    }

    public j0(T[] tArr) {
        this.f89625a = tArr;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        a aVar = new a(g0Var, this.f89625a);
        g0Var.onSubscribe(aVar);
        if (!aVar.f89629d) {
            aVar.a();
        }
    }
}
