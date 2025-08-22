package io.reactivex.internal.operators.maybe;

import io.reactivex.annotations.Nullable;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.b;
import io.reactivex.t;
import io.reactivex.w;
import io.reactivex.z;
import java.util.Iterator;

public final class o<T, R> extends z<R> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f89062a;

    /* renamed from: b  reason: collision with root package name */
    final ol.o<? super T, ? extends Iterable<? extends R>> f89063b;

    static final class a<T, R> extends b<R> implements t<T> {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super R> f89064a;

        /* renamed from: b  reason: collision with root package name */
        final ol.o<? super T, ? extends Iterable<? extends R>> f89065b;

        /* renamed from: c  reason: collision with root package name */
        io.reactivex.disposables.b f89066c;

        /* renamed from: d  reason: collision with root package name */
        volatile Iterator<? extends R> f89067d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f89068e;

        /* renamed from: f  reason: collision with root package name */
        boolean f89069f;

        a(g0<? super R> g0Var, ol.o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.f89064a = g0Var;
            this.f89065b = oVar;
        }

        public void clear() {
            this.f89067d = null;
        }

        public void dispose() {
            this.f89068e = true;
            this.f89066c.dispose();
            this.f89066c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89068e;
        }

        public boolean isEmpty() {
            return this.f89067d == null;
        }

        public void onComplete() {
            this.f89064a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89066c = DisposableHelper.DISPOSED;
            this.f89064a.onError(th2);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f89066c, bVar)) {
                this.f89066c = bVar;
                this.f89064a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            g0<? super R> g0Var = this.f89064a;
            try {
                Iterator<? extends R> it2 = ((Iterable) this.f89065b.apply(t10)).iterator();
                if (!it2.hasNext()) {
                    g0Var.onComplete();
                    return;
                }
                this.f89067d = it2;
                if (this.f89069f) {
                    g0Var.onNext(null);
                    g0Var.onComplete();
                    return;
                }
                while (!this.f89068e) {
                    try {
                        g0Var.onNext(it2.next());
                        if (!this.f89068e) {
                            try {
                                if (!it2.hasNext()) {
                                    g0Var.onComplete();
                                    return;
                                }
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                g0Var.onError(th2);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        g0Var.onError(th3);
                        return;
                    }
                }
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                g0Var.onError(th4);
            }
        }

        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it2 = this.f89067d;
            if (it2 == null) {
                return null;
            }
            R g10 = io.reactivex.internal.functions.a.g(it2.next(), "The iterator returned a null value");
            if (!it2.hasNext()) {
                this.f89067d = null;
            }
            return g10;
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f89069f = true;
            return 2;
        }
    }

    public o(w<T> wVar, ol.o<? super T, ? extends Iterable<? extends R>> oVar) {
        this.f89062a = wVar;
        this.f89063b = oVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        this.f89062a.a(new a(g0Var, this.f89063b));
    }
}
