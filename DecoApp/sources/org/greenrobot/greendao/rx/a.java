package org.greenrobot.greendao.rx;

import java.util.concurrent.Callable;
import org.greenrobot.greendao.annotation.apihint.Experimental;
import org.greenrobot.greendao.annotation.apihint.Internal;
import rx.Observable;
import rx.Scheduler;

@Internal
class a {

    /* renamed from: a  reason: collision with root package name */
    protected final Scheduler f102784a;

    a() {
        this.f102784a = null;
    }

    @Experimental
    a(Scheduler scheduler) {
        this.f102784a = scheduler;
    }

    @Experimental
    public Scheduler a() {
        return this.f102784a;
    }

    /* access modifiers changed from: protected */
    public <R> Observable<R> b(Callable<R> callable) {
        return c(e.a(callable));
    }

    /* access modifiers changed from: protected */
    public <R> Observable<R> c(Observable<R> observable) {
        Scheduler scheduler = this.f102784a;
        return scheduler != null ? observable.subscribeOn(scheduler) : observable;
    }
}
