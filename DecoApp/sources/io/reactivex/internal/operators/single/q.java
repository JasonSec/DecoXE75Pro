package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.l0;
import java.util.NoSuchElementException;
import org.reactivestreams.o;

public final class q<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o<? extends T> f90128a;

    static final class a<T> implements io.reactivex.o<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f90129a;

        /* renamed from: b  reason: collision with root package name */
        org.reactivestreams.q f90130b;

        /* renamed from: c  reason: collision with root package name */
        T f90131c;

        /* renamed from: d  reason: collision with root package name */
        boolean f90132d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f90133e;

        a(l0<? super T> l0Var) {
            this.f90129a = l0Var;
        }

        public void dispose() {
            this.f90133e = true;
            this.f90130b.cancel();
        }

        public boolean isDisposed() {
            return this.f90133e;
        }

        public void onComplete() {
            if (!this.f90132d) {
                this.f90132d = true;
                T t10 = this.f90131c;
                this.f90131c = null;
                if (t10 == null) {
                    this.f90129a.onError(new NoSuchElementException("The source Publisher is empty"));
                } else {
                    this.f90129a.onSuccess(t10);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f90132d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f90132d = true;
            this.f90131c = null;
            this.f90129a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f90132d) {
                if (this.f90131c != null) {
                    this.f90130b.cancel();
                    this.f90132d = true;
                    this.f90131c = null;
                    this.f90129a.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
                    return;
                }
                this.f90131c = t10;
            }
        }

        public void onSubscribe(org.reactivestreams.q qVar) {
            if (SubscriptionHelper.validate(this.f90130b, qVar)) {
                this.f90130b = qVar;
                this.f90129a.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public q(o<? extends T> oVar) {
        this.f90128a = oVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90128a.subscribe(new a(l0Var));
    }
}
