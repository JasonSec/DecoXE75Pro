package io.reactivex.schedulers;

import io.reactivex.annotations.Experimental;
import io.reactivex.annotations.NonNull;
import io.reactivex.h0;
import io.reactivex.internal.schedulers.ExecutorScheduler;
import io.reactivex.internal.schedulers.j;
import io.reactivex.internal.schedulers.k;
import io.reactivex.internal.schedulers.l;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class b {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    static final h0 f90495a = io.reactivex.plugins.a.J(new h());
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    static final h0 f90496b = io.reactivex.plugins.a.G(new C0564b());
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    static final h0 f90497c = io.reactivex.plugins.a.H(new c());
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    static final h0 f90498d = l.b();
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    static final h0 f90499e = io.reactivex.plugins.a.I(new f());

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final h0 f90500a = new io.reactivex.internal.schedulers.a();

        a() {
        }
    }

    /* renamed from: io.reactivex.schedulers.b$b  reason: collision with other inner class name */
    static final class C0564b implements Callable<h0> {
        C0564b() {
        }

        /* renamed from: a */
        public h0 call() throws Exception {
            return a.f90500a;
        }
    }

    static final class c implements Callable<h0> {
        c() {
        }

        /* renamed from: a */
        public h0 call() throws Exception {
            return d.f90501a;
        }
    }

    static final class d {

        /* renamed from: a  reason: collision with root package name */
        static final h0 f90501a = new io.reactivex.internal.schedulers.e();

        d() {
        }
    }

    static final class e {

        /* renamed from: a  reason: collision with root package name */
        static final h0 f90502a = new io.reactivex.internal.schedulers.f();

        e() {
        }
    }

    static final class f implements Callable<h0> {
        f() {
        }

        /* renamed from: a */
        public h0 call() throws Exception {
            return e.f90502a;
        }
    }

    static final class g {

        /* renamed from: a  reason: collision with root package name */
        static final h0 f90503a = new k();

        g() {
        }
    }

    static final class h implements Callable<h0> {
        h() {
        }

        /* renamed from: a */
        public h0 call() throws Exception {
            return g.f90503a;
        }
    }

    private b() {
        throw new IllegalStateException("No instances!");
    }

    @NonNull
    public static h0 a() {
        return io.reactivex.plugins.a.X(f90496b);
    }

    @NonNull
    public static h0 b(@NonNull Executor executor) {
        return new ExecutorScheduler(executor, false);
    }

    @NonNull
    @Experimental
    public static h0 c(@NonNull Executor executor, boolean z10) {
        return new ExecutorScheduler(executor, z10);
    }

    @NonNull
    public static h0 d() {
        return io.reactivex.plugins.a.Z(f90497c);
    }

    @NonNull
    public static h0 e() {
        return io.reactivex.plugins.a.a0(f90499e);
    }

    public static void f() {
        a().shutdown();
        d().shutdown();
        e().shutdown();
        g().shutdown();
        i().shutdown();
        j.d();
    }

    @NonNull
    public static h0 g() {
        return io.reactivex.plugins.a.c0(f90495a);
    }

    public static void h() {
        a().start();
        d().start();
        e().start();
        g().start();
        i().start();
        j.e();
    }

    @NonNull
    public static h0 i() {
        return f90498d;
    }
}
