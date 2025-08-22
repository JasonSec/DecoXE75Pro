package org.greenrobot.greendao.rx;

import java.util.concurrent.Callable;
import org.greenrobot.greendao.annotation.apihint.Internal;
import rx.Observable;
import rx.functions.Func0;

@Internal
class e {

    class a implements Func0<Observable<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Callable f102838a;

        a(Callable callable) {
            this.f102838a = callable;
        }

        /* renamed from: b */
        public Observable<T> a() {
            try {
                return Observable.just(this.f102838a.call());
            } catch (Exception e10) {
                return Observable.error(e10);
            }
        }
    }

    e() {
    }

    @Internal
    static <T> Observable<T> a(Callable<T> callable) {
        return Observable.defer(new a(callable));
    }
}
