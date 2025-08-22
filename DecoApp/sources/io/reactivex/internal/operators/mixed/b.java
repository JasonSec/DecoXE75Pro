package io.reactivex.internal.operators.mixed;

import io.reactivex.d;
import io.reactivex.g;
import io.reactivex.g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import io.reactivex.o0;
import io.reactivex.w;
import java.util.concurrent.Callable;
import ol.o;

final class b {
    private b() {
        throw new IllegalStateException("No instances!");
    }

    static <T> boolean a(Object obj, o<? super T, ? extends g> oVar, d dVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object call = ((Callable) obj).call();
            g gVar = call != null ? (g) a.g(oVar.apply(call), "The mapper returned a null CompletableSource") : null;
            if (gVar == null) {
                EmptyDisposable.complete(dVar);
            } else {
                gVar.e(dVar);
            }
            return true;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, dVar);
            return true;
        }
    }

    static <T, R> boolean b(Object obj, o<? super T, ? extends w<? extends R>> oVar, g0<? super R> g0Var) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object call = ((Callable) obj).call();
            w wVar = call != null ? (w) a.g(oVar.apply(call), "The mapper returned a null MaybeSource") : null;
            if (wVar == null) {
                EmptyDisposable.complete((g0<?>) g0Var);
            } else {
                wVar.a(MaybeToObservable.f(g0Var));
            }
            return true;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
            return true;
        }
    }

    static <T, R> boolean c(Object obj, o<? super T, ? extends o0<? extends R>> oVar, g0<? super R> g0Var) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object call = ((Callable) obj).call();
            o0 o0Var = call != null ? (o0) a.g(oVar.apply(call), "The mapper returned a null SingleSource") : null;
            if (o0Var == null) {
                EmptyDisposable.complete((g0<?>) g0Var);
            } else {
                o0Var.a(SingleToObservable.f(g0Var));
            }
            return true;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
            return true;
        }
    }
}
