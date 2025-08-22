package org.greenrobot.greendao.rx;

import java.util.concurrent.Callable;
import org.greenrobot.greendao.annotation.apihint.Experimental;
import org.greenrobot.greendao.c;
import rx.Observable;
import rx.Scheduler;

@Experimental
public class d extends a {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final c f102833b;

    class a implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f102834a;

        a(Runnable runnable) {
            this.f102834a = runnable;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            d.this.f102833b.runInTx(this.f102834a);
            return null;
        }
    }

    class b implements Callable<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Callable f102836a;

        b(Callable callable) {
            this.f102836a = callable;
        }

        public T call() throws Exception {
            return d.this.f102833b.callInTx(this.f102836a);
        }
    }

    public d(c cVar) {
        this.f102833b = cVar;
    }

    public d(c cVar, Scheduler scheduler) {
        super(scheduler);
        this.f102833b = cVar;
    }

    @Experimental
    public /* bridge */ /* synthetic */ Scheduler a() {
        return super.a();
    }

    @Experimental
    public <T> Observable<T> e(Callable<T> callable) {
        return b(new b(callable));
    }

    @Experimental
    public c f() {
        return this.f102833b;
    }

    @Experimental
    public Observable<Void> g(Runnable runnable) {
        return b(new a(runnable));
    }
}
