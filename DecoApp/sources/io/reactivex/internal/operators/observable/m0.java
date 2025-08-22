package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.observers.b;
import io.reactivex.z;
import java.util.Iterator;

public final class m0<T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final Iterable<? extends T> f89666a;

    static final class a<T> extends b<T> {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89667a;

        /* renamed from: b  reason: collision with root package name */
        final Iterator<? extends T> f89668b;

        /* renamed from: c  reason: collision with root package name */
        volatile boolean f89669c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89670d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89671e;

        /* renamed from: f  reason: collision with root package name */
        boolean f89672f;

        a(g0<? super T> g0Var, Iterator<? extends T> it2) {
            this.f89667a = g0Var;
            this.f89668b = it2;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            while (!isDisposed()) {
                try {
                    this.f89667a.onNext(io.reactivex.internal.functions.a.g(this.f89668b.next(), "The iterator returned a null value"));
                    if (!isDisposed()) {
                        if (!this.f89668b.hasNext()) {
                            if (!isDisposed()) {
                                this.f89667a.onComplete();
                                return;
                            }
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89667a.onError(th2);
                    return;
                }
            }
        }

        public void clear() {
            this.f89671e = true;
        }

        public void dispose() {
            this.f89669c = true;
        }

        public boolean isDisposed() {
            return this.f89669c;
        }

        public boolean isEmpty() {
            return this.f89671e;
        }

        @Nullable
        public T poll() {
            if (this.f89671e) {
                return null;
            }
            if (!this.f89672f) {
                this.f89672f = true;
            } else if (!this.f89668b.hasNext()) {
                this.f89671e = true;
                return null;
            }
            return io.reactivex.internal.functions.a.g(this.f89668b.next(), "The iterator returned a null value");
        }

        public int requestFusion(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            this.f89670d = true;
            return 1;
        }
    }

    public m0(Iterable<? extends T> iterable) {
        this.f89666a = iterable;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        try {
            Iterator<? extends T> it2 = this.f89666a.iterator();
            if (!it2.hasNext()) {
                EmptyDisposable.complete((g0<?>) g0Var);
                return;
            }
            a aVar = new a(g0Var, it2);
            g0Var.onSubscribe(aVar);
            if (!aVar.f89670d) {
                aVar.a();
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
