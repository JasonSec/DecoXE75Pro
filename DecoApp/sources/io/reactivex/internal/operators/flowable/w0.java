package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.j;
import java.util.concurrent.Callable;
import ol.o;
import org.reactivestreams.p;

public final class w0 {

    static final class a<T, R> extends j<R> {

        /* renamed from: b  reason: collision with root package name */
        final T f88863b;

        /* renamed from: c  reason: collision with root package name */
        final o<? super T, ? extends org.reactivestreams.o<? extends R>> f88864c;

        a(T t10, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar) {
            this.f88863b = t10;
            this.f88864c = oVar;
        }

        public void l6(p<? super R> pVar) {
            try {
                org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.f88864c.apply(this.f88863b), "The mapper returned a null Publisher");
                if (oVar instanceof Callable) {
                    try {
                        Object call = ((Callable) oVar).call();
                        if (call == null) {
                            EmptySubscription.complete(pVar);
                        } else {
                            pVar.onSubscribe(new ScalarSubscription(pVar, call));
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        EmptySubscription.error(th2, pVar);
                    }
                } else {
                    oVar.subscribe(pVar);
                }
            } catch (Throwable th3) {
                EmptySubscription.error(th3, pVar);
            }
        }
    }

    private w0() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> j<U> a(T t10, o<? super T, ? extends org.reactivestreams.o<? extends U>> oVar) {
        return io.reactivex.plugins.a.P(new a(t10, oVar));
    }

    public static <T, R> boolean b(org.reactivestreams.o<T> oVar, p<? super R> pVar, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar2) {
        if (!(oVar instanceof Callable)) {
            return false;
        }
        try {
            Object call = ((Callable) oVar).call();
            if (call == null) {
                EmptySubscription.complete(pVar);
                return true;
            }
            org.reactivestreams.o oVar3 = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(oVar2.apply(call), "The mapper returned a null Publisher");
            if (oVar3 instanceof Callable) {
                Object call2 = ((Callable) oVar3).call();
                if (call2 == null) {
                    EmptySubscription.complete(pVar);
                    return true;
                }
                pVar.onSubscribe(new ScalarSubscription(pVar, call2));
            } else {
                oVar3.subscribe(pVar);
            }
            return true;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
            return true;
        }
    }
}
