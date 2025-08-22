package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.g;
import io.reactivex.internal.operators.completable.s;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public final class t extends a {

    /* renamed from: a  reason: collision with root package name */
    final Iterable<? extends g> f88148a;

    public t(Iterable<? extends g> iterable) {
        this.f88148a = iterable;
    }

    public void M0(d dVar) {
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        dVar.onSubscribe(aVar);
        try {
            Iterator it2 = (Iterator) io.reactivex.internal.functions.a.g(this.f88148a.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            AtomicThrowable atomicThrowable = new AtomicThrowable();
            while (!aVar.isDisposed()) {
                try {
                    if (!it2.hasNext()) {
                        if (atomicInteger.decrementAndGet() == 0) {
                            Throwable terminate = atomicThrowable.terminate();
                            if (terminate == null) {
                                dVar.onComplete();
                                return;
                            } else {
                                dVar.onError(terminate);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else if (!aVar.isDisposed()) {
                        g gVar = (g) io.reactivex.internal.functions.a.g(it2.next(), "The iterator returned a null CompletableSource");
                        if (!aVar.isDisposed()) {
                            atomicInteger.getAndIncrement();
                            gVar.e(new s.a(dVar, aVar, atomicThrowable, atomicInteger));
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    atomicThrowable.addThrowable(th2);
                }
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            dVar.onError(th3);
        }
    }
}
