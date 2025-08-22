package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.o;
import java.util.concurrent.CountDownLatch;
import org.reactivestreams.q;

public abstract class c<T> extends CountDownLatch implements o<T> {

    /* renamed from: a  reason: collision with root package name */
    T f90297a;

    /* renamed from: b  reason: collision with root package name */
    Throwable f90298b;

    /* renamed from: c  reason: collision with root package name */
    q f90299c;

    /* renamed from: d  reason: collision with root package name */
    volatile boolean f90300d;

    public c() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.c.b();
                await();
            } catch (InterruptedException e10) {
                q qVar = this.f90299c;
                this.f90299c = SubscriptionHelper.CANCELLED;
                if (qVar != null) {
                    qVar.cancel();
                }
                throw ExceptionHelper.f(e10);
            }
        }
        Throwable th2 = this.f90298b;
        if (th2 == null) {
            return this.f90297a;
        }
        throw ExceptionHelper.f(th2);
    }

    public final void onComplete() {
        countDown();
    }

    public final void onSubscribe(q qVar) {
        if (SubscriptionHelper.validate(this.f90299c, qVar)) {
            this.f90299c = qVar;
            if (!this.f90300d) {
                qVar.request(Long.MAX_VALUE);
                if (this.f90300d) {
                    this.f90299c = SubscriptionHelper.CANCELLED;
                    qVar.cancel();
                }
            }
        }
    }
}
