package io.reactivex;

import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.Experimental;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.operators.flowable.BlockingFlowableIterable;
import io.reactivex.internal.operators.flowable.FlowableAmb;
import io.reactivex.internal.operators.flowable.FlowableBuffer;
import io.reactivex.internal.operators.flowable.FlowableBufferBoundary;
import io.reactivex.internal.operators.flowable.FlowableCache;
import io.reactivex.internal.operators.flowable.FlowableCombineLatest;
import io.reactivex.internal.operators.flowable.FlowableConcatArray;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.operators.flowable.FlowableConcatWithCompletable;
import io.reactivex.internal.operators.flowable.FlowableConcatWithMaybe;
import io.reactivex.internal.operators.flowable.FlowableConcatWithSingle;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.internal.operators.flowable.FlowableDebounce;
import io.reactivex.internal.operators.flowable.FlowableDebounceTimed;
import io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther;
import io.reactivex.internal.operators.flowable.FlowableDoFinally;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.internal.operators.flowable.FlowableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe;
import io.reactivex.internal.operators.flowable.FlowableFlatMapSingle;
import io.reactivex.internal.operators.flowable.FlowableFlattenIterable;
import io.reactivex.internal.operators.flowable.FlowableFromArray;
import io.reactivex.internal.operators.flowable.FlowableFromIterable;
import io.reactivex.internal.operators.flowable.FlowableGenerate;
import io.reactivex.internal.operators.flowable.FlowableGroupBy;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.operators.flowable.FlowableInternalHelper;
import io.reactivex.internal.operators.flowable.FlowableInterval;
import io.reactivex.internal.operators.flowable.FlowableIntervalRange;
import io.reactivex.internal.operators.flowable.FlowableJoin;
import io.reactivex.internal.operators.flowable.FlowableLimit;
import io.reactivex.internal.operators.flowable.FlowableMapNotification;
import io.reactivex.internal.operators.flowable.FlowableMaterialize;
import io.reactivex.internal.operators.flowable.FlowableMergeWithCompletable;
import io.reactivex.internal.operators.flowable.FlowableMergeWithMaybe;
import io.reactivex.internal.operators.flowable.FlowableMergeWithSingle;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableOnErrorNext;
import io.reactivex.internal.operators.flowable.FlowableOnErrorReturn;
import io.reactivex.internal.operators.flowable.FlowablePublish;
import io.reactivex.internal.operators.flowable.FlowablePublishMulticast;
import io.reactivex.internal.operators.flowable.FlowableRange;
import io.reactivex.internal.operators.flowable.FlowableRangeLong;
import io.reactivex.internal.operators.flowable.FlowableRepeat;
import io.reactivex.internal.operators.flowable.FlowableRepeatUntil;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.operators.flowable.FlowableReplay;
import io.reactivex.internal.operators.flowable.FlowableRetryBiPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import io.reactivex.internal.operators.flowable.FlowableSampleTimed;
import io.reactivex.internal.operators.flowable.FlowableScanSeed;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqualSingle;
import io.reactivex.internal.operators.flowable.FlowableSkipLast;
import io.reactivex.internal.operators.flowable.FlowableSkipLastTimed;
import io.reactivex.internal.operators.flowable.FlowableSkipUntil;
import io.reactivex.internal.operators.flowable.FlowableSubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableSwitchMap;
import io.reactivex.internal.operators.flowable.FlowableTake;
import io.reactivex.internal.operators.flowable.FlowableTakeLast;
import io.reactivex.internal.operators.flowable.FlowableTakeLastOne;
import io.reactivex.internal.operators.flowable.FlowableTakeLastTimed;
import io.reactivex.internal.operators.flowable.FlowableTakeUntil;
import io.reactivex.internal.operators.flowable.FlowableThrottleFirstTimed;
import io.reactivex.internal.operators.flowable.FlowableThrottleLatest;
import io.reactivex.internal.operators.flowable.FlowableTimeout;
import io.reactivex.internal.operators.flowable.FlowableTimeoutTimed;
import io.reactivex.internal.operators.flowable.FlowableTimer;
import io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableUsing;
import io.reactivex.internal.operators.flowable.FlowableWindow;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundary;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundarySupplier;
import io.reactivex.internal.operators.flowable.FlowableWithLatestFrom;
import io.reactivex.internal.operators.flowable.FlowableWithLatestFromMany;
import io.reactivex.internal.operators.flowable.FlowableZip;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.operators.flowable.a1;
import io.reactivex.internal.operators.flowable.b0;
import io.reactivex.internal.operators.flowable.b1;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.c1;
import io.reactivex.internal.operators.flowable.d1;
import io.reactivex.internal.operators.flowable.e0;
import io.reactivex.internal.operators.flowable.f0;
import io.reactivex.internal.operators.flowable.f1;
import io.reactivex.internal.operators.flowable.g1;
import io.reactivex.internal.operators.flowable.h0;
import io.reactivex.internal.operators.flowable.h1;
import io.reactivex.internal.operators.flowable.i0;
import io.reactivex.internal.operators.flowable.i1;
import io.reactivex.internal.operators.flowable.j0;
import io.reactivex.internal.operators.flowable.j1;
import io.reactivex.internal.operators.flowable.k0;
import io.reactivex.internal.operators.flowable.k1;
import io.reactivex.internal.operators.flowable.l0;
import io.reactivex.internal.operators.flowable.l1;
import io.reactivex.internal.operators.flowable.m0;
import io.reactivex.internal.operators.flowable.n0;
import io.reactivex.internal.operators.flowable.o0;
import io.reactivex.internal.operators.flowable.p;
import io.reactivex.internal.operators.flowable.p0;
import io.reactivex.internal.operators.flowable.q;
import io.reactivex.internal.operators.flowable.r;
import io.reactivex.internal.operators.flowable.r0;
import io.reactivex.internal.operators.flowable.s;
import io.reactivex.internal.operators.flowable.t;
import io.reactivex.internal.operators.flowable.t0;
import io.reactivex.internal.operators.flowable.u;
import io.reactivex.internal.operators.flowable.u0;
import io.reactivex.internal.operators.flowable.v;
import io.reactivex.internal.operators.flowable.v0;
import io.reactivex.internal.operators.flowable.w;
import io.reactivex.internal.operators.flowable.w0;
import io.reactivex.internal.operators.flowable.x;
import io.reactivex.internal.operators.flowable.x0;
import io.reactivex.internal.operators.flowable.y;
import io.reactivex.internal.operators.flowable.y0;
import io.reactivex.internal.operators.flowable.z;
import io.reactivex.internal.operators.flowable.z0;
import io.reactivex.internal.operators.mixed.FlowableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.FlowableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.FlowableConcatMapSingle;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapSingle;
import io.reactivex.internal.subscribers.ForEachWhileSubscriber;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscribers.StrictSubscriber;
import io.reactivex.internal.subscribers.f;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.subscribers.TestSubscriber;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import ol.b;
import ol.c;
import ol.d;
import ol.e;
import ol.g;
import ol.h;
import ol.i;
import ol.k;
import ol.l;
import ol.m;
import ol.n;
import org.reactivestreams.o;
import org.xbill.DNS.TTL;

public abstract class j<T> implements o<T> {

    /* renamed from: a  reason: collision with root package name */
    static final int f90358a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> A0(o<? extends o<? extends T>> oVar, int i10) {
        return Z2(oVar).S0(Functions.k(), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> A3(T t10, T t11, T t12, T t13, T t14) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        a.g(t12, "item3 is null");
        a.g(t13, "item4 is null");
        a.g(t14, "item5 is null");
        return S2(t10, t11, t12, t13, t14);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, R> j<R> A8(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        return H8(Functions.y(hVar), false, Y(), oVar, oVar2, oVar3);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> B0(o<? extends T> oVar, o<? extends T> oVar2) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        return E0(oVar, oVar2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> B3(T t10, T t11, T t12, T t13, T t14, T t15) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        a.g(t12, "item3 is null");
        a.g(t13, "item4 is null");
        a.g(t14, "item5 is null");
        a.g(t15, "item6 is null");
        return S2(t10, t11, t12, t13, t14, t15);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> B6(o<? extends o<? extends T>> oVar) {
        return Z2(oVar).q6(Functions.k());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, R> j<R> B8(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        return H8(Functions.z(iVar), false, Y(), oVar, oVar2, oVar3, oVar4);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> C0(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        return E0(oVar, oVar2, oVar3);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> C1(Callable<? extends o<? extends T>> callable) {
        a.g(callable, "supplier is null");
        return io.reactivex.plugins.a.P(new p(callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> C3(T t10, T t11, T t12, T t13, T t14, T t15, T t16) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        a.g(t12, "item3 is null");
        a.g(t13, "item4 is null");
        a.g(t14, "item5 is null");
        a.g(t15, "item6 is null");
        a.g(t16, "item7 is null");
        return S2(t10, t11, t12, t13, t14, t15, t16);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> C6(o<? extends o<? extends T>> oVar, int i10) {
        return Z2(oVar).r6(Functions.k(), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, R> j<R> C8(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, ol.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        return H8(Functions.A(jVar), false, Y(), oVar, oVar2, oVar3, oVar4, oVar5);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> D0(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3, o<? extends T> oVar4) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        return E0(oVar, oVar2, oVar3, oVar4);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> D3(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        a.g(t12, "item3 is null");
        a.g(t13, "item4 is null");
        a.g(t14, "item5 is null");
        a.g(t15, "item6 is null");
        a.g(t16, "item7 is null");
        a.g(t17, "item8 is null");
        return S2(t10, t11, t12, t13, t14, t15, t16, t17);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> D6(o<? extends o<? extends T>> oVar) {
        return E6(oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, R> j<R> D8(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        a.g(oVar6, "source6 is null");
        return H8(Functions.B(kVar), false, Y(), oVar, oVar2, oVar3, oVar4, oVar5, oVar6);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> E0(o<? extends T>... oVarArr) {
        return oVarArr.length == 0 ? l2() : oVarArr.length == 1 ? Z2(oVarArr[0]) : io.reactivex.plugins.a.P(new FlowableConcatArray(oVarArr, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> E3(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        a.g(t12, "item3 is null");
        a.g(t13, "item4 is null");
        a.g(t14, "item5 is null");
        a.g(t15, "item6 is null");
        a.g(t16, "item7 is null");
        a.g(t17, "item8 is null");
        a.g(t18, "item9 is null");
        return S2(t10, t11, t12, t13, t14, t15, t16, t17, t18);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> E6(o<? extends o<? extends T>> oVar, int i10) {
        return Z2(oVar).w6(Functions.k(), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> j<R> E8(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        a.g(oVar6, "source6 is null");
        a.g(oVar7, "source7 is null");
        return H8(Functions.C(lVar), false, Y(), oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> F0(o<? extends T>... oVarArr) {
        return oVarArr.length == 0 ? l2() : oVarArr.length == 1 ? Z2(oVarArr[0]) : io.reactivex.plugins.a.P(new FlowableConcatArray(oVarArr, true));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> F3(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18, T t19) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        a.g(t12, "item3 is null");
        a.g(t13, "item4 is null");
        a.g(t14, "item5 is null");
        a.g(t15, "item6 is null");
        a.g(t16, "item7 is null");
        a.g(t17, "item8 is null");
        a.g(t18, "item9 is null");
        a.g(t19, "item10 is null");
        return S2(t10, t11, t12, t13, t14, t15, t16, t17, t18, t19);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> i0<Boolean> F5(o<? extends T> oVar, o<? extends T> oVar2) {
        return I5(oVar, oVar2, a.d(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> j<R> F8(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, o<? extends T8> oVar8, m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        a.g(oVar6, "source6 is null");
        a.g(oVar7, "source7 is null");
        a.g(oVar8, "source8 is null");
        return H8(Functions.D(mVar), false, Y(), oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> G0(int i10, int i11, o<? extends T>... oVarArr) {
        a.g(oVarArr, "sources is null");
        a.h(i10, "maxConcurrency");
        a.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableConcatMapEager(new FlowableFromArray(oVarArr), Functions.k(), i10, i11, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> i0<Boolean> G5(o<? extends T> oVar, o<? extends T> oVar2, int i10) {
        return I5(oVar, oVar2, a.d(), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> j<R> G8(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, o<? extends T8> oVar8, o<? extends T9> oVar9, n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        a.g(oVar6, "source6 is null");
        a.g(oVar7, "source7 is null");
        a.g(oVar8, "source8 is null");
        a.g(oVar9, "source9 is null");
        return H8(Functions.E(nVar), false, Y(), oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8, oVar9);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> H0(o<? extends T>... oVarArr) {
        return G0(Y(), Y(), oVarArr);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> i0<Boolean> H5(o<? extends T> oVar, o<? extends T> oVar2, d<? super T, ? super T> dVar) {
        return I5(oVar, oVar2, dVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> j<R> H8(ol.o<? super Object[], ? extends R> oVar, boolean z10, int i10, o<? extends T>... oVarArr) {
        if (oVarArr.length == 0) {
            return l2();
        }
        a.g(oVar, "zipper is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableZip(oVarArr, (Iterable) null, oVar, i10, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> I0(int i10, int i11, o<? extends T>... oVarArr) {
        return S2(oVarArr).c1(Functions.k(), i10, i11, true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> i0<Boolean> I5(o<? extends T> oVar, o<? extends T> oVar2, d<? super T, ? super T> dVar, int i10) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(dVar, "isEqual is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.S(new FlowableSequenceEqualSingle(oVar, oVar2, dVar, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> j<R> I8(Iterable<? extends o<? extends T>> iterable, ol.o<? super Object[], ? extends R> oVar, boolean z10, int i10) {
        a.g(oVar, "zipper is null");
        a.g(iterable, "sources is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableZip((o<? extends T>[]) null, iterable, oVar, i10, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> J0(o<? extends T>... oVarArr) {
        return I0(Y(), Y(), oVarArr);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> K0(Iterable<? extends o<? extends T>> iterable) {
        a.g(iterable, "sources is null");
        return Y2(iterable).Y0(Functions.k());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> L0(o<? extends o<? extends T>> oVar) {
        return M0(oVar, Y(), true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> M0(o<? extends o<? extends T>> oVar, int i10, boolean z10) {
        return Z2(oVar).Z0(Functions.k(), i10, z10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> N0(Iterable<? extends o<? extends T>> iterable) {
        return O0(iterable, Y(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> N3(Iterable<? extends o<? extends T>> iterable) {
        return Y2(iterable).s2(Functions.k());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> O0(Iterable<? extends o<? extends T>> iterable, int i10, int i11) {
        a.g(iterable, "sources is null");
        a.h(i10, "maxConcurrency");
        a.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableConcatMapEager(new FlowableFromIterable(iterable), Functions.k(), i10, i11, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> O3(Iterable<? extends o<? extends T>> iterable, int i10) {
        return Y2(iterable).t2(Functions.k(), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static j<Integer> O4(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i11);
        } else if (i11 == 0) {
            return l2();
        } else {
            if (i11 == 1) {
                return w3(Integer.valueOf(i10));
            }
            if (((long) i10) + ((long) (i11 - 1)) <= TTL.MAX_VALUE) {
                return io.reactivex.plugins.a.P(new FlowableRange(i10, i11));
            }
            throw new IllegalArgumentException("Integer overflow");
        }
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> P0(o<? extends o<? extends T>> oVar) {
        return Q0(oVar, Y(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> P3(Iterable<? extends o<? extends T>> iterable, int i10, int i11) {
        return Y2(iterable).D2(Functions.k(), false, i10, i11);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static j<Long> P4(long j10, long j11) {
        int i10 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j11);
        } else if (i10 == 0) {
            return l2();
        } else {
            if (j11 == 1) {
                return w3(Long.valueOf(j10));
            }
            long j12 = (j11 - 1) + j10;
            if (j10 <= 0 || j12 >= 0) {
                return io.reactivex.plugins.a.P(new FlowableRangeLong(j10, j11));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> Q0(o<? extends o<? extends T>> oVar, int i10, int i11) {
        a.g(oVar, "sources is null");
        a.h(i10, "maxConcurrency");
        a.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.m(oVar, Functions.k(), i10, i11, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> Q3(o<? extends o<? extends T>> oVar) {
        return R3(oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> R3(o<? extends o<? extends T>> oVar, int i10) {
        return Z2(oVar).t2(Functions.k(), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> S2(T... tArr) {
        a.g(tArr, "items is null");
        return tArr.length == 0 ? l2() : tArr.length == 1 ? w3(tArr[0]) : io.reactivex.plugins.a.P(new FlowableFromArray(tArr));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> S3(o<? extends T> oVar, o<? extends T> oVar2) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        return S2(oVar, oVar2).C2(Functions.k(), false, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> S7(o<T> oVar) {
        a.g(oVar, "onSubscribe is null");
        if (!(oVar instanceof j)) {
            return io.reactivex.plugins.a.P(new h0(oVar));
        }
        throw new IllegalArgumentException("unsafeCreate(Flowable) should be upgraded");
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> T2(Callable<? extends T> callable) {
        a.g(callable, "supplier is null");
        return io.reactivex.plugins.a.P(new e0(callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> T3(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        return S2(oVar, oVar2, oVar3).C2(Functions.k(), false, 3);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> U2(Future<? extends T> future) {
        a.g(future, "future is null");
        return io.reactivex.plugins.a.P(new f0(future, 0, (TimeUnit) null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> U3(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3, o<? extends T> oVar4) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        return S2(oVar, oVar2, oVar3, oVar4).C2(Functions.k(), false, 4);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public static <T, D> j<T> U7(Callable<? extends D> callable, ol.o<? super D, ? extends o<? extends T>> oVar, g<? super D> gVar) {
        return V7(callable, oVar, gVar, true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> V2(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        a.g(future, "future is null");
        a.g(timeUnit, "unit is null");
        return io.reactivex.plugins.a.P(new f0(future, j10, timeUnit));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> V3(int i10, int i11, o<? extends T>... oVarArr) {
        return S2(oVarArr).D2(Functions.k(), false, i10, i11);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public static <T, D> j<T> V7(Callable<? extends D> callable, ol.o<? super D, ? extends o<? extends T>> oVar, g<? super D> gVar, boolean z10) {
        a.g(callable, "resourceSupplier is null");
        a.g(oVar, "sourceSupplier is null");
        a.g(gVar, "resourceDisposer is null");
        return io.reactivex.plugins.a.P(new FlowableUsing(callable, oVar, gVar, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public static <T> j<T> W2(Future<? extends T> future, long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return V2(future, j10, timeUnit).m6(h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> W3(o<? extends T>... oVarArr) {
        return S2(oVarArr).t2(Functions.k(), oVarArr.length);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public static <T> j<T> X2(Future<? extends T> future, h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return U2(future).m6(h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> X3(int i10, int i11, o<? extends T>... oVarArr) {
        return S2(oVarArr).D2(Functions.k(), true, i10, i11);
    }

    public static int Y() {
        return f90358a;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> Y2(Iterable<? extends T> iterable) {
        a.g(iterable, "source is null");
        return io.reactivex.plugins.a.P(new FlowableFromIterable(iterable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> Y3(o<? extends T>... oVarArr) {
        return S2(oVarArr).C2(Functions.k(), true, oVarArr.length);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> Z2(o<? extends T> oVar) {
        if (oVar instanceof j) {
            return io.reactivex.plugins.a.P((j) oVar);
        }
        a.g(oVar, "source is null");
        return io.reactivex.plugins.a.P(new h0(oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> Z3(Iterable<? extends o<? extends T>> iterable) {
        return Y2(iterable).B2(Functions.k(), true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    private j<T> a2(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, ol.a aVar2) {
        a.g(gVar, "onNext is null");
        a.g(gVar2, "onError is null");
        a.g(aVar, "onComplete is null");
        a.g(aVar2, "onAfterTerminate is null");
        return io.reactivex.plugins.a.P(new w(this, gVar, gVar2, aVar, aVar2));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, S> j<T> a3(Callable<S> callable, b<S, i<T>> bVar) {
        a.g(bVar, "generator is null");
        return d3(callable, FlowableInternalHelper.i(bVar), Functions.h());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> a4(Iterable<? extends o<? extends T>> iterable, int i10) {
        return Y2(iterable).C2(Functions.k(), true, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, S> j<T> b3(Callable<S> callable, b<S, i<T>> bVar, g<? super S> gVar) {
        a.g(bVar, "generator is null");
        return d3(callable, FlowableInternalHelper.i(bVar), gVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> b4(Iterable<? extends o<? extends T>> iterable, int i10, int i11) {
        return Y2(iterable).D2(Functions.k(), true, i10, i11);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, S> j<T> c3(Callable<S> callable, c<S, i<T>, S> cVar) {
        return d3(callable, cVar, Functions.h());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> c4(o<? extends o<? extends T>> oVar) {
        return d4(oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, S> j<T> d3(Callable<S> callable, c<S, i<T>, S> cVar, g<? super S> gVar) {
        a.g(callable, "initialState is null");
        a.g(cVar, "generator is null");
        a.g(gVar, "disposeState is null");
        return io.reactivex.plugins.a.P(new FlowableGenerate(callable, cVar, gVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> d4(o<? extends o<? extends T>> oVar, int i10) {
        return Z2(oVar).C2(Functions.k(), true, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, R> j<R> e0(Iterable<? extends o<? extends T>> iterable, ol.o<? super Object[], ? extends R> oVar) {
        return f0(iterable, oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> e3(g<i<T>> gVar) {
        a.g(gVar, "generator is null");
        return d3(Functions.u(), FlowableInternalHelper.j(gVar), Functions.h());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> e4(o<? extends T> oVar, o<? extends T> oVar2) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        return S2(oVar, oVar2).C2(Functions.k(), true, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> f(Iterable<? extends o<? extends T>> iterable) {
        a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.P(new FlowableAmb((o<? extends T>[]) null, iterable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> j<R> f0(Iterable<? extends o<? extends T>> iterable, ol.o<? super Object[], ? extends R> oVar, int i10) {
        a.g(iterable, "sources is null");
        a.g(oVar, "combiner is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableCombineLatest(iterable, oVar, i10, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> f4(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        return S2(oVar, oVar2, oVar3).C2(Functions.k(), true, 3);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> g(o<? extends T>... oVarArr) {
        a.g(oVarArr, "sources is null");
        int length = oVarArr.length;
        return length == 0 ? l2() : length == 1 ? Z2(oVarArr[0]) : io.reactivex.plugins.a.P(new FlowableAmb(oVarArr, (Iterable) null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, R> j<R> g0(ol.o<? super Object[], ? extends R> oVar, o<? extends T>... oVarArr) {
        return q0(oVarArr, oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> g4(o<? extends T> oVar, o<? extends T> oVar2, o<? extends T> oVar3, o<? extends T> oVar4) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        return S2(oVar, oVar2, oVar3, oVar4).C2(Functions.k(), true, 4);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T1, T2, R> j<R> h0(o<? extends T1> oVar, o<? extends T2> oVar2, c<? super T1, ? super T2, ? extends R> cVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        return g0(Functions.x(cVar), oVar, oVar2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, R> j<R> i0(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        return g0(Functions.y(hVar), oVar, oVar2, oVar3);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, R> j<R> j0(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        return g0(Functions.z(iVar), oVar, oVar2, oVar3, oVar4);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, R> j<R> k0(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, ol.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        return g0(Functions.A(jVar), oVar, oVar2, oVar3, oVar4, oVar5);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, R> j<R> l0(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        a.g(oVar6, "source6 is null");
        return g0(Functions.B(kVar), oVar, oVar2, oVar3, oVar4, oVar5, oVar6);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public static <T> j<T> l2() {
        return io.reactivex.plugins.a.P(a0.f88549b);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public static <T> j<T> l4() {
        return io.reactivex.plugins.a.P(r0.f88814b);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> j<R> m0(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        a.g(oVar6, "source6 is null");
        a.g(oVar7, "source7 is null");
        return g0(Functions.C(lVar), oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> m2(Throwable th2) {
        a.g(th2, "throwable is null");
        return n2(Functions.m(th2));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> j<R> n0(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, o<? extends T8> oVar8, m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        a.g(oVar6, "source6 is null");
        a.g(oVar7, "source7 is null");
        a.g(oVar8, "source8 is null");
        return g0(Functions.D(mVar), oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> n2(Callable<? extends Throwable> callable) {
        a.g(callable, "supplier is null");
        return io.reactivex.plugins.a.P(new b0(callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> j<R> o0(o<? extends T1> oVar, o<? extends T2> oVar2, o<? extends T3> oVar3, o<? extends T4> oVar4, o<? extends T5> oVar5, o<? extends T6> oVar6, o<? extends T7> oVar7, o<? extends T8> oVar8, o<? extends T9> oVar9, n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        a.g(oVar5, "source5 is null");
        a.g(oVar6, "source6 is null");
        a.g(oVar7, "source7 is null");
        a.g(oVar8, "source8 is null");
        a.g(oVar9, "source9 is null");
        return g0(Functions.E(nVar), oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8, oVar9);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public static j<Long> o3(long j10, long j11, TimeUnit timeUnit) {
        return p3(j10, j11, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, R> j<R> p0(o<? extends T>[] oVarArr, ol.o<? super Object[], ? extends R> oVar) {
        return q0(oVarArr, oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public static j<Long> p3(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableInterval(Math.max(0, j10), Math.max(0, j11), timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> j<R> q0(o<? extends T>[] oVarArr, ol.o<? super Object[], ? extends R> oVar, int i10) {
        a.g(oVarArr, "sources is null");
        if (oVarArr.length == 0) {
            return l2();
        }
        a.g(oVar, "combiner is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableCombineLatest(oVarArr, oVar, i10, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public static j<Long> q3(long j10, TimeUnit timeUnit) {
        return p3(j10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, R> j<R> r0(Iterable<? extends o<? extends T>> iterable, ol.o<? super Object[], ? extends R> oVar) {
        return s0(iterable, oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public static j<Long> r3(long j10, TimeUnit timeUnit, h0 h0Var) {
        return p3(j10, j10, timeUnit, h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, R> j<R> s0(Iterable<? extends o<? extends T>> iterable, ol.o<? super Object[], ? extends R> oVar, int i10) {
        a.g(iterable, "sources is null");
        a.g(oVar, "combiner is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableCombineLatest(iterable, oVar, i10, true));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public static j<Long> s3(long j10, long j11, long j12, long j13, TimeUnit timeUnit) {
        return t3(j10, j11, j12, j13, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, R> j<R> t0(ol.o<? super Object[], ? extends R> oVar, int i10, o<? extends T>... oVarArr) {
        return w0(oVarArr, oVar, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public static j<Long> t3(long j10, long j11, long j12, long j13, TimeUnit timeUnit, h0 h0Var) {
        long j14 = j11;
        long j15 = j12;
        TimeUnit timeUnit2 = timeUnit;
        h0 h0Var2 = h0Var;
        int i10 = (j14 > 0 ? 1 : (j14 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j14);
        } else if (i10 == 0) {
            return l2().E1(j15, timeUnit2, h0Var2);
        } else {
            long j16 = j10 + (j14 - 1);
            if (j10 <= 0 || j16 >= 0) {
                a.g(timeUnit2, "unit is null");
                a.g(h0Var2, "scheduler is null");
                return io.reactivex.plugins.a.P(new FlowableIntervalRange(j10, j16, Math.max(0, j15), Math.max(0, j13), timeUnit, h0Var));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    private j<T> t7(long j10, TimeUnit timeUnit, o<? extends T> oVar, h0 h0Var) {
        a.g(timeUnit, "timeUnit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableTimeoutTimed(this, j10, timeUnit, h0Var, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, R> j<R> u0(ol.o<? super Object[], ? extends R> oVar, o<? extends T>... oVarArr) {
        return w0(oVarArr, oVar, Y());
    }

    private <U, V> j<T> u7(o<U> oVar, ol.o<? super T, ? extends o<V>> oVar2, o<? extends T> oVar3) {
        a.g(oVar2, "itemTimeoutIndicator is null");
        return io.reactivex.plugins.a.P(new FlowableTimeout(this, oVar, oVar2, oVar3));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T, R> j<R> v0(o<? extends T>[] oVarArr, ol.o<? super Object[], ? extends R> oVar) {
        return w0(oVarArr, oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public static j<Long> v7(long j10, TimeUnit timeUnit) {
        return w7(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> j<R> v8(Iterable<? extends o<? extends T>> iterable, ol.o<? super Object[], ? extends R> oVar) {
        a.g(oVar, "zipper is null");
        a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.P(new FlowableZip((o<? extends T>[]) null, iterable, oVar, Y(), false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> j<R> w0(o<? extends T>[] oVarArr, ol.o<? super Object[], ? extends R> oVar, int i10) {
        a.g(oVarArr, "sources is null");
        a.g(oVar, "combiner is null");
        a.h(i10, "bufferSize");
        return oVarArr.length == 0 ? l2() : io.reactivex.plugins.a.P(new FlowableCombineLatest(oVarArr, oVar, i10, true));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> w3(T t10) {
        a.g(t10, "item is null");
        return io.reactivex.plugins.a.P(new l0(t10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public static j<Long> w7(long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableTimer(Math.max(0, j10), timeUnit, h0Var));
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [ol.o<? super java.lang.Object[], ? extends R>, java.lang.Object, ol.o] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @io.reactivex.annotations.CheckReturnValue
    @io.reactivex.annotations.BackpressureSupport(io.reactivex.annotations.BackpressureKind.FULL)
    @io.reactivex.annotations.NonNull
    @io.reactivex.annotations.SchedulerSupport("none")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T, R> io.reactivex.j<R> w8(org.reactivestreams.o<? extends org.reactivestreams.o<? extends T>> r1, ol.o<? super java.lang.Object[], ? extends R> r2) {
        /*
            java.lang.String r0 = "zipper is null"
            io.reactivex.internal.functions.a.g(r2, r0)
            io.reactivex.j r1 = Z2(r1)
            io.reactivex.i0 r1 = r1.D7()
            ol.o r2 = io.reactivex.internal.operators.flowable.FlowableInternalHelper.n(r2)
            io.reactivex.j r1 = r1.e0(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.j.w8(org.reactivestreams.o, ol.o):io.reactivex.j");
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> x1(m<T> mVar, BackpressureStrategy backpressureStrategy) {
        a.g(mVar, "source is null");
        a.g(backpressureStrategy, "mode is null");
        return io.reactivex.plugins.a.P(new FlowableCreate(mVar, backpressureStrategy));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> x3(T t10, T t11) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        return S2(t10, t11);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, R> j<R> x8(o<? extends T1> oVar, o<? extends T2> oVar2, c<? super T1, ? super T2, ? extends R> cVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        return H8(Functions.x(cVar), false, Y(), oVar, oVar2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> y0(Iterable<? extends o<? extends T>> iterable) {
        a.g(iterable, "sources is null");
        return Y2(iterable).Z0(Functions.k(), 2, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> y3(T t10, T t11, T t12) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        a.g(t12, "item3 is null");
        return S2(t10, t11, t12);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, R> j<R> y8(o<? extends T1> oVar, o<? extends T2> oVar2, c<? super T1, ? super T2, ? extends R> cVar, boolean z10) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        return H8(Functions.x(cVar), z10, Y(), oVar, oVar2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static <T> j<T> z0(o<? extends o<? extends T>> oVar) {
        return A0(oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T> j<T> z3(T t10, T t11, T t12, T t13) {
        a.g(t10, "item1 is null");
        a.g(t11, "item2 is null");
        a.g(t12, "item3 is null");
        a.g(t13, "item4 is null");
        return S2(t10, t11, t12, t13);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, R> j<R> z8(o<? extends T1> oVar, o<? extends T2> oVar2, c<? super T1, ? super T2, ? extends R> cVar, boolean z10, int i10) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        return H8(Functions.x(cVar), z10, i10, oVar, oVar2);
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void A(g<? super T> gVar, g<? super Throwable> gVar2) {
        io.reactivex.internal.operators.flowable.h.b(this, gVar, gVar2, Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<T> A1(ol.o<? super T, ? extends o<U>> oVar) {
        a.g(oVar, "debounceIndicator is null");
        return io.reactivex.plugins.a.P(new FlowableDebounce(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> A2(ol.o<? super T, ? extends o<? extends R>> oVar, ol.o<Throwable, ? extends o<? extends R>> oVar2, Callable<? extends o<? extends R>> callable, int i10) {
        a.g(oVar, "onNextMapper is null");
        a.g(oVar2, "onErrorMapper is null");
        a.g(callable, "onCompleteSupplier is null");
        return R3(new FlowableMapNotification(this, oVar, oVar2, callable), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final j<T> A4() {
        return io.reactivex.plugins.a.P(new FlowableOnBackpressureLatest(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<T> A5(o<U> oVar) {
        a.g(oVar, "sampler is null");
        return io.reactivex.plugins.a.P(new FlowableSamplePublisher(this, oVar, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> A6(@NonNull ol.o<? super T, ? extends o0<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new FlowableSwitchMapSingle(this, oVar, true));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final j<io.reactivex.schedulers.d<T>> A7(TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return L3(Functions.w(timeUnit, h0Var));
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final void B(g<? super T> gVar, g<? super Throwable> gVar2, int i10) {
        io.reactivex.internal.operators.flowable.h.c(this, gVar, gVar2, Functions.f87961c, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> B1(T t10) {
        a.g(t10, "defaultItem is null");
        return p6(w3(t10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> B2(ol.o<? super T, ? extends o<? extends R>> oVar, boolean z10) {
        return D2(oVar, z10, Y(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> B4(ol.o<? super Throwable, ? extends o<? extends T>> oVar) {
        a.g(oVar, "resumeFunction is null");
        return io.reactivex.plugins.a.P(new FlowableOnErrorNext(this, oVar, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<T> B5(o<U> oVar, boolean z10) {
        a.g(oVar, "sampler is null");
        return io.reactivex.plugins.a.P(new FlowableSamplePublisher(this, oVar, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final <R> R B7(ol.o<? super j<T>, R> oVar) {
        try {
            return ((ol.o) a.g(oVar, "converter is null")).apply(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            throw ExceptionHelper.f(th2);
        }
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void C(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar) {
        io.reactivex.internal.operators.flowable.h.b(this, gVar, gVar2, aVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> C2(ol.o<? super T, ? extends o<? extends R>> oVar, boolean z10, int i10) {
        return D2(oVar, z10, i10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> C4(o<? extends T> oVar) {
        a.g(oVar, "next is null");
        return B4(Functions.n(oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> C5(R r10, c<R, ? super T, R> cVar) {
        a.g(r10, "initialValue is null");
        return E5(Functions.m(r10), cVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Future<T> C7() {
        return (Future) o6(new f());
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final void D(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, int i10) {
        io.reactivex.internal.operators.flowable.h.c(this, gVar, gVar2, aVar, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> D1(long j10, TimeUnit timeUnit) {
        return F1(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> D2(ol.o<? super T, ? extends o<? extends R>> oVar, boolean z10, int i10, int i11) {
        a.g(oVar, "mapper is null");
        a.h(i10, "maxConcurrency");
        a.h(i11, "bufferSize");
        if (!(this instanceof pl.m)) {
            return io.reactivex.plugins.a.P(new FlowableFlatMap(this, oVar, z10, i10, i11));
        }
        Object call = ((pl.m) this).call();
        return call == null ? l2() : w0.a(call, oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> D4(ol.o<? super Throwable, ? extends T> oVar) {
        a.g(oVar, "valueSupplier is null");
        return io.reactivex.plugins.a.P(new FlowableOnErrorReturn(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> D5(c<T, T, T> cVar) {
        a.g(cVar, "accumulator is null");
        return io.reactivex.plugins.a.P(new x0(this, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<List<T>> D7() {
        return io.reactivex.plugins.a.S(new i1(this));
    }

    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final void E(org.reactivestreams.p<? super T> pVar) {
        io.reactivex.internal.operators.flowable.h.d(this, pVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> E1(long j10, TimeUnit timeUnit, h0 h0Var) {
        return F1(j10, timeUnit, h0Var, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final a E2(ol.o<? super T, ? extends g> oVar) {
        return F2(oVar, false, Integer.MAX_VALUE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> E4(T t10) {
        a.g(t10, "item is null");
        return D4(Functions.n(t10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> E5(Callable<R> callable, c<R, ? super T, R> cVar) {
        a.g(callable, "seedSupplier is null");
        a.g(cVar, "accumulator is null");
        return io.reactivex.plugins.a.P(new FlowableScanSeed(this, callable, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<List<T>> E7(int i10) {
        a.h(i10, "capacityHint");
        return io.reactivex.plugins.a.S(new i1(this, Functions.f(i10)));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<List<T>> F(int i10) {
        return G(i10, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> F1(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new q(this, Math.max(0, j10), timeUnit, h0Var, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final a F2(ol.o<? super T, ? extends g> oVar, boolean z10, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.O(new FlowableFlatMapCompletableCompletable(this, oVar, z10, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> F4(o<? extends T> oVar) {
        a.g(oVar, "next is null");
        return io.reactivex.plugins.a.P(new FlowableOnErrorNext(this, Functions.n(oVar), true));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final j<T> F6(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.P(new FlowableTake(this, j10));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final <U extends Collection<? super T>> i0<U> F7(Callable<U> callable) {
        a.g(callable, "collectionSupplier is null");
        return io.reactivex.plugins.a.S(new i1(this, callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<List<T>> G(int i10, int i11) {
        return H(i10, i11, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> G1(long j10, TimeUnit timeUnit, boolean z10) {
        return F1(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U> j<U> G2(ol.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return H2(oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> G3(T t10) {
        a.g(t10, "defaultItem");
        return io.reactivex.plugins.a.S(new n0(this, t10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> G4() {
        return io.reactivex.plugins.a.P(new s(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> G6(long j10, TimeUnit timeUnit) {
        return S6(v7(j10, timeUnit));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <K> i0<Map<K, T>> G7(ol.o<? super T, ? extends K> oVar) {
        a.g(oVar, "keySelector is null");
        return c0(HashMapSupplier.asCallable(), Functions.F(oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U extends Collection<? super T>> j<U> H(int i10, int i11, Callable<U> callable) {
        a.h(i10, "count");
        a.h(i11, ParentalControlsAnalysis.LABEL_SKIP);
        a.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new FlowableBuffer(this, i10, i11, callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<T> H1(ol.o<? super T, ? extends o<U>> oVar) {
        a.g(oVar, "itemDelayIndicator is null");
        return s2(FlowableInternalHelper.c(oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<U> H2(ol.o<? super T, ? extends Iterable<? extends U>> oVar, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableFlattenIterable(this, oVar, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final q<T> H3() {
        return io.reactivex.plugins.a.Q(new m0(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final io.reactivex.parallel.a<T> H4() {
        return io.reactivex.parallel.a.y(this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    public final j<T> H6(long j10, TimeUnit timeUnit, h0 h0Var) {
        return S6(w7(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, V>> H7(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2) {
        a.g(oVar, "keySelector is null");
        a.g(oVar2, "valueSelector is null");
        return c0(HashMapSupplier.asCallable(), Functions.G(oVar, oVar2));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U extends Collection<? super T>> j<U> I(int i10, Callable<U> callable) {
        return H(i10, i10, callable);
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [ol.o<? super T, ? extends org.reactivestreams.o<V>>, ol.o] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @io.reactivex.annotations.CheckReturnValue
    @io.reactivex.annotations.BackpressureSupport(io.reactivex.annotations.BackpressureKind.FULL)
    @io.reactivex.annotations.SchedulerSupport("none")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <U, V> io.reactivex.j<T> I1(org.reactivestreams.o<U> r1, ol.o<? super T, ? extends org.reactivestreams.o<V>> r2) {
        /*
            r0 = this;
            io.reactivex.j r1 = r0.L1(r1)
            io.reactivex.j r1 = r1.H1(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.j.I1(org.reactivestreams.o, ol.o):io.reactivex.j");
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U, V> j<V> I2(ol.o<? super T, ? extends Iterable<? extends U>> oVar, c<? super T, ? super U, ? extends V> cVar) {
        a.g(oVar, "mapper is null");
        a.g(cVar, "resultSelector is null");
        return y2(FlowableInternalHelper.a(oVar), cVar, false, Y(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<T> I3() {
        return io.reactivex.plugins.a.S(new n0(this, null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final io.reactivex.parallel.a<T> I4(int i10) {
        a.h(i10, "parallelism");
        return io.reactivex.parallel.a.z(this, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> I6(int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? io.reactivex.plugins.a.P(new j0(this)) : i10 == 1 ? io.reactivex.plugins.a.P(new FlowableTakeLastOne(this)) : io.reactivex.plugins.a.P(new FlowableTakeLast(this, i10));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, V>> I7(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2, Callable<? extends Map<K, V>> callable) {
        a.g(oVar, "keySelector is null");
        a.g(oVar2, "valueSelector is null");
        return c0(callable, Functions.G(oVar, oVar2));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<List<T>> J(long j10, long j11, TimeUnit timeUnit) {
        return L(j10, j11, timeUnit, io.reactivex.schedulers.b.a(), ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> J1(long j10, TimeUnit timeUnit) {
        return K1(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U, V> j<V> J2(ol.o<? super T, ? extends Iterable<? extends U>> oVar, c<? super T, ? super U, ? extends V> cVar, int i10) {
        a.g(oVar, "mapper is null");
        a.g(cVar, "resultSelector is null");
        return y2(FlowableInternalHelper.a(oVar), cVar, false, Y(), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> J3(n<? extends R, ? super T> nVar) {
        a.g(nVar, "lifter is null");
        return io.reactivex.plugins.a.P(new o0(this, nVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final io.reactivex.parallel.a<T> J4(int i10, int i11) {
        a.h(i10, "parallelism");
        a.h(i11, "prefetch");
        return io.reactivex.parallel.a.A(this, i10, i11);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> J5() {
        return io.reactivex.plugins.a.P(new y0(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> J6(long j10, long j11, TimeUnit timeUnit) {
        return L6(j10, j11, timeUnit, io.reactivex.schedulers.b.a(), false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final <K> i0<Map<K, Collection<T>>> J7(ol.o<? super T, ? extends K> oVar) {
        return M7(oVar, Functions.k(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U, R> j<R> J8(Iterable<U> iterable, c<? super T, ? super U, ? extends R> cVar) {
        a.g(iterable, "other is null");
        a.g(cVar, "zipper is null");
        return io.reactivex.plugins.a.P(new l1(this, iterable, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<List<T>> K(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        return L(j10, j11, timeUnit, h0Var, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> K1(long j10, TimeUnit timeUnit, h0 h0Var) {
        return L1(w7(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final <R> j<R> K2(ol.o<? super T, ? extends w<? extends R>> oVar) {
        return L2(oVar, false, Integer.MAX_VALUE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final j<T> K3(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.P(new FlowableLimit(this, j10));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> K4(ol.o<? super j<T>, ? extends o<R>> oVar) {
        return L4(oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> K5() {
        return M4().T8();
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> K6(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        return L6(j10, j11, timeUnit, h0Var, false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, Collection<V>>> K7(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2) {
        return M7(oVar, oVar2, HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U, R> j<R> K8(o<? extends U> oVar, c<? super T, ? super U, ? extends R> cVar) {
        a.g(oVar, "other is null");
        return x8(this, oVar, cVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public final <U extends Collection<? super T>> j<U> L(long j10, long j11, TimeUnit timeUnit, h0 h0Var, Callable<U> callable) {
        TimeUnit timeUnit2 = timeUnit;
        a.g(timeUnit2, "unit is null");
        h0 h0Var2 = h0Var;
        a.g(h0Var2, "scheduler is null");
        Callable<U> callable2 = callable;
        a.g(callable2, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.k(this, j10, j11, timeUnit2, h0Var2, callable2, Integer.MAX_VALUE, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<T> L1(o<U> oVar) {
        a.g(oVar, "subscriptionIndicator is null");
        return io.reactivex.plugins.a.P(new FlowableDelaySubscriptionOther(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> L2(ol.o<? super T, ? extends w<? extends R>> oVar, boolean z10, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.P(new FlowableFlatMapMaybe(this, oVar, z10, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> L3(ol.o<? super T, ? extends R> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new p0(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> L4(ol.o<? super j<T>, ? extends o<? extends R>> oVar, int i10) {
        a.g(oVar, "selector is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new FlowablePublishMulticast(this, oVar, i10, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> L5(T t10) {
        a.g(t10, "defaultItem is null");
        return io.reactivex.plugins.a.S(new a1(this, t10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> L6(long j10, long j11, TimeUnit timeUnit, h0 h0Var, boolean z10, int i10) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        a.h(i10, "bufferSize");
        if (j10 >= 0) {
            return io.reactivex.plugins.a.P(new FlowableTakeLastTimed(this, j10, j11, timeUnit, h0Var, i10, z10));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, Collection<V>>> L7(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2, Callable<Map<K, Collection<V>>> callable) {
        return M7(oVar, oVar2, callable, ArrayListSupplier.asFunction());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U, R> j<R> L8(o<? extends U> oVar, c<? super T, ? super U, ? extends R> cVar, boolean z10) {
        return y8(this, oVar, cVar, z10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<List<T>> M(long j10, TimeUnit timeUnit) {
        return P(j10, timeUnit, io.reactivex.schedulers.b.a(), Integer.MAX_VALUE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @Deprecated
    @SchedulerSupport("none")
    public final <T2> j<T2> M1() {
        return io.reactivex.plugins.a.P(new r(this, Functions.k()));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final <R> j<R> M2(ol.o<? super T, ? extends o0<? extends R>> oVar) {
        return N2(oVar, false, Integer.MAX_VALUE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<y<T>> M3() {
        return io.reactivex.plugins.a.P(new FlowableMaterialize(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final io.reactivex.flowables.a<T> M4() {
        return N4(Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final q<T> M5() {
        return io.reactivex.plugins.a.Q(new z0(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> M6(long j10, TimeUnit timeUnit) {
        return P6(j10, timeUnit, io.reactivex.schedulers.b.a(), false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, Collection<V>>> M7(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2, Callable<? extends Map<K, Collection<V>>> callable, ol.o<? super K, ? extends Collection<? super V>> oVar3) {
        a.g(oVar, "keySelector is null");
        a.g(oVar2, "valueSelector is null");
        a.g(callable, "mapSupplier is null");
        a.g(oVar3, "collectionFactory is null");
        return c0(callable, Functions.H(oVar, oVar2, oVar3));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U, R> j<R> M8(o<? extends U> oVar, c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10) {
        return z8(this, oVar, cVar, z10, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<List<T>> N(long j10, TimeUnit timeUnit, int i10) {
        return P(j10, timeUnit, io.reactivex.schedulers.b.a(), i10);
    }

    @CheckReturnValue
    @Experimental
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> N1(ol.o<? super T, y<R>> oVar) {
        a.g(oVar, "selector is null");
        return io.reactivex.plugins.a.P(new r(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> N2(ol.o<? super T, ? extends o0<? extends R>> oVar, boolean z10, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.P(new FlowableFlatMapSingle(this, oVar, z10, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final io.reactivex.flowables.a<T> N4(int i10) {
        a.h(i10, "bufferSize");
        return FlowablePublish.Z8(this, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<T> N5() {
        return io.reactivex.plugins.a.S(new a1(this, null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> N6(long j10, TimeUnit timeUnit, h0 h0Var) {
        return P6(j10, timeUnit, h0Var, false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final z<T> N7() {
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.observable.n0(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<List<T>> O(long j10, TimeUnit timeUnit, h0 h0Var) {
        return Q(j10, timeUnit, h0Var, Integer.MAX_VALUE, ArrayListSupplier.asCallable(), false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> O1() {
        return Q1(Functions.k(), Functions.g());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b O2(g<? super T> gVar) {
        return g6(gVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> O5(long j10) {
        return j10 <= 0 ? io.reactivex.plugins.a.P(this) : io.reactivex.plugins.a.P(new b1(this, j10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> O6(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        return P6(j10, timeUnit, h0Var, z10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<List<T>> O7() {
        return Q7(Functions.p());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<List<T>> P(long j10, TimeUnit timeUnit, h0 h0Var, int i10) {
        return Q(j10, timeUnit, h0Var, i10, ArrayListSupplier.asCallable(), false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <K> j<T> P1(ol.o<? super T, K> oVar) {
        return Q1(oVar, Functions.g());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b P2(ol.r<? super T> rVar) {
        return R2(rVar, Functions.f87964f, Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> P5(long j10, TimeUnit timeUnit) {
        return X5(v7(j10, timeUnit));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> P6(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10, int i10) {
        return L6(Long.MAX_VALUE, j10, timeUnit, h0Var, z10, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<List<T>> P7(int i10) {
        return R7(Functions.p(), i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final <U extends Collection<? super T>> j<U> Q(long j10, TimeUnit timeUnit, h0 h0Var, int i10, Callable<U> callable, boolean z10) {
        a.g(timeUnit, "unit is null");
        h0 h0Var2 = h0Var;
        a.g(h0Var2, "scheduler is null");
        Callable<U> callable2 = callable;
        a.g(callable2, "bufferSupplier is null");
        int i11 = i10;
        a.h(i11, "count");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.k(this, j10, j10, timeUnit, h0Var2, callable2, i11, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <K> j<T> Q1(ol.o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        a.g(oVar, "keySelector is null");
        a.g(callable, "collectionSupplier is null");
        return io.reactivex.plugins.a.P(new t(this, oVar, callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b Q2(ol.r<? super T> rVar, g<? super Throwable> gVar) {
        return R2(rVar, gVar, Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> Q4(int i10) {
        return o4(io.reactivex.internal.schedulers.c.f90217a, true, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> Q5(long j10, TimeUnit timeUnit, h0 h0Var) {
        return X5(w7(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> Q6(long j10, TimeUnit timeUnit, boolean z10) {
        return P6(j10, timeUnit, io.reactivex.schedulers.b.a(), z10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final i0<List<T>> Q7(Comparator<? super T> comparator) {
        a.g(comparator, "comparator is null");
        return D7().s0(Functions.o(comparator));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <TOpening, TClosing> j<List<T>> R(j<? extends TOpening> jVar, ol.o<? super TOpening, ? extends o<? extends TClosing>> oVar) {
        return S(jVar, oVar, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> R0(ol.o<? super T, ? extends o<? extends R>> oVar) {
        return S0(oVar, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> R1() {
        return T1(Functions.k());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @NonNull
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b R2(ol.r<? super T> rVar, g<? super Throwable> gVar, ol.a aVar) {
        a.g(rVar, "onNext is null");
        a.g(gVar, "onError is null");
        a.g(aVar, "onComplete is null");
        ForEachWhileSubscriber forEachWhileSubscriber = new ForEachWhileSubscriber(rVar, gVar, aVar);
        k6(forEachWhileSubscriber);
        return forEachWhileSubscriber;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final q<T> R4(c<T, T, T> cVar) {
        a.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.Q(new t0(this, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> R5(int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? io.reactivex.plugins.a.P(this) : io.reactivex.plugins.a.P(new FlowableSkipLast(this, i10));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> R6(ol.r<? super T> rVar) {
        a.g(rVar, "stopPredicate is null");
        return io.reactivex.plugins.a.P(new f1(this, rVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final i0<List<T>> R7(Comparator<? super T> comparator, int i10) {
        a.g(comparator, "comparator is null");
        return E7(i10).s0(Functions.o(comparator));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <TOpening, TClosing, U extends Collection<? super T>> j<U> S(j<? extends TOpening> jVar, ol.o<? super TOpening, ? extends o<? extends TClosing>> oVar, Callable<U> callable) {
        a.g(jVar, "openingIndicator is null");
        a.g(oVar, "closingIndicator is null");
        a.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new FlowableBufferBoundary(this, jVar, oVar, callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> S0(ol.o<? super T, ? extends o<? extends R>> oVar, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        if (!(this instanceof pl.m)) {
            return io.reactivex.plugins.a.P(new FlowableConcatMap(this, oVar, i10, ErrorMode.IMMEDIATE));
        }
        Object call = ((pl.m) this).call();
        return call == null ? l2() : w0.a(call, oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> S1(d<? super T, ? super T> dVar) {
        a.g(dVar, "comparer is null");
        return io.reactivex.plugins.a.P(new u(this, Functions.k(), dVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <R> i0<R> S4(R r10, c<R, ? super T, R> cVar) {
        a.g(r10, "seed is null");
        a.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.S(new u0(this, r10, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final j<T> S5(long j10, TimeUnit timeUnit) {
        return V5(j10, timeUnit, io.reactivex.schedulers.b.a(), false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<T> S6(o<U> oVar) {
        a.g(oVar, "other is null");
        return io.reactivex.plugins.a.P(new FlowableTakeUntil(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <B> j<List<T>> T(Callable<? extends o<B>> callable) {
        return U(callable, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final a T0(ol.o<? super T, ? extends g> oVar) {
        return U0(oVar, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <K> j<T> T1(ol.o<? super T, K> oVar) {
        a.g(oVar, "keySelector is null");
        return io.reactivex.plugins.a.P(new u(this, oVar, a.d()));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <R> i0<R> T4(Callable<R> callable, c<R, ? super T, R> cVar) {
        a.g(callable, "seedSupplier is null");
        a.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.S(new v0(this, callable, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("custom")
    public final j<T> T5(long j10, TimeUnit timeUnit, h0 h0Var) {
        return V5(j10, timeUnit, h0Var, false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> T6(ol.r<? super T> rVar) {
        a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.P(new g1(this, rVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> T7(h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableUnsubscribeOn(this, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <B, U extends Collection<? super T>> j<U> U(Callable<? extends o<B>> callable, Callable<U> callable2) {
        a.g(callable, "boundaryIndicatorSupplier is null");
        a.g(callable2, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.i(this, callable, callable2));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final a U0(ol.o<? super T, ? extends g> oVar, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.O(new FlowableConcatMapCompletable(this, oVar, ErrorMode.IMMEDIATE, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> U1(g<? super T> gVar) {
        a.g(gVar, "onAfterNext is null");
        return io.reactivex.plugins.a.P(new v(this, gVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> U4() {
        return V4(Long.MAX_VALUE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("custom")
    public final j<T> U5(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        return V5(j10, timeUnit, h0Var, z10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final TestSubscriber<T> U6() {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>();
        k6(testSubscriber);
        return testSubscriber;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <B> j<List<T>> V(o<B> oVar) {
        return X(oVar, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final a V0(ol.o<? super T, ? extends g> oVar) {
        return X0(oVar, true, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> V1(ol.a aVar) {
        return a2(Functions.h(), Functions.h(), Functions.f87961c, aVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> V4(long j10) {
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 >= 0) {
            return i10 == 0 ? l2() : io.reactivex.plugins.a.P(new FlowableRepeat(this, j10));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> V5(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10, int i10) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableSkipLastTimed(this, j10, timeUnit, h0Var, i10 << 1, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final TestSubscriber<T> V6(long j10) {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>(j10);
        k6(testSubscriber);
        return testSubscriber;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <B> j<List<T>> W(o<B> oVar, int i10) {
        a.h(i10, "initialCapacity");
        return X(oVar, Functions.f(i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final a W0(ol.o<? super T, ? extends g> oVar, boolean z10) {
        return X0(oVar, z10, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> W1(ol.a aVar) {
        a.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.P(new FlowableDoFinally(this, aVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> W4(e eVar) {
        a.g(eVar, "stop is null");
        return io.reactivex.plugins.a.P(new FlowableRepeatUntil(this, eVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final j<T> W5(long j10, TimeUnit timeUnit, boolean z10) {
        return V5(j10, timeUnit, io.reactivex.schedulers.b.a(), z10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final TestSubscriber<T> W6(long j10, boolean z10) {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>(j10);
        if (z10) {
            testSubscriber.cancel();
        }
        k6(testSubscriber);
        return testSubscriber;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<j<T>> W7(long j10) {
        return Y7(j10, j10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <B, U extends Collection<? super T>> j<U> X(o<B> oVar, Callable<U> callable) {
        a.g(oVar, "boundaryIndicator is null");
        a.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.j(this, oVar, callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final a X0(ol.o<? super T, ? extends g> oVar, boolean z10, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.O(new FlowableConcatMapCompletable(this, oVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> X1(ol.a aVar) {
        return d2(Functions.h(), Functions.f87965g, aVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> X4(ol.o<? super j<Object>, ? extends o<?>> oVar) {
        a.g(oVar, "handler is null");
        return io.reactivex.plugins.a.P(new FlowableRepeatWhen(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<T> X5(o<U> oVar) {
        a.g(oVar, "other is null");
        return io.reactivex.plugins.a.P(new FlowableSkipUntil(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> X6(long j10, TimeUnit timeUnit) {
        return Y6(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<j<T>> X7(long j10, long j11) {
        return Y7(j10, j11, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> Y0(ol.o<? super T, ? extends o<? extends R>> oVar) {
        return Z0(oVar, 2, true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> Y1(ol.a aVar) {
        return a2(Functions.h(), Functions.h(), aVar, Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> Y4(ol.o<? super j<T>, ? extends o<R>> oVar) {
        a.g(oVar, "selector is null");
        return FlowableReplay.e9(FlowableInternalHelper.d(this), oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> Y5(ol.r<? super T> rVar) {
        a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.P(new c1(this, rVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> Y6(long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableThrottleFirstTimed(this, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<j<T>> Y7(long j10, long j11, int i10) {
        a.i(j11, ParentalControlsAnalysis.LABEL_SKIP);
        a.i(j10, "count");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableWindow(this, j10, j11, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> Z() {
        return a0(16);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> Z0(ol.o<? super T, ? extends o<? extends R>> oVar, int i10, boolean z10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        if (this instanceof pl.m) {
            Object call = ((pl.m) this).call();
            return call == null ? l2() : w0.a(call, oVar);
        }
        return io.reactivex.plugins.a.P(new FlowableConcatMap(this, oVar, i10, z10 ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> Z1(g<? super y<T>> gVar) {
        a.g(gVar, "onNotification is null");
        return a2(Functions.t(gVar), Functions.s(gVar), Functions.r(gVar), Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> Z4(ol.o<? super j<T>, ? extends o<R>> oVar, int i10) {
        a.g(oVar, "selector is null");
        a.h(i10, "bufferSize");
        return FlowableReplay.e9(FlowableInternalHelper.e(this, i10), oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> Z5() {
        return D7().s1().L3(Functions.o(Functions.p())).G2(Functions.k());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> Z6(long j10, TimeUnit timeUnit) {
        return w5(j10, timeUnit);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<j<T>> Z7(long j10, long j11, TimeUnit timeUnit) {
        return b8(j10, j11, timeUnit, io.reactivex.schedulers.b.a(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> a0(int i10) {
        a.h(i10, "initialCapacity");
        return io.reactivex.plugins.a.P(new FlowableCache(this, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> a1(ol.o<? super T, ? extends o<? extends R>> oVar) {
        return b1(oVar, Y(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final <R> j<R> a5(ol.o<? super j<T>, ? extends o<R>> oVar, int i10, long j10, TimeUnit timeUnit) {
        return b5(oVar, i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> a6(Comparator<? super T> comparator) {
        a.g(comparator, "sortFunction");
        return D7().s1().L3(Functions.o(comparator)).G2(Functions.k());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<T> a7(long j10, TimeUnit timeUnit, h0 h0Var) {
        return x5(j10, timeUnit, h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<j<T>> a8(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        return b8(j10, j11, timeUnit, h0Var, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<U> b0(Class<U> cls) {
        a.g(cls, "clazz is null");
        return L3(Functions.e(cls));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> b1(ol.o<? super T, ? extends o<? extends R>> oVar, int i10, int i11) {
        a.g(oVar, "mapper is null");
        a.h(i10, "maxConcurrency");
        a.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableConcatMapEager(this, oVar, i10, i11, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> b2(org.reactivestreams.p<? super T> pVar) {
        a.g(pVar, "subscriber is null");
        return a2(FlowableInternalHelper.m(pVar), FlowableInternalHelper.l(pVar), FlowableInternalHelper.k(pVar), Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public final <R> j<R> b5(ol.o<? super j<T>, ? extends o<R>> oVar, int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(oVar, "selector is null");
        a.g(timeUnit, "unit is null");
        a.h(i10, "bufferSize");
        a.g(h0Var, "scheduler is null");
        return FlowableReplay.e9(FlowableInternalHelper.f(this, i10, j10, timeUnit, h0Var), oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> b6(Iterable<? extends T> iterable) {
        return E0(Y2(iterable), this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> b7(long j10, TimeUnit timeUnit) {
        return d7(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public final j<j<T>> b8(long j10, long j11, TimeUnit timeUnit, h0 h0Var, int i10) {
        int i11 = i10;
        a.h(i11, "bufferSize");
        a.i(j10, "timespan");
        long j12 = j11;
        a.i(j12, "timeskip");
        h0 h0Var2 = h0Var;
        a.g(h0Var2, "scheduler is null");
        TimeUnit timeUnit2 = timeUnit;
        a.g(timeUnit2, "unit is null");
        return io.reactivex.plugins.a.P(new k1(this, j10, j12, timeUnit2, h0Var2, Long.MAX_VALUE, i11, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final i0<Boolean> c(ol.r<? super T> rVar) {
        a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.flowable.e(this, rVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <U> i0<U> c0(Callable<? extends U> callable, b<? super U, ? super T> bVar) {
        a.g(callable, "initialItemSupplier is null");
        a.g(bVar, "collector is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.flowable.l(this, callable, bVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> c1(ol.o<? super T, ? extends o<? extends R>> oVar, int i10, int i11, boolean z10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "maxConcurrency");
        a.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableConcatMapEager(this, oVar, i10, i11, z10 ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> c2(g<? super Throwable> gVar) {
        g h10 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return a2(h10, gVar, aVar, aVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public final <R> j<R> c5(ol.o<? super j<T>, ? extends o<R>> oVar, int i10, h0 h0Var) {
        a.g(oVar, "selector is null");
        a.g(h0Var, "scheduler is null");
        a.h(i10, "bufferSize");
        return FlowableReplay.e9(FlowableInternalHelper.e(this, i10), FlowableInternalHelper.h(oVar, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> c6(T t10) {
        a.g(t10, "value is null");
        return E0(w3(t10), this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<T> c7(long j10, TimeUnit timeUnit, h0 h0Var) {
        return d7(j10, timeUnit, h0Var, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<j<T>> c8(long j10, TimeUnit timeUnit) {
        return h8(j10, timeUnit, io.reactivex.schedulers.b.a(), Long.MAX_VALUE, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <U> i0<U> d0(U u10, b<? super U, ? super T> bVar) {
        a.g(u10, "initialItem is null");
        return c0(Functions.m(u10), bVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> d2(g<? super org.reactivestreams.q> gVar, ol.q qVar, ol.a aVar) {
        a.g(gVar, "onSubscribe is null");
        a.g(qVar, "onRequest is null");
        a.g(aVar, "onCancel is null");
        return io.reactivex.plugins.a.P(new x(this, gVar, qVar, aVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final <R> j<R> d5(ol.o<? super j<T>, ? extends o<R>> oVar, long j10, TimeUnit timeUnit) {
        return e5(oVar, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> d6(o<? extends T> oVar) {
        a.g(oVar, "other is null");
        return E0(oVar, this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> d7(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableThrottleLatest(this, j10, timeUnit, h0Var, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<j<T>> d8(long j10, TimeUnit timeUnit, long j11) {
        return h8(j10, timeUnit, io.reactivex.schedulers.b.a(), j11, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> e1(ol.o<? super T, ? extends o<? extends R>> oVar, boolean z10) {
        return c1(oVar, Y(), Y(), z10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> e2(g<? super T> gVar) {
        g h10 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return a2(gVar, h10, aVar, aVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public final <R> j<R> e5(ol.o<? super j<T>, ? extends o<R>> oVar, long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(oVar, "selector is null");
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return FlowableReplay.e9(FlowableInternalHelper.g(this, j10, timeUnit, h0Var), oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> e6(T... tArr) {
        j S2 = S2(tArr);
        if (S2 == l2()) {
            return io.reactivex.plugins.a.P(this);
        }
        return E0(S2, this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> e7(long j10, TimeUnit timeUnit, boolean z10) {
        return d7(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<j<T>> e8(long j10, TimeUnit timeUnit, long j11, boolean z10) {
        return h8(j10, timeUnit, io.reactivex.schedulers.b.a(), j11, z10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U> j<U> f1(ol.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return g1(oVar, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> f2(ol.q qVar) {
        return d2(Functions.h(), qVar, Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <K> j<io.reactivex.flowables.b<K, T>> f3(ol.o<? super T, ? extends K> oVar) {
        return i3(oVar, Functions.k(), false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public final <R> j<R> f5(ol.o<? super j<T>, ? extends o<R>> oVar, h0 h0Var) {
        a.g(oVar, "selector is null");
        a.g(h0Var, "scheduler is null");
        return FlowableReplay.e9(FlowableInternalHelper.d(this), FlowableInternalHelper.h(oVar, h0Var));
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b f6() {
        return j6(Functions.h(), Functions.f87964f, Functions.f87961c, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> f7(long j10, TimeUnit timeUnit) {
        return y1(j10, timeUnit);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<j<T>> f8(long j10, TimeUnit timeUnit, h0 h0Var) {
        return h8(j10, timeUnit, h0Var, Long.MAX_VALUE, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<U> g1(ol.o<? super T, ? extends Iterable<? extends U>> oVar, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableFlattenIterable(this, oVar, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> g2(g<? super org.reactivestreams.q> gVar) {
        return d2(gVar, Functions.f87965g, Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <K, V> j<io.reactivex.flowables.b<K, V>> g3(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2) {
        return i3(oVar, oVar2, false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final io.reactivex.flowables.a<T> g5() {
        return FlowableReplay.d9(this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b g6(g<? super T> gVar) {
        return j6(gVar, Functions.f87964f, Functions.f87961c, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<T> g7(long j10, TimeUnit timeUnit, h0 h0Var) {
        return z1(j10, timeUnit, h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<j<T>> g8(long j10, TimeUnit timeUnit, h0 h0Var, long j11) {
        return h8(j10, timeUnit, h0Var, j11, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> h(o<? extends T> oVar) {
        a.g(oVar, "other is null");
        return g(this, oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> h1(ol.o<? super T, ? extends w<? extends R>> oVar) {
        return i1(oVar, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> h2(ol.a aVar) {
        return a2(Functions.h(), Functions.a(aVar), aVar, Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <K, V> j<io.reactivex.flowables.b<K, V>> h3(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2, boolean z10) {
        return i3(oVar, oVar2, z10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> h4(@NonNull g gVar) {
        a.g(gVar, "other is null");
        return io.reactivex.plugins.a.P(new FlowableMergeWithCompletable(this, gVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final io.reactivex.flowables.a<T> h5(int i10) {
        a.h(i10, "bufferSize");
        return FlowableReplay.Z8(this, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b h6(g<? super T> gVar, g<? super Throwable> gVar2) {
        return j6(gVar, gVar2, Functions.f87961c, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<io.reactivex.schedulers.d<T>> h7() {
        return k7(TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final j<j<T>> h8(long j10, TimeUnit timeUnit, h0 h0Var, long j11, boolean z10) {
        return i8(j10, timeUnit, h0Var, j11, z10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final i0<Boolean> i(ol.r<? super T> rVar) {
        a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.flowable.f(this, rVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> i1(ol.o<? super T, ? extends w<? extends R>> oVar, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableConcatMapMaybe(this, oVar, ErrorMode.IMMEDIATE, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final q<T> i2(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.Q(new y(this, j10));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <K, V> j<io.reactivex.flowables.b<K, V>> i3(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2, boolean z10, int i10) {
        a.g(oVar, "keySelector is null");
        a.g(oVar2, "valueSelector is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableGroupBy(this, oVar, oVar2, i10, z10, (ol.o) null));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> i4(@NonNull w<? extends T> wVar) {
        a.g(wVar, "other is null");
        return io.reactivex.plugins.a.P(new FlowableMergeWithMaybe(this, wVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final io.reactivex.flowables.a<T> i5(int i10, long j10, TimeUnit timeUnit) {
        return j5(i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b i6(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar) {
        return j6(gVar, gVar2, aVar, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<io.reactivex.schedulers.d<T>> i7(h0 h0Var) {
        return k7(TimeUnit.MILLISECONDS, h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public final j<j<T>> i8(long j10, TimeUnit timeUnit, h0 h0Var, long j11, boolean z10, int i10) {
        int i11 = i10;
        a.h(i11, "bufferSize");
        h0 h0Var2 = h0Var;
        a.g(h0Var2, "scheduler is null");
        TimeUnit timeUnit2 = timeUnit;
        a.g(timeUnit2, "unit is null");
        long j12 = j11;
        a.i(j12, "count");
        return io.reactivex.plugins.a.P(new k1(this, j10, j10, timeUnit2, h0Var2, j12, i11, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final <R> R j(@NonNull k<T, ? extends R> kVar) {
        return ((k) a.g(kVar, "converter is null")).a(this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> j1(ol.o<? super T, ? extends w<? extends R>> oVar) {
        return l1(oVar, true, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final i0<T> j2(long j10, T t10) {
        if (j10 >= 0) {
            a.g(t10, "defaultItem is null");
            return io.reactivex.plugins.a.S(new z(this, j10, t10));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <K, V> j<io.reactivex.flowables.b<K, V>> j3(ol.o<? super T, ? extends K> oVar, ol.o<? super T, ? extends V> oVar2, boolean z10, int i10, ol.o<? super g<Object>, ? extends Map<K, Object>> oVar3) {
        a.g(oVar, "keySelector is null");
        a.g(oVar2, "valueSelector is null");
        a.h(i10, "bufferSize");
        a.g(oVar3, "evictingMapFactory is null");
        return io.reactivex.plugins.a.P(new FlowableGroupBy(this, oVar, oVar2, i10, z10, oVar3));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> j4(@NonNull o0<? extends T> o0Var) {
        a.g(o0Var, "other is null");
        return io.reactivex.plugins.a.P(new FlowableMergeWithSingle(this, o0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final io.reactivex.flowables.a<T> j5(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        a.h(i10, "bufferSize");
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        a.h(i10, "bufferSize");
        return FlowableReplay.b9(this, j10, timeUnit, h0Var, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @NonNull
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b j6(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, g<? super org.reactivestreams.q> gVar3) {
        a.g(gVar, "onNext is null");
        a.g(gVar2, "onError is null");
        a.g(aVar, "onComplete is null");
        a.g(gVar3, "onSubscribe is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(gVar, gVar2, aVar, gVar3);
        k6(lambdaSubscriber);
        return lambdaSubscriber;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<io.reactivex.schedulers.d<T>> j7(TimeUnit timeUnit) {
        return k7(timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <B> j<j<T>> j8(Callable<? extends o<B>> callable) {
        return k8(callable, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final T k() {
        io.reactivex.internal.subscribers.d dVar = new io.reactivex.internal.subscribers.d();
        k6(dVar);
        T a10 = dVar.a();
        if (a10 != null) {
            return a10;
        }
        throw new NoSuchElementException();
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> k1(ol.o<? super T, ? extends w<? extends R>> oVar, boolean z10) {
        return l1(oVar, z10, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<T> k2(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.S(new z(this, j10, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <K> j<io.reactivex.flowables.b<K, T>> k3(ol.o<? super T, ? extends K> oVar, boolean z10) {
        return i3(oVar, Functions.k(), z10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> k4(o<? extends T> oVar) {
        a.g(oVar, "other is null");
        return S3(this, oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final io.reactivex.flowables.a<T> k5(int i10, h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return FlowableReplay.f9(h5(i10), h0Var);
    }

    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final void k6(o<? super T> oVar) {
        a.g(oVar, "s is null");
        try {
            org.reactivestreams.p<? super Object> h02 = io.reactivex.plugins.a.h0(this, oVar);
            a.g(h02, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            l6(h02);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<io.reactivex.schedulers.d<T>> k7(TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new h1(this, timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("none")
    public final <B> j<j<T>> k8(Callable<? extends o<B>> callable, int i10) {
        a.g(callable, "boundaryIndicatorSupplier is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableWindowBoundarySupplier(this, callable, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final T l(T t10) {
        io.reactivex.internal.subscribers.d dVar = new io.reactivex.internal.subscribers.d();
        k6(dVar);
        T a10 = dVar.a();
        return a10 != null ? a10 : t10;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> l1(ol.o<? super T, ? extends w<? extends R>> oVar, boolean z10, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableConcatMapMaybe(this, oVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("none")
    public final <TRight, TLeftEnd, TRightEnd, R> j<R> l3(o<? extends TRight> oVar, ol.o<? super T, ? extends o<TLeftEnd>> oVar2, ol.o<? super TRight, ? extends o<TRightEnd>> oVar3, c<? super T, ? super j<TRight>, ? extends R> cVar) {
        a.g(oVar, "other is null");
        a.g(oVar2, "leftEnd is null");
        a.g(oVar3, "rightEnd is null");
        a.g(cVar, "resultSelector is null");
        return io.reactivex.plugins.a.P(new FlowableGroupJoin(this, oVar, oVar2, oVar3, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    public final io.reactivex.flowables.a<T> l5(long j10, TimeUnit timeUnit) {
        return m5(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    /* access modifiers changed from: protected */
    public abstract void l6(org.reactivestreams.p<? super T> pVar);

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> l7(long j10, TimeUnit timeUnit) {
        return t7(j10, timeUnit, (o) null, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <B> j<j<T>> l8(o<B> oVar) {
        return m8(oVar, Y());
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void m(g<? super T> gVar) {
        Iterator it2 = n().iterator();
        while (it2.hasNext()) {
            try {
                gVar.accept(it2.next());
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                ((io.reactivex.disposables.b) it2).dispose();
                throw ExceptionHelper.f(th2);
            }
        }
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> m1(ol.o<? super T, ? extends o0<? extends R>> oVar) {
        return n1(oVar, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> m3() {
        return io.reactivex.plugins.a.P(new i0(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> m4(h0 h0Var) {
        return o4(h0Var, false, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final io.reactivex.flowables.a<T> m5(long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return FlowableReplay.a9(this, j10, timeUnit, h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> m6(@NonNull h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return n6(h0Var, !(this instanceof FlowableCreate));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    public final j<T> m7(long j10, TimeUnit timeUnit, h0 h0Var) {
        return t7(j10, timeUnit, (o) null, h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("none")
    public final <B> j<j<T>> m8(o<B> oVar, int i10) {
        a.g(oVar, "boundaryIndicator is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableWindowBoundary(this, oVar, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Iterable<T> n() {
        return o(Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> n1(ol.o<? super T, ? extends o0<? extends R>> oVar, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableConcatMapSingle(this, oVar, ErrorMode.IMMEDIATE, i10));
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final a n3() {
        return io.reactivex.plugins.a.O(new k0(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final j<T> n4(h0 h0Var, boolean z10) {
        return o4(h0Var, z10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final io.reactivex.flowables.a<T> n5(h0 h0Var) {
        a.g(h0Var, "scheduler is null");
        return FlowableReplay.f9(g5(), h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> n6(@NonNull h0 h0Var, boolean z10) {
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableSubscribeOn(this, h0Var, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> n7(long j10, TimeUnit timeUnit, h0 h0Var, o<? extends T> oVar) {
        a.g(oVar, "other is null");
        return t7(j10, timeUnit, oVar, h0Var);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final <U, V> j<j<T>> n8(o<U> oVar, ol.o<? super U, ? extends o<V>> oVar2) {
        return o8(oVar, oVar2, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Iterable<T> o(int i10) {
        a.h(i10, "bufferSize");
        return new BlockingFlowableIterable(this, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> o1(ol.o<? super T, ? extends o0<? extends R>> oVar) {
        return q1(oVar, true, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> o2(ol.r<? super T> rVar) {
        a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.P(new c0(this, rVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> o4(h0 h0Var, boolean z10, int i10) {
        a.g(h0Var, "scheduler is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new FlowableObserveOn(this, h0Var, z10, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> o5() {
        return q5(Long.MAX_VALUE, Functions.c());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final <E extends org.reactivestreams.p<? super T>> E o6(E e10) {
        subscribe(e10);
        return e10;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> o7(long j10, TimeUnit timeUnit, o<? extends T> oVar) {
        a.g(oVar, "other is null");
        return t7(j10, timeUnit, oVar, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("none")
    public final <U, V> j<j<T>> o8(o<U> oVar, ol.o<? super U, ? extends o<V>> oVar2, int i10) {
        a.g(oVar, "openingIndicator is null");
        a.g(oVar2, "closingIndicator is null");
        a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new j1(this, oVar, oVar2, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> p1(ol.o<? super T, ? extends o0<? extends R>> oVar, boolean z10) {
        return q1(oVar, z10, 2);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final i0<T> p2(T t10) {
        return j2(0, t10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <U> j<U> p4(Class<U> cls) {
        a.g(cls, "clazz is null");
        return o2(Functions.l(cls)).b0(cls);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> p5(long j10) {
        return q5(j10, Functions.c());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> p6(o<? extends T> oVar) {
        a.g(oVar, "other is null");
        return io.reactivex.plugins.a.P(new d1(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final <V> j<T> p7(ol.o<? super T, ? extends o<V>> oVar) {
        return u7((o) null, oVar, (o) null);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> p8(Iterable<? extends o<?>> iterable, ol.o<? super Object[], R> oVar) {
        a.g(iterable, "others is null");
        a.g(oVar, "combiner is null");
        return io.reactivex.plugins.a.P(new FlowableWithLatestFromMany(this, iterable, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final T q() {
        io.reactivex.internal.subscribers.e eVar = new io.reactivex.internal.subscribers.e();
        k6(eVar);
        T a10 = eVar.a();
        if (a10 != null) {
            return a10;
        }
        throw new NoSuchElementException();
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> q1(ol.o<? super T, ? extends o0<? extends R>> oVar, boolean z10, int i10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new FlowableConcatMapSingle(this, oVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final q<T> q2() {
        return i2(0);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final j<T> q4() {
        return u4(Y(), false, true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> q5(long j10, ol.r<? super Throwable> rVar) {
        if (j10 >= 0) {
            a.g(rVar, "predicate is null");
            return io.reactivex.plugins.a.P(new FlowableRetryPredicate(this, j10, rVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> q6(ol.o<? super T, ? extends o<? extends R>> oVar) {
        return r6(oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <V> j<T> q7(ol.o<? super T, ? extends o<V>> oVar, j<? extends T> jVar) {
        a.g(jVar, "other is null");
        return u7((o) null, oVar, jVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <U, R> j<R> q8(o<? extends U> oVar, c<? super T, ? super U, ? extends R> cVar) {
        a.g(oVar, "other is null");
        a.g(cVar, "combiner is null");
        return io.reactivex.plugins.a.P(new FlowableWithLatestFrom(this, cVar, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final T r(T t10) {
        io.reactivex.internal.subscribers.e eVar = new io.reactivex.internal.subscribers.e();
        k6(eVar);
        T a10 = eVar.a();
        return a10 != null ? a10 : t10;
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> r1(@NonNull g gVar) {
        a.g(gVar, "other is null");
        return io.reactivex.plugins.a.P(new FlowableConcatWithCompletable(this, gVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final i0<T> r2() {
        return k2(0);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final j<T> r4(int i10) {
        return u4(i10, false, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> r5(d<? super Integer, ? super Throwable> dVar) {
        a.g(dVar, "predicate is null");
        return io.reactivex.plugins.a.P(new FlowableRetryBiPredicate(this, dVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> r6(ol.o<? super T, ? extends o<? extends R>> oVar, int i10) {
        return s6(oVar, i10, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <U, V> j<T> r7(o<U> oVar, ol.o<? super T, ? extends o<V>> oVar2) {
        a.g(oVar, "firstTimeoutIndicator is null");
        return u7(oVar, oVar2, (o) null);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <T1, T2, R> j<R> r8(o<T1> oVar, o<T2> oVar2, h<? super T, ? super T1, ? super T2, R> hVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        return u8(new o[]{oVar, oVar2}, Functions.y(hVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Iterable<T> s() {
        return new io.reactivex.internal.operators.flowable.b(this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> s1(@NonNull w<? extends T> wVar) {
        a.g(wVar, "other is null");
        return io.reactivex.plugins.a.P(new FlowableConcatWithMaybe(this, wVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> s2(ol.o<? super T, ? extends o<? extends R>> oVar) {
        return D2(oVar, false, Y(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final j<T> s4(int i10, ol.a aVar) {
        return v4(i10, false, false, aVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> s5(ol.r<? super Throwable> rVar) {
        return q5(Long.MAX_VALUE, rVar);
    }

    /* access modifiers changed from: package-private */
    public <R> j<R> s6(ol.o<? super T, ? extends o<? extends R>> oVar, int i10, boolean z10) {
        a.g(oVar, "mapper is null");
        a.h(i10, "bufferSize");
        if (!(this instanceof pl.m)) {
            return io.reactivex.plugins.a.P(new FlowableSwitchMap(this, oVar, i10, z10));
        }
        Object call = ((pl.m) this).call();
        return call == null ? l2() : w0.a(call, oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U, V> j<T> s7(o<U> oVar, ol.o<? super T, ? extends o<V>> oVar2, o<? extends T> oVar3) {
        a.g(oVar, "firstTimeoutSelector is null");
        a.g(oVar3, "other is null");
        return u7(oVar, oVar2, oVar3);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <T1, T2, T3, R> j<R> s8(o<T1> oVar, o<T2> oVar2, o<T3> oVar3, i<? super T, ? super T1, ? super T2, ? super T3, R> iVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        return u8(new o[]{oVar, oVar2, oVar3}, Functions.z(iVar));
    }

    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final void subscribe(org.reactivestreams.p<? super T> pVar) {
        if (pVar instanceof o) {
            k6((o) pVar);
            return;
        }
        a.g(pVar, "s is null");
        k6(new StrictSubscriber(pVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Iterable<T> t(T t10) {
        return new io.reactivex.internal.operators.flowable.c(this, t10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> t1(@NonNull o0<? extends T> o0Var) {
        a.g(o0Var, "other is null");
        return io.reactivex.plugins.a.P(new FlowableConcatWithSingle(this, o0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <R> j<R> t2(ol.o<? super T, ? extends o<? extends R>> oVar, int i10) {
        return D2(oVar, false, i10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final j<T> t4(int i10, boolean z10) {
        return u4(i10, z10, false);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> t5(e eVar) {
        a.g(eVar, "stop is null");
        return q5(Long.MAX_VALUE, Functions.v(eVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final a t6(@NonNull ol.o<? super T, ? extends g> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new FlowableSwitchMapCompletable(this, oVar, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <T1, T2, T3, T4, R> j<R> t8(o<T1> oVar, o<T2> oVar2, o<T3> oVar3, o<T4> oVar4, ol.j<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> jVar) {
        a.g(oVar, "source1 is null");
        a.g(oVar2, "source2 is null");
        a.g(oVar3, "source3 is null");
        a.g(oVar4, "source4 is null");
        return u8(new o[]{oVar, oVar2, oVar3, oVar4}, Functions.A(jVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Iterable<T> u() {
        return new io.reactivex.internal.operators.flowable.d(this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> u1(o<? extends T> oVar) {
        a.g(oVar, "other is null");
        return B0(this, oVar);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U, R> j<R> u2(ol.o<? super T, ? extends o<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar) {
        return y2(oVar, cVar, false, Y(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<Boolean> u3() {
        return c(Functions.b());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final j<T> u4(int i10, boolean z10, boolean z11) {
        a.h(i10, "capacity");
        return io.reactivex.plugins.a.P(new FlowableOnBackpressureBuffer(this, i10, z11, z10, Functions.f87961c));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> u5(ol.o<? super j<Throwable>, ? extends o<?>> oVar) {
        a.g(oVar, "handler is null");
        return io.reactivex.plugins.a.P(new FlowableRetryWhen(this, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final a u6(@NonNull ol.o<? super T, ? extends g> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new FlowableSwitchMapCompletable(this, oVar, true));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> u8(o<?>[] oVarArr, ol.o<? super Object[], R> oVar) {
        a.g(oVarArr, "others is null");
        a.g(oVar, "combiner is null");
        return io.reactivex.plugins.a.P(new FlowableWithLatestFromMany(this, oVarArr, oVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final T v() {
        return N5().i();
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final i0<Boolean> v1(Object obj) {
        a.g(obj, "item is null");
        return i(Functions.i(obj));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U, R> j<R> v2(ol.o<? super T, ? extends o<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar, int i10) {
        return y2(oVar, cVar, false, i10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("none")
    public final <TRight, TLeftEnd, TRightEnd, R> j<R> v3(o<? extends TRight> oVar, ol.o<? super T, ? extends o<TLeftEnd>> oVar2, ol.o<? super TRight, ? extends o<TRightEnd>> oVar3, c<? super T, ? super TRight, ? extends R> cVar) {
        a.g(oVar, "other is null");
        a.g(oVar2, "leftEnd is null");
        a.g(oVar3, "rightEnd is null");
        a.g(cVar, "resultSelector is null");
        return io.reactivex.plugins.a.P(new FlowableJoin(this, oVar, oVar2, oVar3, cVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> v4(int i10, boolean z10, boolean z11, ol.a aVar) {
        a.g(aVar, "onOverflow is null");
        a.h(i10, "capacity");
        return io.reactivex.plugins.a.P(new FlowableOnBackpressureBuffer(this, i10, z11, z10, aVar));
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final void v5(org.reactivestreams.p<? super T> pVar) {
        a.g(pVar, "s is null");
        if (pVar instanceof io.reactivex.subscribers.d) {
            k6((io.reactivex.subscribers.d) pVar);
        } else {
            k6(new io.reactivex.subscribers.d(pVar));
        }
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final <R> j<R> v6(ol.o<? super T, ? extends o<? extends R>> oVar) {
        return w6(oVar, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final T w(T t10) {
        return L5(t10).i();
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final i0<Long> w1() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.flowable.o(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U, R> j<R> w2(ol.o<? super T, ? extends o<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar, boolean z10) {
        return y2(oVar, cVar, z10, Y(), Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> w4(long j10, ol.a aVar, BackpressureOverflowStrategy backpressureOverflowStrategy) {
        a.g(backpressureOverflowStrategy, "overflowStrategy is null");
        a.i(j10, "capacity");
        return io.reactivex.plugins.a.P(new FlowableOnBackpressureBufferStrategy(this, j10, aVar, backpressureOverflowStrategy));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> w5(long j10, TimeUnit timeUnit) {
        return x5(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final <R> j<R> w6(ol.o<? super T, ? extends o<? extends R>> oVar, int i10) {
        return s6(oVar, i10, true);
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void x() {
        io.reactivex.internal.operators.flowable.h.a(this);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final <R> j<R> x0(p<? super T, ? extends R> pVar) {
        return Z2(((p) a.g(pVar, "composer is null")).a(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final <U, R> j<R> x2(ol.o<? super T, ? extends o<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10) {
        return y2(oVar, cVar, z10, i10, Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final j<T> x4(boolean z10) {
        return u4(Y(), z10, true);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> x5(long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableSampleTimed(this, j10, timeUnit, h0Var, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> x6(@NonNull ol.o<? super T, ? extends w<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new FlowableSwitchMapMaybe(this, oVar, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<io.reactivex.schedulers.d<T>> x7() {
        return A7(TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.a());
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void y(g<? super T> gVar) {
        io.reactivex.internal.operators.flowable.h.b(this, gVar, Functions.f87964f, Functions.f87961c);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> y1(long j10, TimeUnit timeUnit) {
        return z1(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <U, R> j<R> y2(ol.o<? super T, ? extends o<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10, int i11) {
        a.g(oVar, "mapper is null");
        a.g(cVar, "combiner is null");
        a.h(i10, "maxConcurrency");
        a.h(i11, "bufferSize");
        return D2(FlowableInternalHelper.b(oVar, cVar), z10, i10, i11);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final j<T> y4() {
        return io.reactivex.plugins.a.P(new FlowableOnBackpressureDrop(this));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> y5(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableSampleTimed(this, j10, timeUnit, h0Var, z10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> y6(@NonNull ol.o<? super T, ? extends w<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new FlowableSwitchMapMaybe(this, oVar, true));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<io.reactivex.schedulers.d<T>> y7(h0 h0Var) {
        return A7(TimeUnit.MILLISECONDS, h0Var);
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final void z(g<? super T> gVar, int i10) {
        io.reactivex.internal.operators.flowable.h.c(this, gVar, Functions.f87964f, Functions.f87961c, i10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @NonNull
    @SchedulerSupport("custom")
    public final j<T> z1(long j10, TimeUnit timeUnit, h0 h0Var) {
        a.g(timeUnit, "unit is null");
        a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableDebounceTimed(this, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> z2(ol.o<? super T, ? extends o<? extends R>> oVar, ol.o<? super Throwable, ? extends o<? extends R>> oVar2, Callable<? extends o<? extends R>> callable) {
        a.g(oVar, "onNextMapper is null");
        a.g(oVar2, "onErrorMapper is null");
        a.g(callable, "onCompleteSupplier is null");
        return Q3(new FlowableMapNotification(this, oVar, oVar2, callable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> z4(g<? super T> gVar) {
        a.g(gVar, "onDrop is null");
        return io.reactivex.plugins.a.P(new FlowableOnBackpressureDrop(this, gVar));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> z5(long j10, TimeUnit timeUnit, boolean z10) {
        return y5(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public final <R> j<R> z6(@NonNull ol.o<? super T, ? extends o0<? extends R>> oVar) {
        a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new FlowableSwitchMapSingle(this, oVar, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<io.reactivex.schedulers.d<T>> z7(TimeUnit timeUnit) {
        return A7(timeUnit, io.reactivex.schedulers.b.a());
    }
}
