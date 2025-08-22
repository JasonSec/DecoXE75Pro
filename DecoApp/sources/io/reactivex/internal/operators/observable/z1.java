package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;
import java.util.Iterator;
import ol.c;

public final class z1<T, U, V> extends z<V> {

    /* renamed from: a  reason: collision with root package name */
    final z<? extends T> f89878a;

    /* renamed from: b  reason: collision with root package name */
    final Iterable<U> f89879b;

    /* renamed from: c  reason: collision with root package name */
    final c<? super T, ? super U, ? extends V> f89880c;

    static final class a<T, U, V> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super V> f89881a;

        /* renamed from: b  reason: collision with root package name */
        final Iterator<U> f89882b;

        /* renamed from: c  reason: collision with root package name */
        final c<? super T, ? super U, ? extends V> f89883c;

        /* renamed from: d  reason: collision with root package name */
        b f89884d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89885e;

        a(g0<? super V> g0Var, Iterator<U> it2, c<? super T, ? super U, ? extends V> cVar) {
            this.f89881a = g0Var;
            this.f89882b = it2;
            this.f89883c = cVar;
        }

        /* access modifiers changed from: package-private */
        public void a(Throwable th2) {
            this.f89885e = true;
            this.f89884d.dispose();
            this.f89881a.onError(th2);
        }

        public void dispose() {
            this.f89884d.dispose();
        }

        public boolean isDisposed() {
            return this.f89884d.isDisposed();
        }

        public void onComplete() {
            if (!this.f89885e) {
                this.f89885e = true;
                this.f89881a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89885e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89885e = true;
            this.f89881a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89885e) {
                try {
                    this.f89881a.onNext(io.reactivex.internal.functions.a.g(this.f89883c.apply(t10, io.reactivex.internal.functions.a.g(this.f89882b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    if (!this.f89882b.hasNext()) {
                        this.f89885e = true;
                        this.f89884d.dispose();
                        this.f89881a.onComplete();
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    a(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89884d, bVar)) {
                this.f89884d = bVar;
                this.f89881a.onSubscribe(this);
            }
        }
    }

    public z1(z<? extends T> zVar, Iterable<U> iterable, c<? super T, ? super U, ? extends V> cVar) {
        this.f89878a = zVar;
        this.f89879b = iterable;
        this.f89880c = cVar;
    }

    public void subscribeActual(g0<? super V> g0Var) {
        try {
            Iterator it2 = (Iterator) io.reactivex.internal.functions.a.g(this.f89879b.iterator(), "The iterator returned by other is null");
            try {
                if (!it2.hasNext()) {
                    EmptyDisposable.complete((g0<?>) g0Var);
                } else {
                    this.f89878a.subscribe(new a(g0Var, it2, this.f89880c));
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptyDisposable.error(th2, (g0<?>) g0Var);
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            EmptyDisposable.error(th3, (g0<?>) g0Var);
        }
    }
}
