package io.reactivex.plugins;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.d;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.i0;
import io.reactivex.internal.schedulers.f;
import io.reactivex.internal.schedulers.k;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.z;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import ol.c;
import ol.e;
import ol.g;
import ol.o;
import org.reactivestreams.p;

public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    static volatile g<? super Throwable> f90396a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    static volatile o<? super Runnable, ? extends Runnable> f90397b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    static volatile o<? super Callable<h0>, ? extends h0> f90398c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    static volatile o<? super Callable<h0>, ? extends h0> f90399d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    static volatile o<? super Callable<h0>, ? extends h0> f90400e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    static volatile o<? super Callable<h0>, ? extends h0> f90401f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    static volatile o<? super h0, ? extends h0> f90402g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    static volatile o<? super h0, ? extends h0> f90403h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    static volatile o<? super h0, ? extends h0> f90404i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    static volatile o<? super h0, ? extends h0> f90405j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    static volatile o<? super j, ? extends j> f90406k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    static volatile o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a> f90407l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    static volatile o<? super z, ? extends z> f90408m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    static volatile o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a> f90409n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    static volatile o<? super q, ? extends q> f90410o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    static volatile o<? super i0, ? extends i0> f90411p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    static volatile o<? super io.reactivex.a, ? extends io.reactivex.a> f90412q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    static volatile o<? super io.reactivex.parallel.a, ? extends io.reactivex.parallel.a> f90413r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    static volatile c<? super j, ? super p, ? extends p> f90414s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    static volatile c<? super q, ? super t, ? extends t> f90415t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    static volatile c<? super z, ? super g0, ? extends g0> f90416u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    static volatile c<? super i0, ? super l0, ? extends l0> f90417v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    static volatile c<? super io.reactivex.a, ? super d, ? extends d> f90418w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    static volatile e f90419x;

    /* renamed from: y  reason: collision with root package name */
    static volatile boolean f90420y;

    /* renamed from: z  reason: collision with root package name */
    static volatile boolean f90421z;

    private a() {
        throw new IllegalStateException("No instances!");
    }

    @Nullable
    public static c<? super z, ? super g0, ? extends g0> A() {
        return f90416u;
    }

    public static void A0(@Nullable c<? super q, t, ? extends t> cVar) {
        if (!f90420y) {
            f90415t = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super io.reactivex.parallel.a, ? extends io.reactivex.parallel.a> B() {
        return f90413r;
    }

    public static void B0(@Nullable o<? super z, ? extends z> oVar) {
        if (!f90420y) {
            f90408m = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super i0, ? extends i0> C() {
        return f90411p;
    }

    public static void C0(@Nullable c<? super z, ? super g0, ? extends g0> cVar) {
        if (!f90420y) {
            f90416u = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static c<? super i0, ? super l0, ? extends l0> D() {
        return f90417v;
    }

    public static void D0(@Nullable o<? super io.reactivex.parallel.a, ? extends io.reactivex.parallel.a> oVar) {
        if (!f90420y) {
            f90413r = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super Runnable, ? extends Runnable> E() {
        return f90397b;
    }

    public static void E0(@Nullable o<? super i0, ? extends i0> oVar) {
        if (!f90420y) {
            f90411p = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super h0, ? extends h0> F() {
        return f90403h;
    }

    public static void F0(@Nullable c<? super i0, ? super l0, ? extends l0> cVar) {
        if (!f90420y) {
            f90417v = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @NonNull
    public static h0 G(@NonNull Callable<h0> callable) {
        io.reactivex.internal.functions.a.g(callable, "Scheduler Callable can't be null");
        o<? super Callable<h0>, ? extends h0> oVar = f90398c;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    public static void G0(@Nullable o<? super Runnable, ? extends Runnable> oVar) {
        if (!f90420y) {
            f90397b = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @NonNull
    public static h0 H(@NonNull Callable<h0> callable) {
        io.reactivex.internal.functions.a.g(callable, "Scheduler Callable can't be null");
        o<? super Callable<h0>, ? extends h0> oVar = f90400e;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    public static void H0(@Nullable o<? super h0, ? extends h0> oVar) {
        if (!f90420y) {
            f90403h = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @NonNull
    public static h0 I(@NonNull Callable<h0> callable) {
        io.reactivex.internal.functions.a.g(callable, "Scheduler Callable can't be null");
        o<? super Callable<h0>, ? extends h0> oVar = f90401f;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    static void I0(@NonNull Throwable th2) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
    }

    @NonNull
    public static h0 J(@NonNull Callable<h0> callable) {
        io.reactivex.internal.functions.a.g(callable, "Scheduler Callable can't be null");
        o<? super Callable<h0>, ? extends h0> oVar = f90399d;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    static void J0() {
        f90420y = false;
    }

    static boolean K(Throwable th2) {
        return (th2 instanceof OnErrorNotImplementedException) || (th2 instanceof MissingBackpressureException) || (th2 instanceof IllegalStateException) || (th2 instanceof NullPointerException) || (th2 instanceof IllegalArgumentException) || (th2 instanceof CompositeException);
    }

    public static boolean L() {
        return f90421z;
    }

    public static boolean M() {
        return f90420y;
    }

    public static void N() {
        f90420y = true;
    }

    @NonNull
    public static io.reactivex.a O(@NonNull io.reactivex.a aVar) {
        o<? super io.reactivex.a, ? extends io.reactivex.a> oVar = f90412q;
        return oVar != null ? (io.reactivex.a) b(oVar, aVar) : aVar;
    }

    @NonNull
    public static <T> j<T> P(@NonNull j<T> jVar) {
        o<? super j, ? extends j> oVar = f90406k;
        return oVar != null ? (j) b(oVar, jVar) : jVar;
    }

    @NonNull
    public static <T> q<T> Q(@NonNull q<T> qVar) {
        o<? super q, ? extends q> oVar = f90410o;
        return oVar != null ? (q) b(oVar, qVar) : qVar;
    }

    @NonNull
    public static <T> z<T> R(@NonNull z<T> zVar) {
        o<? super z, ? extends z> oVar = f90408m;
        return oVar != null ? (z) b(oVar, zVar) : zVar;
    }

    @NonNull
    public static <T> i0<T> S(@NonNull i0<T> i0Var) {
        o<? super i0, ? extends i0> oVar = f90411p;
        return oVar != null ? (i0) b(oVar, i0Var) : i0Var;
    }

    @NonNull
    public static <T> io.reactivex.flowables.a<T> T(@NonNull io.reactivex.flowables.a<T> aVar) {
        o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a> oVar = f90407l;
        return oVar != null ? (io.reactivex.flowables.a) b(oVar, aVar) : aVar;
    }

    @NonNull
    public static <T> io.reactivex.observables.a<T> U(@NonNull io.reactivex.observables.a<T> aVar) {
        o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a> oVar = f90409n;
        return oVar != null ? (io.reactivex.observables.a) b(oVar, aVar) : aVar;
    }

    @NonNull
    public static <T> io.reactivex.parallel.a<T> V(@NonNull io.reactivex.parallel.a<T> aVar) {
        o<? super io.reactivex.parallel.a, ? extends io.reactivex.parallel.a> oVar = f90413r;
        return oVar != null ? (io.reactivex.parallel.a) b(oVar, aVar) : aVar;
    }

    public static boolean W() {
        e eVar = f90419x;
        if (eVar == null) {
            return false;
        }
        try {
            return eVar.a();
        } catch (Throwable th2) {
            throw ExceptionHelper.f(th2);
        }
    }

    @NonNull
    public static h0 X(@NonNull h0 h0Var) {
        o<? super h0, ? extends h0> oVar = f90402g;
        return oVar == null ? h0Var : (h0) b(oVar, h0Var);
    }

    public static void Y(@NonNull Throwable th2) {
        g<? super Throwable> gVar = f90396a;
        if (th2 == null) {
            th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!K(th2)) {
            th2 = new UndeliverableException(th2);
        }
        if (gVar != null) {
            try {
                gVar.accept(th2);
                return;
            } catch (Throwable th3) {
                th3.printStackTrace();
                I0(th3);
            }
        }
        th2.printStackTrace();
        I0(th2);
    }

    @NonNull
    public static h0 Z(@NonNull h0 h0Var) {
        o<? super h0, ? extends h0> oVar = f90404i;
        return oVar == null ? h0Var : (h0) b(oVar, h0Var);
    }

    @NonNull
    static <T, U, R> R a(@NonNull c<T, U, R> cVar, @NonNull T t10, @NonNull U u10) {
        try {
            return cVar.apply(t10, u10);
        } catch (Throwable th2) {
            throw ExceptionHelper.f(th2);
        }
    }

    @NonNull
    public static h0 a0(@NonNull h0 h0Var) {
        o<? super h0, ? extends h0> oVar = f90405j;
        return oVar == null ? h0Var : (h0) b(oVar, h0Var);
    }

    @NonNull
    static <T, R> R b(@NonNull o<T, R> oVar, @NonNull T t10) {
        try {
            return oVar.apply(t10);
        } catch (Throwable th2) {
            throw ExceptionHelper.f(th2);
        }
    }

    @NonNull
    public static Runnable b0(@NonNull Runnable runnable) {
        io.reactivex.internal.functions.a.g(runnable, "run is null");
        o<? super Runnable, ? extends Runnable> oVar = f90397b;
        return oVar == null ? runnable : (Runnable) b(oVar, runnable);
    }

    @NonNull
    static h0 c(@NonNull o<? super Callable<h0>, ? extends h0> oVar, Callable<h0> callable) {
        return (h0) io.reactivex.internal.functions.a.g(b(oVar, callable), "Scheduler Callable result can't be null");
    }

    @NonNull
    public static h0 c0(@NonNull h0 h0Var) {
        o<? super h0, ? extends h0> oVar = f90403h;
        return oVar == null ? h0Var : (h0) b(oVar, h0Var);
    }

    @NonNull
    static h0 d(@NonNull Callable<h0> callable) {
        try {
            return (h0) io.reactivex.internal.functions.a.g(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th2) {
            throw ExceptionHelper.f(th2);
        }
    }

    @NonNull
    public static d d0(@NonNull io.reactivex.a aVar, @NonNull d dVar) {
        c<? super io.reactivex.a, ? super d, ? extends d> cVar = f90418w;
        return cVar != null ? (d) a(cVar, aVar, dVar) : dVar;
    }

    @NonNull
    public static h0 e(@NonNull ThreadFactory threadFactory) {
        return new io.reactivex.internal.schedulers.a((ThreadFactory) io.reactivex.internal.functions.a.g(threadFactory, "threadFactory is null"));
    }

    @NonNull
    public static <T> t<? super T> e0(@NonNull q<T> qVar, @NonNull t<? super T> tVar) {
        c<? super q, ? super t, ? extends t> cVar = f90415t;
        return cVar != null ? (t) a(cVar, qVar, tVar) : tVar;
    }

    @NonNull
    public static h0 f(@NonNull ThreadFactory threadFactory) {
        return new io.reactivex.internal.schedulers.e((ThreadFactory) io.reactivex.internal.functions.a.g(threadFactory, "threadFactory is null"));
    }

    @NonNull
    public static <T> g0<? super T> f0(@NonNull z<T> zVar, @NonNull g0<? super T> g0Var) {
        c<? super z, ? super g0, ? extends g0> cVar = f90416u;
        return cVar != null ? (g0) a(cVar, zVar, g0Var) : g0Var;
    }

    @NonNull
    public static h0 g(@NonNull ThreadFactory threadFactory) {
        return new f((ThreadFactory) io.reactivex.internal.functions.a.g(threadFactory, "threadFactory is null"));
    }

    @NonNull
    public static <T> l0<? super T> g0(@NonNull i0<T> i0Var, @NonNull l0<? super T> l0Var) {
        c<? super i0, ? super l0, ? extends l0> cVar = f90417v;
        return cVar != null ? (l0) a(cVar, i0Var, l0Var) : l0Var;
    }

    @NonNull
    public static h0 h(@NonNull ThreadFactory threadFactory) {
        return new k((ThreadFactory) io.reactivex.internal.functions.a.g(threadFactory, "threadFactory is null"));
    }

    @NonNull
    public static <T> p<? super T> h0(@NonNull j<T> jVar, @NonNull p<? super T> pVar) {
        c<? super j, ? super p, ? extends p> cVar = f90414s;
        return cVar != null ? (p) a(cVar, jVar, pVar) : pVar;
    }

    @Nullable
    public static o<? super h0, ? extends h0> i() {
        return f90402g;
    }

    public static void i0() {
        k0((g<? super Throwable>) null);
        G0((o<? super Runnable, ? extends Runnable>) null);
        j0((o<? super h0, ? extends h0>) null);
        m0((o<? super Callable<h0>, ? extends h0>) null);
        q0((o<? super h0, ? extends h0>) null);
        n0((o<? super Callable<h0>, ? extends h0>) null);
        H0((o<? super h0, ? extends h0>) null);
        p0((o<? super Callable<h0>, ? extends h0>) null);
        r0((o<? super h0, ? extends h0>) null);
        o0((o<? super Callable<h0>, ? extends h0>) null);
        x0((o<? super j, ? extends j>) null);
        y0((c<? super j, ? super p, ? extends p>) null);
        B0((o<? super z, ? extends z>) null);
        C0((c<? super z, ? super g0, ? extends g0>) null);
        E0((o<? super i0, ? extends i0>) null);
        F0((c<? super i0, ? super l0, ? extends l0>) null);
        t0((o<? super io.reactivex.a, ? extends io.reactivex.a>) null);
        u0((c<? super io.reactivex.a, ? super d, ? extends d>) null);
        v0((o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a>) null);
        w0((o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a>) null);
        z0((o<? super q, ? extends q>) null);
        A0((c<? super q, t, ? extends t>) null);
        D0((o<? super io.reactivex.parallel.a, ? extends io.reactivex.parallel.a>) null);
        l0(false);
        s0((e) null);
    }

    @Nullable
    public static g<? super Throwable> j() {
        return f90396a;
    }

    public static void j0(@Nullable o<? super h0, ? extends h0> oVar) {
        if (!f90420y) {
            f90402g = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super Callable<h0>, ? extends h0> k() {
        return f90398c;
    }

    public static void k0(@Nullable g<? super Throwable> gVar) {
        if (!f90420y) {
            f90396a = gVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super Callable<h0>, ? extends h0> l() {
        return f90400e;
    }

    public static void l0(boolean z10) {
        if (!f90420y) {
            f90421z = z10;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super Callable<h0>, ? extends h0> m() {
        return f90401f;
    }

    public static void m0(@Nullable o<? super Callable<h0>, ? extends h0> oVar) {
        if (!f90420y) {
            f90398c = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super Callable<h0>, ? extends h0> n() {
        return f90399d;
    }

    public static void n0(@Nullable o<? super Callable<h0>, ? extends h0> oVar) {
        if (!f90420y) {
            f90400e = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super h0, ? extends h0> o() {
        return f90404i;
    }

    public static void o0(@Nullable o<? super Callable<h0>, ? extends h0> oVar) {
        if (!f90420y) {
            f90401f = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super h0, ? extends h0> p() {
        return f90405j;
    }

    public static void p0(@Nullable o<? super Callable<h0>, ? extends h0> oVar) {
        if (!f90420y) {
            f90399d = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static e q() {
        return f90419x;
    }

    public static void q0(@Nullable o<? super h0, ? extends h0> oVar) {
        if (!f90420y) {
            f90404i = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super io.reactivex.a, ? extends io.reactivex.a> r() {
        return f90412q;
    }

    public static void r0(@Nullable o<? super h0, ? extends h0> oVar) {
        if (!f90420y) {
            f90405j = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static c<? super io.reactivex.a, ? super d, ? extends d> s() {
        return f90418w;
    }

    public static void s0(@Nullable e eVar) {
        if (!f90420y) {
            f90419x = eVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a> t() {
        return f90407l;
    }

    public static void t0(@Nullable o<? super io.reactivex.a, ? extends io.reactivex.a> oVar) {
        if (!f90420y) {
            f90412q = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a> u() {
        return f90409n;
    }

    public static void u0(@Nullable c<? super io.reactivex.a, ? super d, ? extends d> cVar) {
        if (!f90420y) {
            f90418w = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super j, ? extends j> v() {
        return f90406k;
    }

    public static void v0(@Nullable o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a> oVar) {
        if (!f90420y) {
            f90407l = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static c<? super j, ? super p, ? extends p> w() {
        return f90414s;
    }

    public static void w0(@Nullable o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a> oVar) {
        if (!f90420y) {
            f90409n = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super q, ? extends q> x() {
        return f90410o;
    }

    public static void x0(@Nullable o<? super j, ? extends j> oVar) {
        if (!f90420y) {
            f90406k = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static c<? super q, ? super t, ? extends t> y() {
        return f90415t;
    }

    public static void y0(@Nullable c<? super j, ? super p, ? extends p> cVar) {
        if (!f90420y) {
            f90414s = cVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    @Nullable
    public static o<? super z, ? extends z> z() {
        return f90408m;
    }

    public static void z0(@Nullable o<? super q, ? extends q> oVar) {
        if (!f90420y) {
            f90410o = oVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }
}
