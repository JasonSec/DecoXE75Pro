package io.reactivex.subscribers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class d<T> implements o<T>, q {

    /* renamed from: a  reason: collision with root package name */
    final p<? super T> f90592a;

    /* renamed from: b  reason: collision with root package name */
    q f90593b;

    /* renamed from: c  reason: collision with root package name */
    boolean f90594c;

    public d(p<? super T> pVar) {
        this.f90592a = pVar;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f90592a.onSubscribe(EmptySubscription.INSTANCE);
            try {
                this.f90592a.onError(nullPointerException);
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            a.b(th3);
            io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th3));
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f90594c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f90592a.onSubscribe(EmptySubscription.INSTANCE);
            try {
                this.f90592a.onError(nullPointerException);
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            a.b(th3);
            io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th3));
        }
    }

    public void cancel() {
        try {
            this.f90593b.cancel();
        } catch (Throwable th2) {
            a.b(th2);
            io.reactivex.plugins.a.Y(th2);
        }
    }

    public void onComplete() {
        if (!this.f90594c) {
            this.f90594c = true;
            if (this.f90593b == null) {
                a();
                return;
            }
            try {
                this.f90592a.onComplete();
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }
    }

    public void onError(Throwable th2) {
        if (this.f90594c) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f90594c = true;
        if (this.f90593b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.f90592a.onSubscribe(EmptySubscription.INSTANCE);
                try {
                    this.f90592a.onError(new CompositeException(th2, nullPointerException));
                } catch (Throwable th3) {
                    a.b(th3);
                    io.reactivex.plugins.a.Y(new CompositeException(th2, nullPointerException, th3));
                }
            } catch (Throwable th4) {
                a.b(th4);
                io.reactivex.plugins.a.Y(new CompositeException(th2, nullPointerException, th4));
            }
        } else {
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f90592a.onError(th2);
            } catch (Throwable th5) {
                a.b(th5);
                io.reactivex.plugins.a.Y(new CompositeException(th2, th5));
            }
        }
    }

    public void onNext(T t10) {
        CompositeException compositeException;
        if (!this.f90594c) {
            if (this.f90593b == null) {
                b();
            } else if (t10 == null) {
                NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                try {
                    this.f90593b.cancel();
                    onError(nullPointerException);
                } catch (Throwable th2) {
                    a.b(th2);
                    compositeException = new CompositeException(nullPointerException, th2);
                    onError(compositeException);
                }
            } else {
                try {
                    this.f90592a.onNext(t10);
                } catch (Throwable th3) {
                    a.b(th3);
                    compositeException = new CompositeException(th, th3);
                    onError(compositeException);
                }
            }
        }
    }

    public void onSubscribe(q qVar) {
        if (SubscriptionHelper.validate(this.f90593b, qVar)) {
            this.f90593b = qVar;
            try {
                this.f90592a.onSubscribe(this);
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(new CompositeException(th, th2));
            }
        }
    }

    public void request(long j10) {
        try {
            this.f90593b.request(j10);
        } catch (Throwable th2) {
            a.b(th2);
            io.reactivex.plugins.a.Y(new CompositeException(th, th2));
        }
    }
}
