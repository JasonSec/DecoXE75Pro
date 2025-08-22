package io.reactivex;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.Experimental;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.operators.flowable.d0;
import io.reactivex.internal.operators.maybe.MaybeCache;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import io.reactivex.internal.operators.maybe.MaybeConcatArray;
import io.reactivex.internal.operators.maybe.MaybeConcatArrayDelayError;
import io.reactivex.internal.operators.maybe.MaybeConcatIterable;
import io.reactivex.internal.operators.maybe.MaybeCreate;
import io.reactivex.internal.operators.maybe.MaybeDelay;
import io.reactivex.internal.operators.maybe.MaybeDelayOtherPublisher;
import io.reactivex.internal.operators.maybe.MaybeDelaySubscriptionOtherPublisher;
import io.reactivex.internal.operators.maybe.MaybeDoFinally;
import io.reactivex.internal.operators.maybe.MaybeEqualSingle;
import io.reactivex.internal.operators.maybe.MaybeFlatMapBiSelector;
import io.reactivex.internal.operators.maybe.MaybeFlatMapCompletable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapIterableFlowable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapNotification;
import io.reactivex.internal.operators.maybe.MaybeFlatMapSingle;
import io.reactivex.internal.operators.maybe.MaybeFlatMapSingleElement;
import io.reactivex.internal.operators.maybe.MaybeFlatten;
import io.reactivex.internal.operators.maybe.MaybeMergeArray;
import io.reactivex.internal.operators.maybe.MaybeObserveOn;
import io.reactivex.internal.operators.maybe.MaybeOnErrorNext;
import io.reactivex.internal.operators.maybe.MaybeSubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmpty;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmptySingle;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilMaybe;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilPublisher;
import io.reactivex.internal.operators.maybe.MaybeTimeoutMaybe;
import io.reactivex.internal.operators.maybe.MaybeTimeoutPublisher;
import io.reactivex.internal.operators.maybe.MaybeTimer;
import io.reactivex.internal.operators.maybe.MaybeToFlowable;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.maybe.MaybeToPublisher;
import io.reactivex.internal.operators.maybe.MaybeUnsubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeUsing;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import io.reactivex.internal.operators.maybe.a0;
import io.reactivex.internal.operators.maybe.b0;
import io.reactivex.internal.operators.maybe.c0;
import io.reactivex.internal.operators.maybe.e;
import io.reactivex.internal.operators.maybe.e0;
import io.reactivex.internal.operators.maybe.f;
import io.reactivex.internal.operators.maybe.f0;
import io.reactivex.internal.operators.maybe.g0;
import io.reactivex.internal.operators.maybe.h0;
import io.reactivex.internal.operators.maybe.i0;
import io.reactivex.internal.operators.maybe.j;
import io.reactivex.internal.operators.maybe.j0;
import io.reactivex.internal.operators.maybe.k;
import io.reactivex.internal.operators.maybe.k0;
import io.reactivex.internal.operators.maybe.p;
import io.reactivex.internal.operators.maybe.r;
import io.reactivex.internal.operators.maybe.s;
import io.reactivex.internal.operators.maybe.t;
import io.reactivex.internal.operators.maybe.u;
import io.reactivex.internal.operators.maybe.v;
import io.reactivex.internal.operators.maybe.x;
import io.reactivex.internal.operators.maybe.z;
import io.reactivex.internal.operators.mixed.MaybeFlatMapObservable;
import io.reactivex.internal.operators.mixed.MaybeFlatMapPublisher;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.schedulers.b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import ol.c;
import ol.d;
import ol.g;
import ol.h;
import ol.i;
import ol.l;
import ol.m;
import ol.n;
import org.reactivestreams.o;

public abstract class q<T> implements w<T> {
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> A0(w<? extends T> wVar, w<? extends T> wVar2, w<? extends T> wVar3) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        return G0(wVar, wVar2, wVar3);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> B0(w<? extends T> wVar, w<? extends T> wVar2, w<? extends T> wVar3, w<? extends T> wVar4) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        return G0(wVar, wVar2, wVar3, wVar4);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> C0(Iterable<? extends w<? extends T>> iterable) {
        return D0(j.Y2(iterable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> D0(o<? extends w<? extends T>> oVar) {
        return E0(oVar, Integer.MAX_VALUE);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> E(u<T> uVar) {
        a.g(uVar, "onSubscribe is null");
        return io.reactivex.plugins.a.Q(new MaybeCreate(uVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> E0(o<? extends w<? extends T>> oVar, int i10) {
        a.g(oVar, "source is null");
        a.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.P(new d0(oVar, MaybeToPublisher.instance(), false, i10, 1));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> F0(w<? extends w<? extends T>> wVar) {
        a.g(wVar, "source is null");
        return io.reactivex.plugins.a.Q(new MaybeFlatten(wVar, Functions.k()));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> G(Callable<? extends w<? extends T>> callable) {
        a.g(callable, "maybeSupplier is null");
        return io.reactivex.plugins.a.Q(new e(callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> G0(w<? extends T>... wVarArr) {
        a.g(wVarArr, "sources is null");
        if (wVarArr.length == 0) {
            return j.l2();
        }
        return io.reactivex.plugins.a.P(wVarArr.length == 1 ? new MaybeToFlowable(wVarArr[0]) : new MaybeMergeArray(wVarArr));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> H0(w<? extends T>... wVarArr) {
        return wVarArr.length == 0 ? j.l2() : j.S2(wVarArr).C2(MaybeToPublisher.instance(), true, wVarArr.length);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> I0(w<? extends T> wVar, w<? extends T> wVar2) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        return H0(wVar, wVar2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> J0(w<? extends T> wVar, w<? extends T> wVar2, w<? extends T> wVar3) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        return H0(wVar, wVar2, wVar3);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public static q<Long> J1(long j10, TimeUnit timeUnit) {
        return K1(j10, timeUnit, b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> K0(w<? extends T> wVar, w<? extends T> wVar2, w<? extends T> wVar3, w<? extends T> wVar4) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        return H0(wVar, wVar2, wVar3, wVar4);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public static q<Long> K1(long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new MaybeTimer(Math.max(0, j10), timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> L0(Iterable<? extends w<? extends T>> iterable) {
        return j.Y2(iterable).B2(MaybeToPublisher.instance(), true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> M0(o<? extends w<? extends T>> oVar) {
        return N0(oVar, Integer.MAX_VALUE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> N0(o<? extends w<? extends T>> oVar, int i10) {
        a.g(oVar, "source is null");
        a.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.P(new d0(oVar, MaybeToPublisher.instance(), true, i10, 1));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> q<T> P0() {
        return io.reactivex.plugins.a.Q(e0.f89010a);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> Q1(w<T> wVar) {
        if (!(wVar instanceof q)) {
            a.g(wVar, "onSubscribe is null");
            return io.reactivex.plugins.a.Q(new j0(wVar));
        }
        throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, D> q<T> S1(Callable<? extends D> callable, ol.o<? super D, ? extends w<? extends T>> oVar, g<? super D> gVar) {
        return T1(callable, oVar, gVar, true);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, D> q<T> T1(Callable<? extends D> callable, ol.o<? super D, ? extends w<? extends T>> oVar, g<? super D> gVar, boolean z10) {
        a.g(callable, "resourceSupplier is null");
        a.g(oVar, "sourceSupplier is null");
        a.g(gVar, "disposer is null");
        return io.reactivex.plugins.a.Q(new MaybeUsing(callable, oVar, gVar, z10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> U1(w<T> wVar) {
        if (wVar instanceof q) {
            return io.reactivex.plugins.a.Q((q) wVar);
        }
        a.g(wVar, "onSubscribe is null");
        return io.reactivex.plugins.a.Q(new j0(wVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> q<R> V1(w<? extends T1> wVar, w<? extends T2> wVar2, w<? extends T3> wVar3, w<? extends T4> wVar4, w<? extends T5> wVar5, w<? extends T6> wVar6, w<? extends T7> wVar7, w<? extends T8> wVar8, w<? extends T9> wVar9, n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        a.g(wVar5, "source5 is null");
        a.g(wVar6, "source6 is null");
        a.g(wVar7, "source7 is null");
        a.g(wVar8, "source8 is null");
        a.g(wVar9, "source9 is null");
        return e2(Functions.E(nVar), wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7, wVar8, wVar9);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> q<R> W1(w<? extends T1> wVar, w<? extends T2> wVar2, w<? extends T3> wVar3, w<? extends T4> wVar4, w<? extends T5> wVar5, w<? extends T6> wVar6, w<? extends T7> wVar7, w<? extends T8> wVar8, m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        a.g(wVar5, "source5 is null");
        a.g(wVar6, "source6 is null");
        a.g(wVar7, "source7 is null");
        a.g(wVar8, "source8 is null");
        return e2(Functions.D(mVar), wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7, wVar8);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> q<T> X() {
        return io.reactivex.plugins.a.Q(j.f89047a);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> q<R> X1(w<? extends T1> wVar, w<? extends T2> wVar2, w<? extends T3> wVar3, w<? extends T4> wVar4, w<? extends T5> wVar5, w<? extends T6> wVar6, w<? extends T7> wVar7, l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        a.g(wVar5, "source5 is null");
        a.g(wVar6, "source6 is null");
        a.g(wVar7, "source7 is null");
        return e2(Functions.C(lVar), wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> Y(Throwable th2) {
        a.g(th2, "exception is null");
        return io.reactivex.plugins.a.Q(new k(th2));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, R> q<R> Y1(w<? extends T1> wVar, w<? extends T2> wVar2, w<? extends T3> wVar3, w<? extends T4> wVar4, w<? extends T5> wVar5, w<? extends T6> wVar6, ol.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        a.g(wVar5, "source5 is null");
        a.g(wVar6, "source6 is null");
        return e2(Functions.B(kVar), wVar, wVar2, wVar3, wVar4, wVar5, wVar6);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> Z(Callable<? extends Throwable> callable) {
        a.g(callable, "errorSupplier is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.l(callable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, R> q<R> Z1(w<? extends T1> wVar, w<? extends T2> wVar2, w<? extends T3> wVar3, w<? extends T4> wVar4, w<? extends T5> wVar5, ol.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        a.g(wVar5, "source5 is null");
        return e2(Functions.A(jVar), wVar, wVar2, wVar3, wVar4, wVar5);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, R> q<R> a2(w<? extends T1> wVar, w<? extends T2> wVar2, w<? extends T3> wVar3, w<? extends T4> wVar4, i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        return e2(Functions.z(iVar), wVar, wVar2, wVar3, wVar4);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, R> q<R> b2(w<? extends T1> wVar, w<? extends T2> wVar2, w<? extends T3> wVar3, h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        return e2(Functions.y(hVar), wVar, wVar2, wVar3);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> c(Iterable<? extends w<? extends T>> iterable) {
        a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.b((w<? extends T>[]) null, iterable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, R> q<R> c2(w<? extends T1> wVar, w<? extends T2> wVar2, c<? super T1, ? super T2, ? extends R> cVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        return e2(Functions.x(cVar), wVar, wVar2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> q<T> d(w<? extends T>... wVarArr) {
        return wVarArr.length == 0 ? X() : wVarArr.length == 1 ? U1(wVarArr[0]) : io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.b(wVarArr, (Iterable) null));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> q<R> d2(Iterable<? extends w<? extends T>> iterable, ol.o<? super Object[], ? extends R> oVar) {
        a.g(oVar, "zipper is null");
        a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.Q(new k0(iterable, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> q<R> e2(ol.o<? super Object[], ? extends R> oVar, w<? extends T>... wVarArr) {
        a.g(wVarArr, "sources is null");
        if (wVarArr.length == 0) {
            return X();
        }
        a.g(oVar, "zipper is null");
        return io.reactivex.plugins.a.Q(new MaybeZipArray(wVarArr, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> l0(ol.a aVar) {
        a.g(aVar, "run is null");
        return io.reactivex.plugins.a.Q(new p(aVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> m0(@NonNull Callable<? extends T> callable) {
        a.g(callable, "callable is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.q(callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<Boolean> m1(w<? extends T> wVar, w<? extends T> wVar2) {
        return n1(wVar, wVar2, a.d());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> n(w<? extends T> wVar, w<? extends T> wVar2) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        return t(wVar, wVar2);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> n0(g gVar) {
        a.g(gVar, "completableSource is null");
        return io.reactivex.plugins.a.Q(new r(gVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<Boolean> n1(w<? extends T> wVar, w<? extends T> wVar2, d<? super T, ? super T> dVar) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(dVar, "isEqual is null");
        return io.reactivex.plugins.a.S(new MaybeEqualSingle(wVar, wVar2, dVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> o(w<? extends T> wVar, w<? extends T> wVar2, w<? extends T> wVar3) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        return t(wVar, wVar2, wVar3);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> o0(Future<? extends T> future) {
        a.g(future, "future is null");
        return io.reactivex.plugins.a.Q(new s(future, 0, (TimeUnit) null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> p(w<? extends T> wVar, w<? extends T> wVar2, w<? extends T> wVar3, w<? extends T> wVar4) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        a.g(wVar3, "source3 is null");
        a.g(wVar4, "source4 is null");
        return t(wVar, wVar2, wVar3, wVar4);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> p0(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        a.g(future, "future is null");
        a.g(timeUnit, "unit is null");
        return io.reactivex.plugins.a.Q(new s(future, j10, timeUnit));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> q(Iterable<? extends w<? extends T>> iterable) {
        a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.P(new MaybeConcatIterable(iterable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> q0(Runnable runnable) {
        a.g(runnable, "run is null");
        return io.reactivex.plugins.a.Q(new t(runnable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> r(o<? extends w<? extends T>> oVar) {
        return s(oVar, 2);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> r0(o0<T> o0Var) {
        a.g(o0Var, "singleSource is null");
        return io.reactivex.plugins.a.Q(new u(o0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> s(o<? extends w<? extends T>> oVar, int i10) {
        a.g(oVar, "sources is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.n(oVar, MaybeToPublisher.instance(), i10, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> t(w<? extends T>... wVarArr) {
        a.g(wVarArr, "sources is null");
        if (wVarArr.length == 0) {
            return j.l2();
        }
        return io.reactivex.plugins.a.P(wVarArr.length == 1 ? new MaybeToFlowable(wVarArr[0]) : new MaybeConcatArray(wVarArr));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> u(w<? extends T>... wVarArr) {
        if (wVarArr.length == 0) {
            return j.l2();
        }
        return io.reactivex.plugins.a.P(wVarArr.length == 1 ? new MaybeToFlowable(wVarArr[0]) : new MaybeConcatArrayDelayError(wVarArr));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> v(w<? extends T>... wVarArr) {
        return j.S2(wVarArr).a1(MaybeToPublisher.instance());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> q<T> v0(T t10) {
        a.g(t10, "item is null");
        return io.reactivex.plugins.a.Q(new a0(t10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> w(Iterable<? extends w<? extends T>> iterable) {
        a.g(iterable, "sources is null");
        return j.Y2(iterable).Y0(MaybeToPublisher.instance());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> x(o<? extends w<? extends T>> oVar) {
        return j.Z2(oVar).Y0(MaybeToPublisher.instance());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> y(Iterable<? extends w<? extends T>> iterable) {
        return j.Y2(iterable).a1(MaybeToPublisher.instance());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> z(o<? extends w<? extends T>> oVar) {
        return j.Z2(oVar).a1(MaybeToPublisher.instance());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> z0(w<? extends T> wVar, w<? extends T> wVar2) {
        a.g(wVar, "source1 is null");
        a.g(wVar2, "source2 is null");
        return G0(wVar, wVar2);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> q<R> A(ol.o<? super T, ? extends w<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new MaybeFlatten(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final TestObserver<T> A1(boolean z10) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z10) {
            testObserver.cancel();
        }
        a(testObserver);
        return testObserver;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> B(w<? extends T> wVar) {
        a.g(wVar, "other is null");
        return n(this, wVar);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final q<T> B1(long j10, TimeUnit timeUnit) {
        return D1(j10, timeUnit, b.a());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<Boolean> C(Object obj) {
        a.g(obj, "item is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.maybe.c(this, obj));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("io.reactivex:computation")
    public final q<T> C1(long j10, TimeUnit timeUnit, w<? extends T> wVar) {
        a.g(wVar, "fallback is null");
        return E1(j10, timeUnit, b.a(), wVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<Long> D() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.maybe.d(this));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final q<T> D1(long j10, TimeUnit timeUnit, h0 h0Var) {
        return F1(K1(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final q<T> E1(long j10, TimeUnit timeUnit, h0 h0Var, w<? extends T> wVar) {
        a.g(wVar, "fallback is null");
        return G1(K1(j10, timeUnit, h0Var), wVar);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> F(T t10) {
        a.g(t10, "defaultItem is null");
        return v1(v0(t10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<T> F1(w<U> wVar) {
        a.g(wVar, "timeoutIndicator is null");
        return io.reactivex.plugins.a.Q(new MaybeTimeoutMaybe(this, wVar, (w) null));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<T> G1(w<U> wVar, w<? extends T> wVar2) {
        a.g(wVar, "timeoutIndicator is null");
        a.g(wVar2, "fallback is null");
        return io.reactivex.plugins.a.Q(new MaybeTimeoutMaybe(this, wVar, wVar2));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final q<T> H(long j10, TimeUnit timeUnit) {
        return I(j10, timeUnit, b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<T> H1(o<U> oVar) {
        a.g(oVar, "timeoutIndicator is null");
        return io.reactivex.plugins.a.Q(new MaybeTimeoutPublisher(this, oVar, (w) null));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final q<T> I(long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new MaybeDelay(this, Math.max(0, j10), timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<T> I1(o<U> oVar, w<? extends T> wVar) {
        a.g(oVar, "timeoutIndicator is null");
        a.g(wVar, "fallback is null");
        return io.reactivex.plugins.a.Q(new MaybeTimeoutPublisher(this, oVar, wVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <U, V> q<T> J(o<U> oVar) {
        a.g(oVar, "delayIndicator is null");
        return io.reactivex.plugins.a.Q(new MaybeDelayOtherPublisher(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final q<T> K(long j10, TimeUnit timeUnit) {
        return L(j10, timeUnit, b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final q<T> L(long j10, TimeUnit timeUnit, h0 h0Var) {
        return M(j.w7(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> R L1(ol.o<? super q<T>, R> oVar) {
        try {
            return ((ol.o) a.g(oVar, "convert is null")).apply(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            throw ExceptionHelper.f(th2);
        }
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<T> M(o<U> oVar) {
        a.g(oVar, "subscriptionIndicator is null");
        return io.reactivex.plugins.a.Q(new MaybeDelaySubscriptionOtherPublisher(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> M1() {
        return this instanceof pl.b ? ((pl.b) this).h() : io.reactivex.plugins.a.P(new MaybeToFlowable(this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> N(g<? super T> gVar) {
        a.g(gVar, "onAfterSuccess is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.g(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> N1() {
        return this instanceof pl.d ? ((pl.d) this).b() : io.reactivex.plugins.a.R(new MaybeToObservable(this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> O(ol.a aVar) {
        g h10 = Functions.h();
        g h11 = Functions.h();
        g h12 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return io.reactivex.plugins.a.Q(new h0(this, h10, h11, h12, aVar2, (ol.a) a.g(aVar, "onAfterTerminate is null"), aVar2));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> O0(w<? extends T> wVar) {
        a.g(wVar, "other is null");
        return z0(this, wVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> O1() {
        return io.reactivex.plugins.a.S(new i0(this, null));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> P(ol.a aVar) {
        a.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.Q(new MaybeDoFinally(this, aVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> P1(T t10) {
        a.g(t10, "defaultValue is null");
        return io.reactivex.plugins.a.S(new i0(this, t10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> Q(ol.a aVar) {
        ol.a aVar2 = Functions.f87961c;
        return io.reactivex.plugins.a.Q(new h0(this, Functions.h(), Functions.h(), Functions.h(), (ol.a) a.g(aVar, "onComplete is null"), aVar2, aVar2));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final q<T> Q0(h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new MaybeObserveOn(this, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> R(ol.a aVar) {
        g h10 = Functions.h();
        g h11 = Functions.h();
        g h12 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return io.reactivex.plugins.a.Q(new h0(this, h10, h11, h12, aVar2, aVar2, (ol.a) a.g(aVar, "onDispose is null")));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<U> R0(Class<U> cls) {
        a.g(cls, "clazz is null");
        return a0(Functions.l(cls)).l(cls);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final q<T> R1(h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new MaybeUnsubscribeOn(this, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> S(g<? super Throwable> gVar) {
        ol.a aVar = Functions.f87961c;
        return io.reactivex.plugins.a.Q(new h0(this, Functions.h(), Functions.h(), (g) a.g(gVar, "onError is null"), aVar, aVar, aVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> S0() {
        return T0(Functions.c());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> T(ol.b<? super T, ? super Throwable> bVar) {
        a.g(bVar, "onEvent is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.h(this, bVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> T0(ol.r<? super Throwable> rVar) {
        a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.Q(new f0(this, rVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> U(g<? super io.reactivex.disposables.b> gVar) {
        g h10 = Functions.h();
        g h11 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return io.reactivex.plugins.a.Q(new h0(this, (g) a.g(gVar, "onSubscribe is null"), h10, h11, aVar, aVar, aVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> U0(w<? extends T> wVar) {
        a.g(wVar, "next is null");
        return V0(Functions.n(wVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> V(g<? super T> gVar) {
        g h10 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return io.reactivex.plugins.a.Q(new h0(this, Functions.h(), (g) a.g(gVar, "onSuccess is null"), h10, aVar, aVar, aVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> V0(ol.o<? super Throwable, ? extends w<? extends T>> oVar) {
        a.g(oVar, "resumeFunction is null");
        return io.reactivex.plugins.a.Q(new MaybeOnErrorNext(this, oVar, true));
    }

    @CheckReturnValue
    @Experimental
    @NonNull
    @SchedulerSupport("none")
    public final q<T> W(ol.a aVar) {
        a.g(aVar, "onTerminate is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.i(this, aVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> W0(ol.o<? super Throwable, ? extends T> oVar) {
        a.g(oVar, "valueSupplier is null");
        return io.reactivex.plugins.a.Q(new g0(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> X0(T t10) {
        a.g(t10, "item is null");
        return W0(Functions.n(t10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> Y0(w<? extends T> wVar) {
        a.g(wVar, "next is null");
        return io.reactivex.plugins.a.Q(new MaybeOnErrorNext(this, Functions.n(wVar), false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> Z0() {
        return io.reactivex.plugins.a.Q(new f(this));
    }

    @SchedulerSupport("none")
    public final void a(t<? super T> tVar) {
        a.g(tVar, "observer is null");
        t<? super Object> e02 = io.reactivex.plugins.a.e0(this, tVar);
        a.g(e02, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            s1(e02);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> a0(ol.r<? super T> rVar) {
        a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.m(this, rVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> a1() {
        return b1(Long.MAX_VALUE);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> q<R> b0(ol.o<? super T, ? extends w<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new MaybeFlatten(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> b1(long j10) {
        return M1().V4(j10);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U, R> q<R> c0(ol.o<? super T, ? extends w<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar) {
        a.g(oVar, "mapper is null");
        a.g(cVar, "resultSelector is null");
        return io.reactivex.plugins.a.Q(new MaybeFlatMapBiSelector(this, oVar, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> c1(ol.e eVar) {
        return M1().W4(eVar);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> q<R> d0(ol.o<? super T, ? extends w<? extends R>> oVar, ol.o<? super Throwable, ? extends w<? extends R>> oVar2, Callable<? extends w<? extends R>> callable) {
        a.g(oVar, "onSuccessMapper is null");
        a.g(oVar2, "onErrorMapper is null");
        a.g(callable, "onCompleteSupplier is null");
        return io.reactivex.plugins.a.Q(new MaybeFlatMapNotification(this, oVar, oVar2, callable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a e0(ol.o<? super T, ? extends g> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new MaybeFlatMapCompletable(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> e1(ol.o<? super j<Object>, ? extends o<?>> oVar) {
        return M1().X4(oVar);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> f(w<? extends T> wVar) {
        a.g(wVar, "other is null");
        return d(this, wVar);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> z<R> f0(ol.o<? super T, ? extends e0<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new MaybeFlatMapObservable(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> f1() {
        return h1(Long.MAX_VALUE, Functions.c());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U, R> q<R> f2(w<? extends U> wVar, c<? super T, ? super U, ? extends R> cVar) {
        a.g(wVar, "other is null");
        return c2(this, wVar, cVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R g(@NonNull r<T, ? extends R> rVar) {
        return ((r) a.g(rVar, "converter is null")).a(this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> g0(ol.o<? super T, ? extends o<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new MaybeFlatMapPublisher(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> g1(long j10) {
        return h1(j10, Functions.c());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> i0<R> h0(ol.o<? super T, ? extends o0<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.S(new MaybeFlatMapSingle(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> h1(long j10, ol.r<? super Throwable> rVar) {
        return M1().q5(j10, rVar).M5();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T i() {
        io.reactivex.internal.observers.f fVar = new io.reactivex.internal.observers.f();
        a(fVar);
        return fVar.b();
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> q<R> i0(ol.o<? super T, ? extends o0<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new MaybeFlatMapSingleElement(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> i1(d<? super Integer, ? super Throwable> dVar) {
        return M1().r5(dVar).M5();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T j(T t10) {
        a.g(t10, "defaultValue is null");
        io.reactivex.internal.observers.f fVar = new io.reactivex.internal.observers.f();
        a(fVar);
        return fVar.c(t10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<U> j0(ol.o<? super T, ? extends Iterable<? extends U>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new MaybeFlatMapIterableFlowable(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> j1(ol.r<? super Throwable> rVar) {
        return h1(Long.MAX_VALUE, rVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> k() {
        return io.reactivex.plugins.a.Q(new MaybeCache(this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> z<U> k0(ol.o<? super T, ? extends Iterable<? extends U>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.maybe.o(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> k1(ol.e eVar) {
        a.g(eVar, "stop is null");
        return h1(Long.MAX_VALUE, Functions.v(eVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<U> l(Class<? extends U> cls) {
        a.g(cls, "clazz is null");
        return x0(Functions.e(cls));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> l1(ol.o<? super j<Throwable>, ? extends o<?>> oVar) {
        return M1().u5(oVar).M5();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> q<R> m(x<? super T, ? extends R> xVar) {
        return U1(((x) a.g(xVar, "transformer is null")).a(this));
    }

    @SchedulerSupport("none")
    public final io.reactivex.disposables.b o1() {
        return r1(Functions.h(), Functions.f87964f, Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b p1(g<? super T> gVar) {
        return r1(gVar, Functions.f87964f, Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b q1(g<? super T> gVar, g<? super Throwable> gVar2) {
        return r1(gVar, gVar2, Functions.f87961c);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b r1(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar) {
        a.g(gVar, "onSuccess is null");
        a.g(gVar2, "onError is null");
        a.g(aVar, "onComplete is null");
        return (io.reactivex.disposables.b) u1(new MaybeCallbackObserver(gVar, gVar2, aVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> s0() {
        return io.reactivex.plugins.a.Q(new v(this));
    }

    /* access modifiers changed from: protected */
    public abstract void s1(t<? super T> tVar);

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a t0() {
        return io.reactivex.plugins.a.O(new x(this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final q<T> t1(h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new MaybeSubscribeOn(this, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<Boolean> u0() {
        return io.reactivex.plugins.a.S(new z(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <E extends t<? super T>> E u1(E e10) {
        a(e10);
        return e10;
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> v1(w<? extends T> wVar) {
        a.g(wVar, "other is null");
        return io.reactivex.plugins.a.Q(new MaybeSwitchIfEmpty(this, wVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> q<R> w0(v<? extends R, ? super T> vVar) {
        a.g(vVar, "lift is null");
        return io.reactivex.plugins.a.Q(new b0(this, vVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> w1(o0<? extends T> o0Var) {
        a.g(o0Var, "other is null");
        return io.reactivex.plugins.a.S(new MaybeSwitchIfEmptySingle(this, o0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> q<R> x0(ol.o<? super T, ? extends R> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new c0(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<T> x1(w<U> wVar) {
        a.g(wVar, "other is null");
        return io.reactivex.plugins.a.Q(new MaybeTakeUntilMaybe(this, wVar));
    }

    @CheckReturnValue
    @Experimental
    @SchedulerSupport("none")
    public final i0<y<T>> y0() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.maybe.d0(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <U> q<T> y1(o<U> oVar) {
        a.g(oVar, "other is null");
        return io.reactivex.plugins.a.Q(new MaybeTakeUntilPublisher(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final TestObserver<T> z1() {
        TestObserver<T> testObserver = new TestObserver<>();
        a(testObserver);
        return testObserver;
    }
}
