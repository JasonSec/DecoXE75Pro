package org.greenrobot.greendao.rx;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import org.greenrobot.greendao.annotation.apihint.Experimental;
import org.greenrobot.greendao.query.i;
import org.greenrobot.greendao.query.j;
import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;
import rx.exceptions.Exceptions;

@Experimental
public class c<T> extends a {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final j<T> f102829b;

    class a implements Callable<List<T>> {
        a() {
        }

        public List<T> call() throws Exception {
            return c.this.f102829b.l().n();
        }
    }

    class b implements Callable<T> {
        b() {
        }

        public T call() throws Exception {
            return c.this.f102829b.l().u();
        }
    }

    /* renamed from: org.greenrobot.greendao.rx.c$c  reason: collision with other inner class name */
    class C0700c implements Observable.OnSubscribe<T> {
        C0700c() {
        }

        /* renamed from: b */
        public void a(Subscriber<? super T> subscriber) {
            i q10;
            try {
                q10 = c.this.f102829b.l().q();
                Iterator it2 = q10.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (subscriber.isUnsubscribed()) {
                            break;
                        }
                        subscriber.onNext(next);
                    }
                }
                q10.close();
                if (!subscriber.isUnsubscribed()) {
                    subscriber.onCompleted();
                }
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                subscriber.onError(th2);
            }
        }
    }

    public c(j<T> jVar) {
        this.f102829b = jVar;
    }

    public c(j<T> jVar, Scheduler scheduler) {
        super(scheduler);
        this.f102829b = jVar;
    }

    @Experimental
    public /* bridge */ /* synthetic */ Scheduler a() {
        return super.a();
    }

    @Experimental
    public Observable<List<T>> e() {
        return b(new a());
    }

    public Observable<T> f() {
        return c(Observable.create(new C0700c()));
    }

    @Experimental
    public Observable<T> g() {
        return b(new b());
    }
}
