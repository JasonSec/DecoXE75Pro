package io.reactivex.android.plugins;

import io.reactivex.h0;
import java.util.concurrent.Callable;
import ol.o;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile o<Callable<h0>, h0> f87925a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile o<h0, h0> f87926b;

    private a() {
        throw new AssertionError("No instances.");
    }

    static <T, R> R a(o<T, R> oVar, T t10) {
        try {
            return oVar.apply(t10);
        } catch (Throwable th2) {
            throw io.reactivex.exceptions.a.a(th2);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [ol.o<java.util.concurrent.Callable<io.reactivex.h0>, io.reactivex.h0>, ol.o] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static io.reactivex.h0 b(ol.o<java.util.concurrent.Callable<io.reactivex.h0>, io.reactivex.h0> r0, java.util.concurrent.Callable<io.reactivex.h0> r1) {
        /*
            java.lang.Object r0 = a(r0, r1)
            io.reactivex.h0 r0 = (io.reactivex.h0) r0
            if (r0 == 0) goto L_0x0009
            return r0
        L_0x0009:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Scheduler Callable returned null"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.android.plugins.a.b(ol.o, java.util.concurrent.Callable):io.reactivex.h0");
    }

    static h0 c(Callable<h0> callable) {
        try {
            h0 call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th2) {
            throw io.reactivex.exceptions.a.a(th2);
        }
    }

    public static o<Callable<h0>, h0> d() {
        return f87925a;
    }

    public static o<h0, h0> e() {
        return f87926b;
    }

    public static h0 f(Callable<h0> callable) {
        if (callable != null) {
            o<Callable<h0>, h0> oVar = f87925a;
            return oVar == null ? c(callable) : b(oVar, callable);
        }
        throw new NullPointerException("scheduler == null");
    }

    public static h0 g(h0 h0Var) {
        if (h0Var != null) {
            o oVar = f87926b;
            return oVar == null ? h0Var : (h0) a(oVar, h0Var);
        }
        throw new NullPointerException("scheduler == null");
    }

    public static void h() {
        i((o<Callable<h0>, h0>) null);
        j((o<h0, h0>) null);
    }

    public static void i(o<Callable<h0>, h0> oVar) {
        f87925a = oVar;
    }

    public static void j(o<h0, h0> oVar) {
        f87926b = oVar;
    }
}
