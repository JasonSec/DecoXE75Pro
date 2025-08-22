package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.subscribers.BoundedSubscriber;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.c;
import io.reactivex.internal.util.d;
import ol.a;
import ol.g;
import org.reactivestreams.o;

public final class h {
    private h() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void a(o<? extends T> oVar) {
        d dVar = new d();
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(Functions.h(), dVar, dVar, Functions.f87970l);
        oVar.subscribe(lambdaSubscriber);
        c.a(dVar, lambdaSubscriber);
        Throwable th2 = dVar.f90341a;
        if (th2 != null) {
            throw ExceptionHelper.f(th2);
        }
    }

    public static <T> void b(o<? extends T> oVar, g<? super T> gVar, g<? super Throwable> gVar2, a aVar) {
        io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        io.reactivex.internal.functions.a.g(gVar2, "onError is null");
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        d(oVar, new LambdaSubscriber(gVar, gVar2, aVar, Functions.f87970l));
    }

    public static <T> void c(o<? extends T> oVar, g<? super T> gVar, g<? super Throwable> gVar2, a aVar, int i10) {
        io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        io.reactivex.internal.functions.a.g(gVar2, "onError is null");
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        io.reactivex.internal.functions.a.h(i10, "number > 0 required");
        d(oVar, new BoundedSubscriber(gVar, gVar2, aVar, Functions.d(i10), i10));
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0013 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x0014 A[Catch:{ InterruptedException -> 0x003a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> void d(org.reactivestreams.o<? extends T> r3, org.reactivestreams.p<? super T> r4) {
        /*
            java.util.concurrent.LinkedBlockingQueue r0 = new java.util.concurrent.LinkedBlockingQueue
            r0.<init>()
            io.reactivex.internal.subscribers.BlockingSubscriber r1 = new io.reactivex.internal.subscribers.BlockingSubscriber
            r1.<init>(r0)
            r3.subscribe(r1)
        L_0x000d:
            boolean r3 = r1.isCancelled()     // Catch:{ InterruptedException -> 0x003a }
            if (r3 == 0) goto L_0x0014
            goto L_0x0041
        L_0x0014:
            java.lang.Object r3 = r0.poll()     // Catch:{ InterruptedException -> 0x003a }
            if (r3 != 0) goto L_0x0028
            boolean r3 = r1.isCancelled()     // Catch:{ InterruptedException -> 0x003a }
            if (r3 == 0) goto L_0x0021
            goto L_0x0041
        L_0x0021:
            io.reactivex.internal.util.c.b()     // Catch:{ InterruptedException -> 0x003a }
            java.lang.Object r3 = r0.take()     // Catch:{ InterruptedException -> 0x003a }
        L_0x0028:
            boolean r2 = r1.isCancelled()     // Catch:{ InterruptedException -> 0x003a }
            if (r2 == 0) goto L_0x002f
            goto L_0x0041
        L_0x002f:
            java.lang.Object r2 = io.reactivex.internal.subscribers.BlockingSubscriber.TERMINATED     // Catch:{ InterruptedException -> 0x003a }
            if (r3 == r2) goto L_0x0041
            boolean r3 = io.reactivex.internal.util.NotificationLite.acceptFull((java.lang.Object) r3, r4)     // Catch:{ InterruptedException -> 0x003a }
            if (r3 == 0) goto L_0x000d
            goto L_0x0041
        L_0x003a:
            r3 = move-exception
            r1.cancel()
            r4.onError(r3)
        L_0x0041:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.h.d(org.reactivestreams.o, org.reactivestreams.p):void");
    }
}
