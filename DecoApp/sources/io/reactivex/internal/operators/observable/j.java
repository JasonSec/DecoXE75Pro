package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.internal.util.d;
import ol.a;
import ol.g;

public final class j {
    private j() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void a(e0<? extends T> e0Var) {
        d dVar = new d();
        LambdaObserver lambdaObserver = new LambdaObserver(Functions.h(), dVar, dVar, Functions.h());
        e0Var.subscribe(lambdaObserver);
        c.a(dVar, lambdaObserver);
        Throwable th2 = dVar.f90341a;
        if (th2 != null) {
            throw ExceptionHelper.f(th2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> void b(io.reactivex.e0<? extends T> r3, io.reactivex.g0<? super T> r4) {
        /*
            java.util.concurrent.LinkedBlockingQueue r0 = new java.util.concurrent.LinkedBlockingQueue
            r0.<init>()
            io.reactivex.internal.observers.BlockingObserver r1 = new io.reactivex.internal.observers.BlockingObserver
            r1.<init>(r0)
            r4.onSubscribe(r1)
            r3.subscribe(r1)
        L_0x0010:
            boolean r3 = r1.isDisposed()
            if (r3 == 0) goto L_0x0017
            goto L_0x003a
        L_0x0017:
            java.lang.Object r3 = r0.poll()
            if (r3 != 0) goto L_0x002a
            java.lang.Object r3 = r0.take()     // Catch:{ InterruptedException -> 0x0022 }
            goto L_0x002a
        L_0x0022:
            r3 = move-exception
            r1.dispose()
            r4.onError(r3)
            return
        L_0x002a:
            boolean r2 = r1.isDisposed()
            if (r2 != 0) goto L_0x003a
            java.lang.Object r2 = io.reactivex.internal.observers.BlockingObserver.TERMINATED
            if (r3 == r2) goto L_0x003a
            boolean r3 = io.reactivex.internal.util.NotificationLite.acceptFull((java.lang.Object) r3, r4)
            if (r3 == 0) goto L_0x0010
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.j.b(io.reactivex.e0, io.reactivex.g0):void");
    }

    public static <T> void c(e0<? extends T> e0Var, g<? super T> gVar, g<? super Throwable> gVar2, a aVar) {
        io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        io.reactivex.internal.functions.a.g(gVar2, "onError is null");
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        b(e0Var, new LambdaObserver(gVar, gVar2, aVar, Functions.h()));
    }
}
