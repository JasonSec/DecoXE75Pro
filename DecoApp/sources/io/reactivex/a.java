package io.reactivex;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.Experimental;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import io.reactivex.internal.observers.EmptyCompletableObserver;
import io.reactivex.internal.operators.completable.CompletableAndThenCompletable;
import io.reactivex.internal.operators.completable.CompletableCache;
import io.reactivex.internal.operators.completable.CompletableConcat;
import io.reactivex.internal.operators.completable.CompletableConcatArray;
import io.reactivex.internal.operators.completable.CompletableConcatIterable;
import io.reactivex.internal.operators.completable.CompletableCreate;
import io.reactivex.internal.operators.completable.CompletableDelay;
import io.reactivex.internal.operators.completable.CompletableDoFinally;
import io.reactivex.internal.operators.completable.CompletableMerge;
import io.reactivex.internal.operators.completable.CompletableMergeArray;
import io.reactivex.internal.operators.completable.CompletableMergeIterable;
import io.reactivex.internal.operators.completable.CompletableObserveOn;
import io.reactivex.internal.operators.completable.CompletableResumeNext;
import io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import io.reactivex.internal.operators.completable.CompletableTakeUntilCompletable;
import io.reactivex.internal.operators.completable.CompletableTimer;
import io.reactivex.internal.operators.completable.CompletableUsing;
import io.reactivex.internal.operators.completable.a0;
import io.reactivex.internal.operators.completable.b;
import io.reactivex.internal.operators.completable.e;
import io.reactivex.internal.operators.completable.f;
import io.reactivex.internal.operators.completable.h;
import io.reactivex.internal.operators.completable.i;
import io.reactivex.internal.operators.completable.j;
import io.reactivex.internal.operators.completable.k;
import io.reactivex.internal.operators.completable.l;
import io.reactivex.internal.operators.completable.m;
import io.reactivex.internal.operators.completable.n;
import io.reactivex.internal.operators.completable.p;
import io.reactivex.internal.operators.completable.q;
import io.reactivex.internal.operators.completable.s;
import io.reactivex.internal.operators.completable.t;
import io.reactivex.internal.operators.completable.u;
import io.reactivex.internal.operators.completable.v;
import io.reactivex.internal.operators.completable.w;
import io.reactivex.internal.operators.completable.x;
import io.reactivex.internal.operators.completable.y;
import io.reactivex.internal.operators.completable.z;
import io.reactivex.internal.operators.maybe.MaybeDelayWithCompletable;
import io.reactivex.internal.operators.mixed.CompletableAndThenObservable;
import io.reactivex.internal.operators.mixed.CompletableAndThenPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import ol.d;
import ol.g;
import ol.r;
import org.reactivestreams.o;
import pl.c;

public abstract class a implements g {
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static a A(o<? extends g> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.O(new CompletableConcat(oVar, i10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a B(g... gVarArr) {
        io.reactivex.internal.functions.a.g(gVarArr, "sources is null");
        return gVarArr.length == 0 ? w() : gVarArr.length == 1 ? k1(gVarArr[0]) : io.reactivex.plugins.a.O(new CompletableConcatArray(gVarArr));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a D(e eVar) {
        io.reactivex.internal.functions.a.g(eVar, "source is null");
        return io.reactivex.plugins.a.O(new CompletableCreate(eVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a E(Callable<? extends g> callable) {
        io.reactivex.internal.functions.a.g(callable, "completableSupplier");
        return io.reactivex.plugins.a.O(new b(callable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    private a Q(g<? super io.reactivex.disposables.b> gVar, g<? super Throwable> gVar2, ol.a aVar, ol.a aVar2, ol.a aVar3, ol.a aVar4) {
        io.reactivex.internal.functions.a.g(gVar, "onSubscribe is null");
        io.reactivex.internal.functions.a.g(gVar2, "onError is null");
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        io.reactivex.internal.functions.a.g(aVar2, "onTerminate is null");
        io.reactivex.internal.functions.a.g(aVar3, "onAfterTerminate is null");
        io.reactivex.internal.functions.a.g(aVar4, "onDispose is null");
        return io.reactivex.plugins.a.O(new w(this, gVar, gVar2, aVar, aVar2, aVar3, aVar4));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a T(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "error is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.g(th2));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a U(Callable<? extends Throwable> callable) {
        io.reactivex.internal.functions.a.g(callable, "errorSupplier is null");
        return io.reactivex.plugins.a.O(new h(callable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a V(ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "run is null");
        return io.reactivex.plugins.a.O(new i(aVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a W(Callable<?> callable) {
        io.reactivex.internal.functions.a.g(callable, "callable is null");
        return io.reactivex.plugins.a.O(new j(callable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    private a W0(long j10, TimeUnit timeUnit, h0 h0Var, g gVar) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new x(this, j10, timeUnit, h0Var, gVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a X(Future<?> future) {
        io.reactivex.internal.functions.a.g(future, "future is null");
        return V(Functions.j(future));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public static a X0(long j10, TimeUnit timeUnit) {
        return Y0(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> a Y(w<T> wVar) {
        io.reactivex.internal.functions.a.g(wVar, "maybe is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.maybe.x(wVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public static a Y0(long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new CompletableTimer(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> a Z(e0<T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "observable is null");
        return io.reactivex.plugins.a.O(new k(e0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public static <T> a a0(o<T> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "publisher is null");
        return io.reactivex.plugins.a.O(new l(oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a b0(Runnable runnable) {
        io.reactivex.internal.functions.a.g(runnable, "run is null");
        return io.reactivex.plugins.a.O(new m(runnable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> a c0(o0<T> o0Var) {
        io.reactivex.internal.functions.a.g(o0Var, "single is null");
        return io.reactivex.plugins.a.O(new n(o0Var));
    }

    private static NullPointerException c1(Throwable th2) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th2);
        return nullPointerException;
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a g0(Iterable<? extends g> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.O(new CompletableMergeIterable(iterable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a g1(g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "source is null");
        if (!(gVar instanceof a)) {
            return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.o(gVar));
        }
        throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public static a h0(o<? extends g> oVar) {
        return j0(oVar, Integer.MAX_VALUE, false);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a i(Iterable<? extends g> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.a((g[]) null, iterable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static a i0(o<? extends g> oVar, int i10) {
        return j0(oVar, i10, false);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <R> a i1(Callable<R> callable, ol.o<? super R, ? extends g> oVar, g<? super R> gVar) {
        return j1(callable, oVar, gVar, true);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a j(g... gVarArr) {
        io.reactivex.internal.functions.a.g(gVarArr, "sources is null");
        return gVarArr.length == 0 ? w() : gVarArr.length == 1 ? k1(gVarArr[0]) : io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.a(gVarArr, (Iterable<? extends g>) null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    private static a j0(o<? extends g> oVar, int i10, boolean z10) {
        io.reactivex.internal.functions.a.g(oVar, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.O(new CompletableMerge(oVar, i10, z10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <R> a j1(Callable<R> callable, ol.o<? super R, ? extends g> oVar, g<? super R> gVar, boolean z10) {
        io.reactivex.internal.functions.a.g(callable, "resourceSupplier is null");
        io.reactivex.internal.functions.a.g(oVar, "completableFunction is null");
        io.reactivex.internal.functions.a.g(gVar, "disposer is null");
        return io.reactivex.plugins.a.O(new CompletableUsing(callable, oVar, gVar, z10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a k0(g... gVarArr) {
        io.reactivex.internal.functions.a.g(gVarArr, "sources is null");
        return gVarArr.length == 0 ? w() : gVarArr.length == 1 ? k1(gVarArr[0]) : io.reactivex.plugins.a.O(new CompletableMergeArray(gVarArr));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a k1(g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "source is null");
        return gVar instanceof a ? io.reactivex.plugins.a.O((a) gVar) : io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.o(gVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a l0(g... gVarArr) {
        io.reactivex.internal.functions.a.g(gVarArr, "sources is null");
        return io.reactivex.plugins.a.O(new s(gVarArr));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a m0(Iterable<? extends g> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.O(new t(iterable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public static a n0(o<? extends g> oVar) {
        return j0(oVar, Integer.MAX_VALUE, true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static a o0(o<? extends g> oVar, int i10) {
        return j0(oVar, i10, true);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static a q0() {
        return io.reactivex.plugins.a.O(u.f88149a);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a w() {
        return io.reactivex.plugins.a.O(f.f88123a);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static a y(Iterable<? extends g> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.O(new CompletableConcatIterable(iterable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static a z(o<? extends g> oVar) {
        return A(oVar, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a A0() {
        return a0(a1().o5());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a B0(long j10) {
        return a0(a1().p5(j10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a C(g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return io.reactivex.plugins.a.O(new CompletableAndThenCompletable(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a C0(long j10, r<? super Throwable> rVar) {
        return a0(a1().q5(j10, rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a D0(d<? super Integer, ? super Throwable> dVar) {
        return a0(a1().r5(dVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a E0(r<? super Throwable> rVar) {
        return a0(a1().s5(rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final a F(long j10, TimeUnit timeUnit) {
        return H(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a F0(ol.o<? super j<Throwable>, ? extends o<?>> oVar) {
        return a0(a1().u5(oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final a G(long j10, TimeUnit timeUnit, h0 h0Var) {
        return H(j10, timeUnit, h0Var, false);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a G0(g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return B(gVar, this);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final a H(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new CompletableDelay(this, j10, timeUnit, h0Var, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <T> j<T> H0(o<T> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "other is null");
        return a1().d6(oVar);
    }

    @CheckReturnValue
    @Experimental
    @SchedulerSupport("io.reactivex:computation")
    public final a I(long j10, TimeUnit timeUnit) {
        return J(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <T> z<T> I0(z<T> zVar) {
        io.reactivex.internal.functions.a.g(zVar, "other is null");
        return zVar.concatWith((e0<? extends T>) d1());
    }

    @CheckReturnValue
    @Experimental
    @SchedulerSupport("custom")
    public final a J(long j10, TimeUnit timeUnit, h0 h0Var) {
        return Y0(j10, timeUnit, h0Var).l(this);
    }

    @SchedulerSupport("none")
    public final io.reactivex.disposables.b J0() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        e(emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a K(ol.a aVar) {
        g h10 = Functions.h();
        g h11 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return Q(h10, h11, aVar2, aVar2, aVar, aVar2);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b K0(ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(aVar);
        e(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a L(ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.O(new CompletableDoFinally(this, aVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b L0(ol.a aVar, g<? super Throwable> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "onError is null");
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(gVar, aVar);
        e(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a M(ol.a aVar) {
        g h10 = Functions.h();
        g h11 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return Q(h10, h11, aVar, aVar2, aVar2, aVar2);
    }

    /* access modifiers changed from: protected */
    public abstract void M0(d dVar);

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a N(ol.a aVar) {
        g h10 = Functions.h();
        g h11 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return Q(h10, h11, aVar2, aVar2, aVar2, aVar);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final a N0(h0 h0Var) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new CompletableSubscribeOn(this, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a O(g<? super Throwable> gVar) {
        g h10 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return Q(h10, gVar, aVar, aVar, aVar, aVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <E extends d> E O0(E e10) {
        e(e10);
        return e10;
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a P(g<? super Throwable> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "onEvent is null");
        return io.reactivex.plugins.a.O(new e(this, gVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a P0(g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return io.reactivex.plugins.a.O(new CompletableTakeUntilCompletable(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final TestObserver<Void> Q0() {
        TestObserver<Void> testObserver = new TestObserver<>();
        e(testObserver);
        return testObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a R(g<? super io.reactivex.disposables.b> gVar) {
        g h10 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return Q(gVar, h10, aVar, aVar, aVar, aVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final TestObserver<Void> R0(boolean z10) {
        TestObserver<Void> testObserver = new TestObserver<>();
        if (z10) {
            testObserver.cancel();
        }
        e(testObserver);
        return testObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a S(ol.a aVar) {
        g h10 = Functions.h();
        g h11 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return Q(h10, h11, aVar2, aVar, aVar2, aVar2);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final a S0(long j10, TimeUnit timeUnit) {
        return W0(j10, timeUnit, io.reactivex.schedulers.b.a(), (g) null);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("io.reactivex:computation")
    public final a T0(long j10, TimeUnit timeUnit, g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return W0(j10, timeUnit, io.reactivex.schedulers.b.a(), gVar);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final a U0(long j10, TimeUnit timeUnit, h0 h0Var) {
        return W0(j10, timeUnit, h0Var, (g) null);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final a V0(long j10, TimeUnit timeUnit, h0 h0Var, g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return W0(j10, timeUnit, h0Var, gVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> U Z0(ol.o<? super a, U> oVar) {
        try {
            return ((ol.o) io.reactivex.internal.functions.a.g(oVar, "converter is null")).apply(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            throw ExceptionHelper.f(th2);
        }
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <T> j<T> a1() {
        return this instanceof pl.b ? ((pl.b) this).h() : io.reactivex.plugins.a.P(new y(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <T> q<T> b1() {
        return this instanceof c ? ((c) this).d() : io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.r(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a d0() {
        return io.reactivex.plugins.a.O(new p(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <T> z<T> d1() {
        return this instanceof pl.d ? ((pl.d) this).b() : io.reactivex.plugins.a.R(new z(this));
    }

    @SchedulerSupport("none")
    public final void e(d dVar) {
        io.reactivex.internal.functions.a.g(dVar, "observer is null");
        try {
            d d02 = io.reactivex.plugins.a.d0(this, dVar);
            io.reactivex.internal.functions.a.g(d02, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            M0(d02);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(th2);
            throw c1(th2);
        }
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a e0(f fVar) {
        io.reactivex.internal.functions.a.g(fVar, "onLift is null");
        return io.reactivex.plugins.a.O(new q(this, fVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <T> i0<T> e1(Callable<? extends T> callable) {
        io.reactivex.internal.functions.a.g(callable, "completionValueSupplier is null");
        return io.reactivex.plugins.a.S(new a0(this, callable, null));
    }

    @CheckReturnValue
    @Experimental
    @SchedulerSupport("none")
    public final <T> i0<y<T>> f0() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.completable.r(this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <T> i0<T> f1(T t10) {
        io.reactivex.internal.functions.a.g(t10, "completionValue is null");
        return io.reactivex.plugins.a.S(new a0(this, (Callable) null, t10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final a h1(h0 h0Var) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.d(this, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a k(g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return j(this, gVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a l(g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "next is null");
        return io.reactivex.plugins.a.O(new CompletableAndThenCompletable(this, gVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <T> j<T> m(o<T> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "next is null");
        return io.reactivex.plugins.a.P(new CompletableAndThenPublisher(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <T> q<T> n(w<T> wVar) {
        io.reactivex.internal.functions.a.g(wVar, "next is null");
        return io.reactivex.plugins.a.Q(new MaybeDelayWithCompletable(wVar, this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <T> z<T> o(e0<T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "next is null");
        return io.reactivex.plugins.a.R(new CompletableAndThenObservable(this, e0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <T> i0<T> p(o0<T> o0Var) {
        io.reactivex.internal.functions.a.g(o0Var, "next is null");
        return io.reactivex.plugins.a.S(new SingleDelayWithCompletable(o0Var, this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a p0(g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return k0(this, gVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R q(@NonNull b<? extends R> bVar) {
        return ((b) io.reactivex.internal.functions.a.g(bVar, "converter is null")).a(this);
    }

    @SchedulerSupport("none")
    public final void r() {
        io.reactivex.internal.observers.f fVar = new io.reactivex.internal.observers.f();
        e(fVar);
        fVar.b();
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final a r0(h0 h0Var) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new CompletableObserveOn(this, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final boolean s(long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.observers.f fVar = new io.reactivex.internal.observers.f();
        e(fVar);
        return fVar.a(j10, timeUnit);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a s0() {
        return t0(Functions.c());
    }

    @CheckReturnValue
    @Nullable
    @SchedulerSupport("none")
    public final Throwable t() {
        io.reactivex.internal.observers.f fVar = new io.reactivex.internal.observers.f();
        e(fVar);
        return fVar.d();
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a t0(r<? super Throwable> rVar) {
        io.reactivex.internal.functions.a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.O(new v(this, rVar));
    }

    @CheckReturnValue
    @Nullable
    @SchedulerSupport("none")
    public final Throwable u(long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.observers.f fVar = new io.reactivex.internal.observers.f();
        e(fVar);
        return fVar.e(j10, timeUnit);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a u0(ol.o<? super Throwable, ? extends g> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "errorMapper is null");
        return io.reactivex.plugins.a.O(new CompletableResumeNext(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a v() {
        return io.reactivex.plugins.a.O(new CompletableCache(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a v0() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.c(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a w0() {
        return a0(a1().U4());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a x(h hVar) {
        return k1(((h) io.reactivex.internal.functions.a.g(hVar, "transformer is null")).a(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a x0(long j10) {
        return a0(a1().V4(j10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a y0(ol.e eVar) {
        return a0(a1().W4(eVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a z0(ol.o<? super j<Object>, ? extends o<?>> oVar) {
        return a0(a1().X4(oVar));
    }
}
