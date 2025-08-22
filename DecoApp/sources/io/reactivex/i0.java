package io.reactivex;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.Experimental;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.observers.BiConsumerSingleObserver;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.flowable.a1;
import io.reactivex.internal.operators.flowable.d0;
import io.reactivex.internal.operators.mixed.SingleFlatMapObservable;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.l1;
import io.reactivex.internal.operators.single.SingleCache;
import io.reactivex.internal.operators.single.SingleCreate;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.operators.single.SingleDelayWithObservable;
import io.reactivex.internal.operators.single.SingleDelayWithPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithSingle;
import io.reactivex.internal.operators.single.SingleDoFinally;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import io.reactivex.internal.operators.single.SingleFlatMap;
import io.reactivex.internal.operators.single.SingleFlatMapCompletable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableFlowable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableObservable;
import io.reactivex.internal.operators.single.SingleFlatMapMaybe;
import io.reactivex.internal.operators.single.SingleFlatMapPublisher;
import io.reactivex.internal.operators.single.SingleInternalHelper;
import io.reactivex.internal.operators.single.SingleObserveOn;
import io.reactivex.internal.operators.single.SingleResumeNext;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
import io.reactivex.internal.operators.single.SingleTakeUntil;
import io.reactivex.internal.operators.single.SingleTimeout;
import io.reactivex.internal.operators.single.SingleTimer;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.internal.operators.single.SingleToObservable;
import io.reactivex.internal.operators.single.SingleUnsubscribeOn;
import io.reactivex.internal.operators.single.SingleUsing;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.internal.operators.single.c;
import io.reactivex.internal.operators.single.d;
import io.reactivex.internal.operators.single.e;
import io.reactivex.internal.operators.single.f;
import io.reactivex.internal.operators.single.p;
import io.reactivex.internal.operators.single.q;
import io.reactivex.internal.operators.single.r;
import io.reactivex.internal.operators.single.s;
import io.reactivex.internal.operators.single.t;
import io.reactivex.internal.operators.single.u;
import io.reactivex.internal.operators.single.v;
import io.reactivex.internal.operators.single.w;
import io.reactivex.internal.operators.single.x;
import io.reactivex.internal.operators.single.y;
import io.reactivex.internal.operators.single.z;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.schedulers.b;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import ol.g;
import ol.h;
import ol.i;
import ol.j;
import ol.k;
import ol.l;
import ol.m;
import ol.n;
import ol.o;

public abstract class i0<T> implements o0<T> {
    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> A(m0<T> m0Var) {
        a.g(m0Var, "source is null");
        return io.reactivex.plugins.a.S(new SingleCreate(m0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> A0(o0<? extends T> o0Var, o0<? extends T> o0Var2) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        return E0(j.S2(o0Var, o0Var2));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, U> i0<T> A1(Callable<U> callable, o<? super U, ? extends o0<? extends T>> oVar, g<? super U> gVar, boolean z10) {
        a.g(callable, "resourceSupplier is null");
        a.g(oVar, "singleFunction is null");
        a.g(gVar, "disposer is null");
        return io.reactivex.plugins.a.S(new SingleUsing(callable, oVar, gVar, z10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> B(Callable<? extends o0<? extends T>> callable) {
        a.g(callable, "singleSupplier is null");
        return io.reactivex.plugins.a.S(new c(callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> B0(o0<? extends T> o0Var, o0<? extends T> o0Var2, o0<? extends T> o0Var3) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        return E0(j.S2(o0Var, o0Var2, o0Var3));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> B1(o0<T> o0Var) {
        a.g(o0Var, "source is null");
        return o0Var instanceof i0 ? io.reactivex.plugins.a.S((i0) o0Var) : io.reactivex.plugins.a.S(new r(o0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> C0(o0<? extends T> o0Var, o0<? extends T> o0Var2, o0<? extends T> o0Var3, o0<? extends T> o0Var4) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        return E0(j.S2(o0Var, o0Var2, o0Var3, o0Var4));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> i0<R> C1(o0<? extends T1> o0Var, o0<? extends T2> o0Var2, o0<? extends T3> o0Var3, o0<? extends T4> o0Var4, o0<? extends T5> o0Var5, o0<? extends T6> o0Var6, o0<? extends T7> o0Var7, o0<? extends T8> o0Var8, o0<? extends T9> o0Var9, n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        a.g(o0Var5, "source5 is null");
        a.g(o0Var6, "source6 is null");
        a.g(o0Var7, "source7 is null");
        a.g(o0Var8, "source8 is null");
        a.g(o0Var9, "source9 is null");
        return L1(Functions.E(nVar), o0Var, o0Var2, o0Var3, o0Var4, o0Var5, o0Var6, o0Var7, o0Var8, o0Var9);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> D0(Iterable<? extends o0<? extends T>> iterable) {
        return E0(j.Y2(iterable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> i0<R> D1(o0<? extends T1> o0Var, o0<? extends T2> o0Var2, o0<? extends T3> o0Var3, o0<? extends T4> o0Var4, o0<? extends T5> o0Var5, o0<? extends T6> o0Var6, o0<? extends T7> o0Var7, o0<? extends T8> o0Var8, m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        a.g(o0Var5, "source5 is null");
        a.g(o0Var6, "source6 is null");
        a.g(o0Var7, "source7 is null");
        a.g(o0Var8, "source8 is null");
        return L1(Functions.D(mVar), o0Var, o0Var2, o0Var3, o0Var4, o0Var5, o0Var6, o0Var7, o0Var8);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> E0(org.reactivestreams.o<? extends o0<? extends T>> oVar) {
        a.g(oVar, "sources is null");
        return io.reactivex.plugins.a.P(new d0(oVar, SingleInternalHelper.c(), true, Integer.MAX_VALUE, j.Y()));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> i0<R> E1(o0<? extends T1> o0Var, o0<? extends T2> o0Var2, o0<? extends T3> o0Var3, o0<? extends T4> o0Var4, o0<? extends T5> o0Var5, o0<? extends T6> o0Var6, o0<? extends T7> o0Var7, l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        a.g(o0Var5, "source5 is null");
        a.g(o0Var6, "source6 is null");
        a.g(o0Var7, "source7 is null");
        return L1(Functions.C(lVar), o0Var, o0Var2, o0Var3, o0Var4, o0Var5, o0Var6, o0Var7);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, R> i0<R> F1(o0<? extends T1> o0Var, o0<? extends T2> o0Var2, o0<? extends T3> o0Var3, o0<? extends T4> o0Var4, o0<? extends T5> o0Var5, o0<? extends T6> o0Var6, k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        a.g(o0Var5, "source5 is null");
        a.g(o0Var6, "source6 is null");
        return L1(Functions.B(kVar), o0Var, o0Var2, o0Var3, o0Var4, o0Var5, o0Var6);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<T> G0() {
        return io.reactivex.plugins.a.S(x.f90146a);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, R> i0<R> G1(o0<? extends T1> o0Var, o0<? extends T2> o0Var2, o0<? extends T3> o0Var3, o0<? extends T4> o0Var4, o0<? extends T5> o0Var5, j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        a.g(o0Var5, "source5 is null");
        return L1(Functions.A(jVar), o0Var, o0Var2, o0Var3, o0Var4, o0Var5);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, R> i0<R> H1(o0<? extends T1> o0Var, o0<? extends T2> o0Var2, o0<? extends T3> o0Var3, o0<? extends T4> o0Var4, i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        return L1(Functions.z(iVar), o0Var, o0Var2, o0Var3, o0Var4);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, R> i0<R> I1(o0<? extends T1> o0Var, o0<? extends T2> o0Var2, o0<? extends T3> o0Var3, h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        return L1(Functions.y(hVar), o0Var, o0Var2, o0Var3);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, R> i0<R> J1(o0<? extends T1> o0Var, o0<? extends T2> o0Var2, ol.c<? super T1, ? super T2, ? extends R> cVar) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        return L1(Functions.x(cVar), o0Var, o0Var2);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> i0<R> K1(Iterable<? extends o0<? extends T>> iterable, o<? super Object[], ? extends R> oVar) {
        a.g(oVar, "zipper is null");
        a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.S(new z(iterable, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> i0<R> L1(o<? super Object[], ? extends R> oVar, o0<? extends T>... o0VarArr) {
        a.g(oVar, "zipper is null");
        a.g(o0VarArr, "sources is null");
        return o0VarArr.length == 0 ? X(new NoSuchElementException()) : io.reactivex.plugins.a.S(new SingleZipArray(o0VarArr, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<Boolean> W(o0<? extends T> o0Var, o0<? extends T> o0Var2) {
        a.g(o0Var, "first is null");
        a.g(o0Var2, "second is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.n(o0Var, o0Var2));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> X(Throwable th2) {
        a.g(th2, "exception is null");
        return Y(Functions.m(th2));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> Y(Callable<? extends Throwable> callable) {
        a.g(callable, "errorSupplier is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.o(callable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> c(Iterable<? extends o0<? extends T>> iterable) {
        a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.a((o0<? extends T>[]) null, iterable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<T> e(o0<? extends T>... o0VarArr) {
        return o0VarArr.length == 0 ? Y(SingleInternalHelper.a()) : o0VarArr.length == 1 ? B1(o0VarArr[0]) : io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.a(o0VarArr, (Iterable) null));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> h0(Callable<? extends T> callable) {
        a.g(callable, "callable is null");
        return io.reactivex.plugins.a.S(new p(callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<T> i0(Future<? extends T> future) {
        return w1(j.U2(future));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<T> j0(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        return w1(j.V2(future, j10, timeUnit));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public static <T> i0<T> k0(Future<? extends T> future, long j10, TimeUnit timeUnit, h0 h0Var) {
        return w1(j.W2(future, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public static <T> i0<T> l0(Future<? extends T> future, h0 h0Var) {
        return w1(j.X2(future, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> m(o0<? extends T> o0Var, o0<? extends T> o0Var2) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        return q(j.S2(o0Var, o0Var2));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> m0(e0<? extends T> e0Var) {
        a.g(e0Var, "observableSource is null");
        return io.reactivex.plugins.a.S(new l1(e0Var, null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> n(o0<? extends T> o0Var, o0<? extends T> o0Var2, o0<? extends T> o0Var3) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        return q(j.S2(o0Var, o0Var2, o0Var3));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> n0(org.reactivestreams.o<? extends T> oVar) {
        a.g(oVar, "publisher is null");
        return io.reactivex.plugins.a.S(new q(oVar));
    }

    private i0<T> n1(long j10, TimeUnit timeUnit, h0 h0Var, o0<? extends T> o0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new SingleTimeout(this, j10, timeUnit, h0Var, o0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> o(o0<? extends T> o0Var, o0<? extends T> o0Var2, o0<? extends T> o0Var3, o0<? extends T> o0Var4) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        return q(j.S2(o0Var, o0Var2, o0Var3, o0Var4));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public static i0<Long> o1(long j10, TimeUnit timeUnit) {
        return p1(j10, timeUnit, b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> p(Iterable<? extends o0<? extends T>> iterable) {
        return q(j.Y2(iterable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public static i0<Long> p1(long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new SingleTimer(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> q(org.reactivestreams.o<? extends o0<? extends T>> oVar) {
        return r(oVar, 2);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> q0(T t10) {
        a.g(t10, "item is null");
        return io.reactivex.plugins.a.S(new t(t10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> r(org.reactivestreams.o<? extends o0<? extends T>> oVar, int i10) {
        a.g(oVar, "sources is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.n(oVar, SingleInternalHelper.c(), i10, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> s(e0<? extends o0<? extends T>> e0Var) {
        a.g(e0Var, "sources is null");
        return io.reactivex.plugins.a.R(new ObservableConcatMap(e0Var, SingleInternalHelper.d(), 2, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> t(o0<? extends T>... o0VarArr) {
        return io.reactivex.plugins.a.P(new FlowableConcatMap(j.S2(o0VarArr), SingleInternalHelper.c(), 2, ErrorMode.BOUNDARY));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> u(o0<? extends T>... o0VarArr) {
        return j.S2(o0VarArr).a1(SingleInternalHelper.c());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> u0(o0<? extends T> o0Var, o0<? extends T> o0Var2) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        return y0(j.S2(o0Var, o0Var2));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> v(Iterable<? extends o0<? extends T>> iterable) {
        return j.Y2(iterable).a1(SingleInternalHelper.c());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> v0(o0<? extends T> o0Var, o0<? extends T> o0Var2, o0<? extends T> o0Var3) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        return y0(j.S2(o0Var, o0Var2, o0Var3));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> w(org.reactivestreams.o<? extends o0<? extends T>> oVar) {
        return j.Z2(oVar).a1(SingleInternalHelper.c());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> w0(o0<? extends T> o0Var, o0<? extends T> o0Var2, o0<? extends T> o0Var3, o0<? extends T> o0Var4) {
        a.g(o0Var, "source1 is null");
        a.g(o0Var2, "source2 is null");
        a.g(o0Var3, "source3 is null");
        a.g(o0Var4, "source4 is null");
        return y0(j.S2(o0Var, o0Var2, o0Var3, o0Var4));
    }

    private static <T> i0<T> w1(j<T> jVar) {
        return io.reactivex.plugins.a.S(new a1(jVar, null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> x0(Iterable<? extends o0<? extends T>> iterable) {
        return y0(j.Y2(iterable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> x1(o0<T> o0Var) {
        a.g(o0Var, "onSubscribe is null");
        if (!(o0Var instanceof i0)) {
            return io.reactivex.plugins.a.S(new r(o0Var));
        }
        throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> y0(org.reactivestreams.o<? extends o0<? extends T>> oVar) {
        a.g(oVar, "sources is null");
        return io.reactivex.plugins.a.P(new d0(oVar, SingleInternalHelper.c(), false, Integer.MAX_VALUE, j.Y()));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<T> z0(o0<? extends o0<? extends T>> o0Var) {
        a.g(o0Var, "source is null");
        return io.reactivex.plugins.a.S(new SingleFlatMap(o0Var, Functions.k()));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, U> i0<T> z1(Callable<U> callable, o<? super U, ? extends o0<? extends T>> oVar, g<? super U> gVar) {
        return A1(callable, oVar, gVar, true);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final i0<T> C(long j10, TimeUnit timeUnit) {
        return E(j10, timeUnit, b.a(), false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final i0<T> D(long j10, TimeUnit timeUnit, h0 h0Var) {
        return E(j10, timeUnit, h0Var, false);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final i0<T> E(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new d(this, j10, timeUnit, h0Var, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final i0<T> F(long j10, TimeUnit timeUnit, boolean z10) {
        return E(j10, timeUnit, b.a(), z10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> F0(o0<? extends T> o0Var) {
        return u0(this, o0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final i0<T> G(long j10, TimeUnit timeUnit) {
        return H(j10, timeUnit, b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final i0<T> H(long j10, TimeUnit timeUnit, h0 h0Var) {
        return J(z.timer(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final i0<T> H0(h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new SingleObserveOn(this, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> I(g gVar) {
        a.g(gVar, "other is null");
        return io.reactivex.plugins.a.S(new SingleDelayWithCompletable(this, gVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> I0(i0<? extends T> i0Var) {
        a.g(i0Var, "resumeSingleInCaseOfError is null");
        return J0(Functions.n(i0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> i0<T> J(e0<U> e0Var) {
        a.g(e0Var, "other is null");
        return io.reactivex.plugins.a.S(new SingleDelayWithObservable(this, e0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> J0(o<? super Throwable, ? extends o0<? extends T>> oVar) {
        a.g(oVar, "resumeFunctionInCaseOfError is null");
        return io.reactivex.plugins.a.S(new SingleResumeNext(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> i0<T> K(o0<U> o0Var) {
        a.g(o0Var, "other is null");
        return io.reactivex.plugins.a.S(new SingleDelayWithSingle(this, o0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> K0(o<Throwable, ? extends T> oVar) {
        a.g(oVar, "resumeFunction is null");
        return io.reactivex.plugins.a.S(new y(this, oVar, null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U> i0<T> L(org.reactivestreams.o<U> oVar) {
        a.g(oVar, "other is null");
        return io.reactivex.plugins.a.S(new SingleDelayWithPublisher(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> L0(T t10) {
        a.g(t10, "value is null");
        return io.reactivex.plugins.a.S(new y(this, (o) null, t10));
    }

    @CheckReturnValue
    @Experimental
    @NonNull
    @SchedulerSupport("none")
    public final <R> q<R> M(o<? super T, y<R>> oVar) {
        a.g(oVar, "selector is null");
        return io.reactivex.plugins.a.Q(new e(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> M0() {
        return io.reactivex.plugins.a.S(new f(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> i0<R> M1(o0<U> o0Var, ol.c<? super T, ? super U, ? extends R> cVar) {
        return J1(this, o0Var, cVar);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> N(g<? super T> gVar) {
        a.g(gVar, "onAfterSuccess is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.g(this, gVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> N0() {
        return s1().U4();
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> O(ol.a aVar) {
        a.g(aVar, "onAfterTerminate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.h(this, aVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> O0(long j10) {
        return s1().V4(j10);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> P(ol.a aVar) {
        a.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.S(new SingleDoFinally(this, aVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> P0(ol.e eVar) {
        return s1().W4(eVar);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> Q(ol.a aVar) {
        a.g(aVar, "onDispose is null");
        return io.reactivex.plugins.a.S(new SingleDoOnDispose(this, aVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> Q0(o<? super j<Object>, ? extends org.reactivestreams.o<?>> oVar) {
        return s1().X4(oVar);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> R(g<? super Throwable> gVar) {
        a.g(gVar, "onError is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.i(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> R0() {
        return w1(s1().o5());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> S(ol.b<? super T, ? super Throwable> bVar) {
        a.g(bVar, "onEvent is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.j(this, bVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> S0(long j10) {
        return w1(s1().p5(j10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> T(g<? super io.reactivex.disposables.b> gVar) {
        a.g(gVar, "onSubscribe is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.k(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> T0(long j10, ol.r<? super Throwable> rVar) {
        return w1(s1().q5(j10, rVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> U(g<? super T> gVar) {
        a.g(gVar, "onSuccess is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.l(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> U0(ol.d<? super Integer, ? super Throwable> dVar) {
        return w1(s1().r5(dVar));
    }

    @CheckReturnValue
    @Experimental
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> V(ol.a aVar) {
        a.g(aVar, "onTerminate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.m(this, aVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> V0(ol.r<? super Throwable> rVar) {
        return w1(s1().s5(rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> W0(o<? super j<Throwable>, ? extends org.reactivestreams.o<?>> oVar) {
        return w1(s1().u5(oVar));
    }

    @SchedulerSupport("none")
    public final io.reactivex.disposables.b X0() {
        return a1(Functions.h(), Functions.f87964f);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b Y0(ol.b<? super T, ? super Throwable> bVar) {
        a.g(bVar, "onCallback is null");
        BiConsumerSingleObserver biConsumerSingleObserver = new BiConsumerSingleObserver(bVar);
        a(biConsumerSingleObserver);
        return biConsumerSingleObserver;
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final q<T> Z(ol.r<? super T> rVar) {
        a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.n(this, rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b Z0(g<? super T> gVar) {
        return a1(gVar, Functions.f87964f);
    }

    @SchedulerSupport("none")
    public final void a(l0<? super T> l0Var) {
        a.g(l0Var, "observer is null");
        l0<? super Object> g02 = io.reactivex.plugins.a.g0(this, l0Var);
        a.g(g02, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            b1(g02);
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
    public final <R> i0<R> a0(o<? super T, ? extends o0<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.S(new SingleFlatMap(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b a1(g<? super T> gVar, g<? super Throwable> gVar2) {
        a.g(gVar, "onSuccess is null");
        a.g(gVar2, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(gVar, gVar2);
        a(consumerSingleObserver);
        return consumerSingleObserver;
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final a b0(o<? super T, ? extends g> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new SingleFlatMapCompletable(this, oVar));
    }

    /* access modifiers changed from: protected */
    public abstract void b1(@NonNull l0<? super T> l0Var);

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> q<R> c0(o<? super T, ? extends w<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new SingleFlatMapMaybe(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final i0<T> c1(h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new SingleSubscribeOn(this, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> z<R> d0(o<? super T, ? extends e0<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new SingleFlatMapObservable(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <E extends l0<? super T>> E d1(E e10) {
        a(e10);
        return e10;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> e0(o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new SingleFlatMapPublisher(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> e1(g gVar) {
        a.g(gVar, "other is null");
        return g1(new io.reactivex.internal.operators.completable.y(gVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> f(o0<? extends T> o0Var) {
        a.g(o0Var, "other is null");
        return e(this, o0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<U> f0(o<? super T, ? extends Iterable<? extends U>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new SingleFlatMapIterableFlowable(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <E> i0<T> f1(o0<? extends E> o0Var) {
        a.g(o0Var, "other is null");
        return g1(new SingleToFlowable(o0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R g(@NonNull j0<T, ? extends R> j0Var) {
        return ((j0) a.g(j0Var, "converter is null")).a(this);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> z<U> g0(o<? super T, ? extends Iterable<? extends U>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new SingleFlatMapIterableObservable(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <E> i0<T> g1(org.reactivestreams.o<E> oVar) {
        a.g(oVar, "other is null");
        return io.reactivex.plugins.a.S(new SingleTakeUntil(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final TestObserver<T> h1() {
        TestObserver<T> testObserver = new TestObserver<>();
        a(testObserver);
        return testObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T i() {
        io.reactivex.internal.observers.f fVar = new io.reactivex.internal.observers.f();
        a(fVar);
        return fVar.b();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final TestObserver<T> i1(boolean z10) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z10) {
            testObserver.cancel();
        }
        a(testObserver);
        return testObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> j() {
        return io.reactivex.plugins.a.S(new SingleCache(this));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final i0<T> j1(long j10, TimeUnit timeUnit) {
        return n1(j10, timeUnit, b.a(), (o0) null);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <U> i0<U> k(Class<? extends U> cls) {
        a.g(cls, "clazz is null");
        return s0(Functions.e(cls));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final i0<T> k1(long j10, TimeUnit timeUnit, h0 h0Var) {
        return n1(j10, timeUnit, h0Var, (o0) null);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> i0<R> l(p0<? super T, ? extends R> p0Var) {
        return B1(((p0) a.g(p0Var, "transformer is null")).a(this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final i0<T> l1(long j10, TimeUnit timeUnit, h0 h0Var, o0<? extends T> o0Var) {
        a.g(o0Var, "other is null");
        return n1(j10, timeUnit, h0Var, o0Var);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("io.reactivex:computation")
    public final i0<T> m1(long j10, TimeUnit timeUnit, o0<? extends T> o0Var) {
        a.g(o0Var, "other is null");
        return n1(j10, timeUnit, b.a(), o0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> o0() {
        return io.reactivex.plugins.a.S(new s(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a p0() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.n(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R q1(o<? super i0<T>, R> oVar) {
        try {
            return ((o) a.g(oVar, "convert is null")).apply(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            throw ExceptionHelper.f(th2);
        }
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> i0<R> r0(n0<? extends R, ? super T> n0Var) {
        a.g(n0Var, "lift is null");
        return io.reactivex.plugins.a.S(new u(this, n0Var));
    }

    @CheckReturnValue
    @Deprecated
    @SchedulerSupport("none")
    public final a r1() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.n(this));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> i0<R> s0(o<? super T, ? extends R> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.S(new v(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> s1() {
        return this instanceof pl.b ? ((pl.b) this).h() : io.reactivex.plugins.a.P(new SingleToFlowable(this));
    }

    @CheckReturnValue
    @Experimental
    @SchedulerSupport("none")
    public final i0<y<T>> t0() {
        return io.reactivex.plugins.a.S(new w(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Future<T> t1() {
        return (Future) d1(new io.reactivex.internal.observers.i());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> u1() {
        return this instanceof pl.c ? ((pl.c) this).d() : io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.u(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> v1() {
        return this instanceof pl.d ? ((pl.d) this).b() : io.reactivex.plugins.a.R(new SingleToObservable(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> x(o0<? extends T> o0Var) {
        return m(this, o0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<Boolean> y(Object obj) {
        return z(obj, a.d());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public final i0<T> y1(h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new SingleUnsubscribeOn(this, h0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final i0<Boolean> z(Object obj, ol.d<Object, Object> dVar) {
        a.g(obj, "value is null");
        a.g(dVar, "comparer is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.b(this, obj, dVar));
    }
}
