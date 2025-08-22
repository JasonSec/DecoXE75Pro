package io.reactivex;

import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.Experimental;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.ForEachWhileObserver;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.observers.e;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.mixed.ObservableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableConcatMapSingle;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle;
import io.reactivex.internal.operators.observable.BlockingObservableIterable;
import io.reactivex.internal.operators.observable.ObservableAmb;
import io.reactivex.internal.operators.observable.ObservableBuffer;
import io.reactivex.internal.operators.observable.ObservableBufferBoundary;
import io.reactivex.internal.operators.observable.ObservableCache;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableConcatMapEager;
import io.reactivex.internal.operators.observable.ObservableConcatWithCompletable;
import io.reactivex.internal.operators.observable.ObservableConcatWithMaybe;
import io.reactivex.internal.operators.observable.ObservableConcatWithSingle;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableDebounceTimed;
import io.reactivex.internal.operators.observable.ObservableDoFinally;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.observable.ObservableFlatMapMaybe;
import io.reactivex.internal.operators.observable.ObservableFlatMapSingle;
import io.reactivex.internal.operators.observable.ObservableGroupBy;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.operators.observable.ObservableInternalHelper;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableJoin;
import io.reactivex.internal.operators.observable.ObservableMergeWithCompletable;
import io.reactivex.internal.operators.observable.ObservableMergeWithMaybe;
import io.reactivex.internal.operators.observable.ObservableMergeWithSingle;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservablePublishSelector;
import io.reactivex.internal.operators.observable.ObservableRange;
import io.reactivex.internal.operators.observable.ObservableRangeLong;
import io.reactivex.internal.operators.observable.ObservableRepeat;
import io.reactivex.internal.operators.observable.ObservableRepeatUntil;
import io.reactivex.internal.operators.observable.ObservableRepeatWhen;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObservableRetryBiPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableSampleTimed;
import io.reactivex.internal.operators.observable.ObservableSampleWithObservable;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle;
import io.reactivex.internal.operators.observable.ObservableSkipLast;
import io.reactivex.internal.operators.observable.ObservableSkipLastTimed;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableSwitchMap;
import io.reactivex.internal.operators.observable.ObservableTakeLast;
import io.reactivex.internal.operators.observable.ObservableTakeLastTimed;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableThrottleFirstTimed;
import io.reactivex.internal.operators.observable.ObservableThrottleLatest;
import io.reactivex.internal.operators.observable.ObservableTimeout;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.ObservableUnsubscribeOn;
import io.reactivex.internal.operators.observable.ObservableUsing;
import io.reactivex.internal.operators.observable.ObservableWindow;
import io.reactivex.internal.operators.observable.ObservableWindowBoundary;
import io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier;
import io.reactivex.internal.operators.observable.ObservableWithLatestFrom;
import io.reactivex.internal.operators.observable.ObservableWithLatestFromMany;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.internal.operators.observable.a0;
import io.reactivex.internal.operators.observable.a1;
import io.reactivex.internal.operators.observable.b0;
import io.reactivex.internal.operators.observable.b1;
import io.reactivex.internal.operators.observable.c1;
import io.reactivex.internal.operators.observable.d0;
import io.reactivex.internal.operators.observable.e0;
import io.reactivex.internal.operators.observable.e1;
import io.reactivex.internal.operators.observable.f;
import io.reactivex.internal.operators.observable.f0;
import io.reactivex.internal.operators.observable.f1;
import io.reactivex.internal.operators.observable.g0;
import io.reactivex.internal.operators.observable.g1;
import io.reactivex.internal.operators.observable.h0;
import io.reactivex.internal.operators.observable.h1;
import io.reactivex.internal.operators.observable.i0;
import io.reactivex.internal.operators.observable.i1;
import io.reactivex.internal.operators.observable.j0;
import io.reactivex.internal.operators.observable.j1;
import io.reactivex.internal.operators.observable.k0;
import io.reactivex.internal.operators.observable.k1;
import io.reactivex.internal.operators.observable.l0;
import io.reactivex.internal.operators.observable.l1;
import io.reactivex.internal.operators.observable.m0;
import io.reactivex.internal.operators.observable.m1;
import io.reactivex.internal.operators.observable.n0;
import io.reactivex.internal.operators.observable.n1;
import io.reactivex.internal.operators.observable.o0;
import io.reactivex.internal.operators.observable.o1;
import io.reactivex.internal.operators.observable.p0;
import io.reactivex.internal.operators.observable.p1;
import io.reactivex.internal.operators.observable.q;
import io.reactivex.internal.operators.observable.q0;
import io.reactivex.internal.operators.observable.q1;
import io.reactivex.internal.operators.observable.r0;
import io.reactivex.internal.operators.observable.r1;
import io.reactivex.internal.operators.observable.s;
import io.reactivex.internal.operators.observable.s0;
import io.reactivex.internal.operators.observable.s1;
import io.reactivex.internal.operators.observable.t;
import io.reactivex.internal.operators.observable.t0;
import io.reactivex.internal.operators.observable.t1;
import io.reactivex.internal.operators.observable.u;
import io.reactivex.internal.operators.observable.u0;
import io.reactivex.internal.operators.observable.u1;
import io.reactivex.internal.operators.observable.v;
import io.reactivex.internal.operators.observable.v0;
import io.reactivex.internal.operators.observable.v1;
import io.reactivex.internal.operators.observable.w;
import io.reactivex.internal.operators.observable.w0;
import io.reactivex.internal.operators.observable.w1;
import io.reactivex.internal.operators.observable.x;
import io.reactivex.internal.operators.observable.x0;
import io.reactivex.internal.operators.observable.x1;
import io.reactivex.internal.operators.observable.y;
import io.reactivex.internal.operators.observable.y0;
import io.reactivex.internal.operators.observable.y1;
import io.reactivex.internal.operators.observable.z0;
import io.reactivex.internal.operators.observable.z1;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.observers.TestObserver;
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
import ol.g;
import ol.h;
import ol.i;
import ol.j;
import ol.k;
import ol.l;
import ol.m;
import ol.n;
import ol.o;
import ol.r;
import org.xbill.DNS.TTL;

public abstract class z<T> implements e0<T> {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f90604a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                io.reactivex.BackpressureStrategy[] r0 = io.reactivex.BackpressureStrategy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f90604a = r0
                io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.DROP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f90604a     // Catch:{ NoSuchFieldError -> 0x001d }
                io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.LATEST     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f90604a     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.MISSING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f90604a     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.ERROR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.z.a.<clinit>():void");
        }
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> amb(Iterable<? extends e0<? extends T>> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.R(new ObservableAmb((e0<? extends T>[]) null, iterable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> ambArray(e0<? extends T>... e0VarArr) {
        io.reactivex.internal.functions.a.g(e0VarArr, "sources is null");
        int length = e0VarArr.length;
        return length == 0 ? empty() : length == 1 ? wrap(e0VarArr[0]) : io.reactivex.plugins.a.R(new ObservableAmb(e0VarArr, (Iterable) null));
    }

    public static int bufferSize() {
        return j.Y();
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> z<R> combineLatest(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, e0<? extends T6> e0Var6, e0<? extends T7> e0Var7, e0<? extends T8> e0Var8, e0<? extends T9> e0Var9, n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        io.reactivex.internal.functions.a.g(e0Var6, "source6 is null");
        io.reactivex.internal.functions.a.g(e0Var7, "source7 is null");
        io.reactivex.internal.functions.a.g(e0Var8, "source8 is null");
        io.reactivex.internal.functions.a.g(e0Var9, "source9 is null");
        return combineLatest(Functions.E(nVar), bufferSize(), (e0<? extends T>[]) new e0[]{e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6, e0Var7, e0Var8, e0Var9});
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> z<R> combineLatest(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, e0<? extends T6> e0Var6, e0<? extends T7> e0Var7, e0<? extends T8> e0Var8, m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        io.reactivex.internal.functions.a.g(e0Var6, "source6 is null");
        io.reactivex.internal.functions.a.g(e0Var7, "source7 is null");
        io.reactivex.internal.functions.a.g(e0Var8, "source8 is null");
        return combineLatest(Functions.D(mVar), bufferSize(), (e0<? extends T>[]) new e0[]{e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6, e0Var7, e0Var8});
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> z<R> combineLatest(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, e0<? extends T6> e0Var6, e0<? extends T7> e0Var7, l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        io.reactivex.internal.functions.a.g(e0Var6, "source6 is null");
        io.reactivex.internal.functions.a.g(e0Var7, "source7 is null");
        return combineLatest(Functions.C(lVar), bufferSize(), (e0<? extends T>[]) new e0[]{e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6, e0Var7});
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, R> z<R> combineLatest(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, e0<? extends T6> e0Var6, k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        io.reactivex.internal.functions.a.g(e0Var6, "source6 is null");
        return combineLatest(Functions.B(kVar), bufferSize(), (e0<? extends T>[]) new e0[]{e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6});
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, R> z<R> combineLatest(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        return combineLatest(Functions.A(jVar), bufferSize(), (e0<? extends T>[]) new e0[]{e0Var, e0Var2, e0Var3, e0Var4, e0Var5});
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, R> z<R> combineLatest(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        return combineLatest(Functions.z(iVar), bufferSize(), (e0<? extends T>[]) new e0[]{e0Var, e0Var2, e0Var3, e0Var4});
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, T3, R> z<R> combineLatest(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        return combineLatest(Functions.y(hVar), bufferSize(), (e0<? extends T>[]) new e0[]{e0Var, e0Var2, e0Var3});
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T1, T2, R> z<R> combineLatest(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        return combineLatest(Functions.x(cVar), bufferSize(), (e0<? extends T>[]) new e0[]{e0Var, e0Var2});
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatest(Iterable<? extends e0<? extends T>> iterable, o<? super Object[], ? extends R> oVar) {
        return combineLatest(iterable, oVar, bufferSize());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatest(Iterable<? extends e0<? extends T>> iterable, o<? super Object[], ? extends R> oVar, int i10) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        io.reactivex.internal.functions.a.g(oVar, "combiner is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableCombineLatest((e0<? extends T>[]) null, iterable, oVar, i10 << 1, false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatest(o<? super Object[], ? extends R> oVar, int i10, e0<? extends T>... e0VarArr) {
        return combineLatest(e0VarArr, oVar, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatest(e0<? extends T>[] e0VarArr, o<? super Object[], ? extends R> oVar) {
        return combineLatest(e0VarArr, oVar, bufferSize());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatest(e0<? extends T>[] e0VarArr, o<? super Object[], ? extends R> oVar, int i10) {
        io.reactivex.internal.functions.a.g(e0VarArr, "sources is null");
        if (e0VarArr.length == 0) {
            return empty();
        }
        io.reactivex.internal.functions.a.g(oVar, "combiner is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableCombineLatest(e0VarArr, (Iterable) null, oVar, i10 << 1, false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatestDelayError(Iterable<? extends e0<? extends T>> iterable, o<? super Object[], ? extends R> oVar) {
        return combineLatestDelayError(iterable, oVar, bufferSize());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatestDelayError(Iterable<? extends e0<? extends T>> iterable, o<? super Object[], ? extends R> oVar, int i10) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        io.reactivex.internal.functions.a.g(oVar, "combiner is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableCombineLatest((e0<? extends T>[]) null, iterable, oVar, i10 << 1, true));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatestDelayError(o<? super Object[], ? extends R> oVar, int i10, e0<? extends T>... e0VarArr) {
        return combineLatestDelayError(e0VarArr, oVar, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatestDelayError(e0<? extends T>[] e0VarArr, o<? super Object[], ? extends R> oVar) {
        return combineLatestDelayError(e0VarArr, oVar, bufferSize());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, R> z<R> combineLatestDelayError(e0<? extends T>[] e0VarArr, o<? super Object[], ? extends R> oVar, int i10) {
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        io.reactivex.internal.functions.a.g(oVar, "combiner is null");
        if (e0VarArr.length == 0) {
            return empty();
        }
        return io.reactivex.plugins.a.R(new ObservableCombineLatest(e0VarArr, (Iterable) null, oVar, i10 << 1, true));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concat(e0<? extends e0<? extends T>> e0Var) {
        return concat(e0Var, bufferSize());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> concat(e0<? extends e0<? extends T>> e0Var, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.R(new ObservableConcatMap(e0Var, Functions.k(), i10, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> concat(e0<? extends T> e0Var, e0<? extends T> e0Var2) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        return concatArray(e0Var, e0Var2);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> concat(e0<? extends T> e0Var, e0<? extends T> e0Var2, e0<? extends T> e0Var3) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        return concatArray(e0Var, e0Var2, e0Var3);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> concat(e0<? extends T> e0Var, e0<? extends T> e0Var2, e0<? extends T> e0Var3, e0<? extends T> e0Var4) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        return concatArray(e0Var, e0Var2, e0Var3, e0Var4);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> concat(Iterable<? extends e0<? extends T>> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.k(), bufferSize(), false);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatArray(e0<? extends T>... e0VarArr) {
        return e0VarArr.length == 0 ? empty() : e0VarArr.length == 1 ? wrap(e0VarArr[0]) : io.reactivex.plugins.a.R(new ObservableConcatMap(fromArray(e0VarArr), Functions.k(), bufferSize(), ErrorMode.BOUNDARY));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatArrayDelayError(e0<? extends T>... e0VarArr) {
        return e0VarArr.length == 0 ? empty() : e0VarArr.length == 1 ? wrap(e0VarArr[0]) : concatDelayError(fromArray(e0VarArr));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatArrayEager(int i10, int i11, e0<? extends T>... e0VarArr) {
        return fromArray(e0VarArr).concatMapEagerDelayError(Functions.k(), i10, i11, false);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatArrayEager(e0<? extends T>... e0VarArr) {
        return concatArrayEager(bufferSize(), bufferSize(), e0VarArr);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatArrayEagerDelayError(int i10, int i11, e0<? extends T>... e0VarArr) {
        return fromArray(e0VarArr).concatMapEagerDelayError(Functions.k(), i10, i11, true);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatArrayEagerDelayError(e0<? extends T>... e0VarArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), e0VarArr);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatDelayError(e0<? extends e0<? extends T>> e0Var) {
        return concatDelayError(e0Var, bufferSize(), true);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> concatDelayError(e0<? extends e0<? extends T>> e0Var, int i10, boolean z10) {
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch is null");
        return io.reactivex.plugins.a.R(new ObservableConcatMap(e0Var, Functions.k(), i10, z10 ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> concatDelayError(Iterable<? extends e0<? extends T>> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        return concatDelayError(fromIterable(iterable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatEager(e0<? extends e0<? extends T>> e0Var) {
        return concatEager(e0Var, bufferSize(), bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatEager(e0<? extends e0<? extends T>> e0Var, int i10, int i11) {
        return wrap(e0Var).concatMapEager(Functions.k(), i10, i11);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatEager(Iterable<? extends e0<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> concatEager(Iterable<? extends e0<? extends T>> iterable, int i10, int i11) {
        return fromIterable(iterable).concatMapEagerDelayError(Functions.k(), i10, i11, false);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> create(c0<T> c0Var) {
        io.reactivex.internal.functions.a.g(c0Var, "source is null");
        return io.reactivex.plugins.a.R(new ObservableCreate(c0Var));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> defer(Callable<? extends e0<? extends T>> callable) {
        io.reactivex.internal.functions.a.g(callable, "supplier is null");
        return io.reactivex.plugins.a.R(new s(callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    private z<T> doOnEach(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, ol.a aVar2) {
        io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        io.reactivex.internal.functions.a.g(gVar2, "onError is null");
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        io.reactivex.internal.functions.a.g(aVar2, "onAfterTerminate is null");
        return io.reactivex.plugins.a.R(new a0(this, gVar, gVar2, aVar, aVar2));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> empty() {
        return io.reactivex.plugins.a.R(f0.f89579a);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> error(Throwable th2) {
        io.reactivex.internal.functions.a.g(th2, "exception is null");
        return error((Callable<? extends Throwable>) Functions.m(th2));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> error(Callable<? extends Throwable> callable) {
        io.reactivex.internal.functions.a.g(callable, "errorSupplier is null");
        return io.reactivex.plugins.a.R(new g0(callable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> fromArray(T... tArr) {
        io.reactivex.internal.functions.a.g(tArr, "items is null");
        return tArr.length == 0 ? empty() : tArr.length == 1 ? just(tArr[0]) : io.reactivex.plugins.a.R(new j0(tArr));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> fromCallable(Callable<? extends T> callable) {
        io.reactivex.internal.functions.a.g(callable, "supplier is null");
        return io.reactivex.plugins.a.R(new k0(callable));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> fromFuture(Future<? extends T> future) {
        io.reactivex.internal.functions.a.g(future, "future is null");
        return io.reactivex.plugins.a.R(new l0(future, 0, (TimeUnit) null));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.a.g(future, "future is null");
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        return io.reactivex.plugins.a.R(new l0(future, j10, timeUnit));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public static <T> z<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return fromFuture(future, j10, timeUnit).subscribeOn(h0Var);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public static <T> z<T> fromFuture(Future<? extends T> future, h0 h0Var) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return fromFuture(future).subscribeOn(h0Var);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> fromIterable(Iterable<? extends T> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "source is null");
        return io.reactivex.plugins.a.R(new m0(iterable));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> fromPublisher(org.reactivestreams.o<? extends T> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "publisher is null");
        return io.reactivex.plugins.a.R(new n0(oVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, S> z<T> generate(Callable<S> callable, b<S, i<T>> bVar) {
        io.reactivex.internal.functions.a.g(bVar, "generator is null");
        return generate(callable, ObservableInternalHelper.l(bVar), Functions.h());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, S> z<T> generate(Callable<S> callable, b<S, i<T>> bVar, g<? super S> gVar) {
        io.reactivex.internal.functions.a.g(bVar, "generator is null");
        return generate(callable, ObservableInternalHelper.l(bVar), gVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, S> z<T> generate(Callable<S> callable, c<S, i<T>, S> cVar) {
        return generate(callable, cVar, Functions.h());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T, S> z<T> generate(Callable<S> callable, c<S, i<T>, S> cVar, g<? super S> gVar) {
        io.reactivex.internal.functions.a.g(callable, "initialState is null");
        io.reactivex.internal.functions.a.g(cVar, "generator is null");
        io.reactivex.internal.functions.a.g(gVar, "disposeState is null");
        return io.reactivex.plugins.a.R(new p0(callable, cVar, gVar));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> generate(g<i<T>> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "generator is null");
        return generate(Functions.u(), ObservableInternalHelper.m(gVar), Functions.h());
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public static z<Long> interval(long j10, long j11, TimeUnit timeUnit) {
        return interval(j10, j11, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public static z<Long> interval(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableInterval(Math.max(0, j10), Math.max(0, j11), timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public static z<Long> interval(long j10, TimeUnit timeUnit) {
        return interval(j10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public static z<Long> interval(long j10, TimeUnit timeUnit, h0 h0Var) {
        return interval(j10, j10, timeUnit, h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public static z<Long> intervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit) {
        return intervalRange(j10, j11, j12, j13, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("custom")
    public static z<Long> intervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit, h0 h0Var) {
        long j14 = j11;
        long j15 = j12;
        TimeUnit timeUnit2 = timeUnit;
        h0 h0Var2 = h0Var;
        int i10 = (j14 > 0 ? 1 : (j14 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j14);
        } else if (i10 == 0) {
            return empty().delay(j15, timeUnit2, h0Var2);
        } else {
            long j16 = j10 + (j14 - 1);
            if (j10 <= 0 || j16 >= 0) {
                io.reactivex.internal.functions.a.g(timeUnit2, "unit is null");
                io.reactivex.internal.functions.a.g(h0Var2, "scheduler is null");
                return io.reactivex.plugins.a.R(new ObservableIntervalRange(j10, j16, Math.max(0, j15), Math.max(0, j13), timeUnit, h0Var));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10) {
        io.reactivex.internal.functions.a.g(t10, "item is null");
        return io.reactivex.plugins.a.R(new t0(t10));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        return fromArray(t10, t11);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11, T t12) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        io.reactivex.internal.functions.a.g(t12, "item3 is null");
        return fromArray(t10, t11, t12);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11, T t12, T t13) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        io.reactivex.internal.functions.a.g(t12, "item3 is null");
        io.reactivex.internal.functions.a.g(t13, "item4 is null");
        return fromArray(t10, t11, t12, t13);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11, T t12, T t13, T t14) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        io.reactivex.internal.functions.a.g(t12, "item3 is null");
        io.reactivex.internal.functions.a.g(t13, "item4 is null");
        io.reactivex.internal.functions.a.g(t14, "item5 is null");
        return fromArray(t10, t11, t12, t13, t14);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11, T t12, T t13, T t14, T t15) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        io.reactivex.internal.functions.a.g(t12, "item3 is null");
        io.reactivex.internal.functions.a.g(t13, "item4 is null");
        io.reactivex.internal.functions.a.g(t14, "item5 is null");
        io.reactivex.internal.functions.a.g(t15, "item6 is null");
        return fromArray(t10, t11, t12, t13, t14, t15);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        io.reactivex.internal.functions.a.g(t12, "item3 is null");
        io.reactivex.internal.functions.a.g(t13, "item4 is null");
        io.reactivex.internal.functions.a.g(t14, "item5 is null");
        io.reactivex.internal.functions.a.g(t15, "item6 is null");
        io.reactivex.internal.functions.a.g(t16, "item7 is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        io.reactivex.internal.functions.a.g(t12, "item3 is null");
        io.reactivex.internal.functions.a.g(t13, "item4 is null");
        io.reactivex.internal.functions.a.g(t14, "item5 is null");
        io.reactivex.internal.functions.a.g(t15, "item6 is null");
        io.reactivex.internal.functions.a.g(t16, "item7 is null");
        io.reactivex.internal.functions.a.g(t17, "item8 is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        io.reactivex.internal.functions.a.g(t12, "item3 is null");
        io.reactivex.internal.functions.a.g(t13, "item4 is null");
        io.reactivex.internal.functions.a.g(t14, "item5 is null");
        io.reactivex.internal.functions.a.g(t15, "item6 is null");
        io.reactivex.internal.functions.a.g(t16, "item7 is null");
        io.reactivex.internal.functions.a.g(t17, "item8 is null");
        io.reactivex.internal.functions.a.g(t18, "item9 is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17, t18);
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public static <T> z<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18, T t19) {
        io.reactivex.internal.functions.a.g(t10, "item1 is null");
        io.reactivex.internal.functions.a.g(t11, "item2 is null");
        io.reactivex.internal.functions.a.g(t12, "item3 is null");
        io.reactivex.internal.functions.a.g(t13, "item4 is null");
        io.reactivex.internal.functions.a.g(t14, "item5 is null");
        io.reactivex.internal.functions.a.g(t15, "item6 is null");
        io.reactivex.internal.functions.a.g(t16, "item7 is null");
        io.reactivex.internal.functions.a.g(t17, "item8 is null");
        io.reactivex.internal.functions.a.g(t18, "item9 is null");
        io.reactivex.internal.functions.a.g(t19, "item10 is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17, t18, t19);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> merge(e0<? extends e0<? extends T>> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        return io.reactivex.plugins.a.R(new ObservableFlatMap(e0Var, Functions.k(), false, Integer.MAX_VALUE, bufferSize()));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> merge(e0<? extends e0<? extends T>> e0Var, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.R(new ObservableFlatMap(e0Var, Functions.k(), false, i10, bufferSize()));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> merge(e0<? extends T> e0Var, e0<? extends T> e0Var2) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        return fromArray(e0Var, e0Var2).flatMap(Functions.k(), false, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> merge(e0<? extends T> e0Var, e0<? extends T> e0Var2, e0<? extends T> e0Var3) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        return fromArray(e0Var, e0Var2, e0Var3).flatMap(Functions.k(), false, 3);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> merge(e0<? extends T> e0Var, e0<? extends T> e0Var2, e0<? extends T> e0Var3, e0<? extends T> e0Var4) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        return fromArray(e0Var, e0Var2, e0Var3, e0Var4).flatMap(Functions.k(), false, 4);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> merge(Iterable<? extends e0<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.k());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> merge(Iterable<? extends e0<? extends T>> iterable, int i10) {
        return fromIterable(iterable).flatMap(Functions.k(), i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> merge(Iterable<? extends e0<? extends T>> iterable, int i10, int i11) {
        return fromIterable(iterable).flatMap(Functions.k(), false, i10, i11);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeArray(int i10, int i11, e0<? extends T>... e0VarArr) {
        return fromArray(e0VarArr).flatMap(Functions.k(), false, i10, i11);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeArray(e0<? extends T>... e0VarArr) {
        return fromArray(e0VarArr).flatMap(Functions.k(), e0VarArr.length);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeArrayDelayError(int i10, int i11, e0<? extends T>... e0VarArr) {
        return fromArray(e0VarArr).flatMap(Functions.k(), true, i10, i11);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeArrayDelayError(e0<? extends T>... e0VarArr) {
        return fromArray(e0VarArr).flatMap(Functions.k(), true, e0VarArr.length);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeDelayError(e0<? extends e0<? extends T>> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        return io.reactivex.plugins.a.R(new ObservableFlatMap(e0Var, Functions.k(), true, Integer.MAX_VALUE, bufferSize()));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeDelayError(e0<? extends e0<? extends T>> e0Var, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.R(new ObservableFlatMap(e0Var, Functions.k(), true, i10, bufferSize()));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeDelayError(e0<? extends T> e0Var, e0<? extends T> e0Var2) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        return fromArray(e0Var, e0Var2).flatMap(Functions.k(), true, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeDelayError(e0<? extends T> e0Var, e0<? extends T> e0Var2, e0<? extends T> e0Var3) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        return fromArray(e0Var, e0Var2, e0Var3).flatMap(Functions.k(), true, 3);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeDelayError(e0<? extends T> e0Var, e0<? extends T> e0Var2, e0<? extends T> e0Var3, e0<? extends T> e0Var4) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        return fromArray(e0Var, e0Var2, e0Var3, e0Var4).flatMap(Functions.k(), true, 4);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeDelayError(Iterable<? extends e0<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.k(), true);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeDelayError(Iterable<? extends e0<? extends T>> iterable, int i10) {
        return fromIterable(iterable).flatMap(Functions.k(), true, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> mergeDelayError(Iterable<? extends e0<? extends T>> iterable, int i10, int i11) {
        return fromIterable(iterable).flatMap(Functions.k(), true, i10, i11);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> never() {
        return io.reactivex.plugins.a.R(a1.f89501a);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static z<Integer> range(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i11);
        } else if (i11 == 0) {
            return empty();
        } else {
            if (i11 == 1) {
                return just(Integer.valueOf(i10));
            }
            if (((long) i10) + ((long) (i11 - 1)) <= TTL.MAX_VALUE) {
                return io.reactivex.plugins.a.R(new ObservableRange(i10, i11));
            }
            throw new IllegalArgumentException("Integer overflow");
        }
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static z<Long> rangeLong(long j10, long j11) {
        int i10 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j11);
        } else if (i10 == 0) {
            return empty();
        } else {
            if (j11 == 1) {
                return just(Long.valueOf(j10));
            }
            long j12 = (j11 - 1) + j10;
            if (j10 <= 0 || j12 >= 0) {
                return io.reactivex.plugins.a.R(new ObservableRangeLong(j10, j11));
            }
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<Boolean> sequenceEqual(e0<? extends T> e0Var, e0<? extends T> e0Var2) {
        return sequenceEqual(e0Var, e0Var2, io.reactivex.internal.functions.a.d(), bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<Boolean> sequenceEqual(e0<? extends T> e0Var, e0<? extends T> e0Var2, int i10) {
        return sequenceEqual(e0Var, e0Var2, io.reactivex.internal.functions.a.d(), i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<Boolean> sequenceEqual(e0<? extends T> e0Var, e0<? extends T> e0Var2, d<? super T, ? super T> dVar) {
        return sequenceEqual(e0Var, e0Var2, dVar, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> i0<Boolean> sequenceEqual(e0<? extends T> e0Var, e0<? extends T> e0Var2, d<? super T, ? super T> dVar, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(dVar, "isEqual is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.S(new ObservableSequenceEqualSingle(e0Var, e0Var2, dVar, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> switchOnNext(e0<? extends e0<? extends T>> e0Var) {
        return switchOnNext(e0Var, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> switchOnNext(e0<? extends e0<? extends T>> e0Var, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableSwitchMap(e0Var, Functions.k(), i10, false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> switchOnNextDelayError(e0<? extends e0<? extends T>> e0Var) {
        return switchOnNextDelayError(e0Var, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> switchOnNextDelayError(e0<? extends e0<? extends T>> e0Var, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.R(new ObservableSwitchMap(e0Var, Functions.k(), i10, true));
    }

    private z<T> timeout0(long j10, TimeUnit timeUnit, e0<? extends T> e0Var, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "timeUnit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableTimeoutTimed(this, j10, timeUnit, h0Var, e0Var));
    }

    private <U, V> z<T> timeout0(e0<U> e0Var, o<? super T, ? extends e0<V>> oVar, e0<? extends T> e0Var2) {
        io.reactivex.internal.functions.a.g(oVar, "itemTimeoutIndicator is null");
        return io.reactivex.plugins.a.R(new ObservableTimeout(this, e0Var, oVar, e0Var2));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public static z<Long> timer(long j10, TimeUnit timeUnit) {
        return timer(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public static z<Long> timer(long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableTimer(Math.max(j10, 0), timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> unsafeCreate(e0<T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "onSubscribe is null");
        if (!(e0Var instanceof z)) {
            return io.reactivex.plugins.a.R(new o0(e0Var));
        }
        throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, D> z<T> using(Callable<? extends D> callable, o<? super D, ? extends e0<? extends T>> oVar, g<? super D> gVar) {
        return using(callable, oVar, gVar, true);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, D> z<T> using(Callable<? extends D> callable, o<? super D, ? extends e0<? extends T>> oVar, g<? super D> gVar, boolean z10) {
        io.reactivex.internal.functions.a.g(callable, "resourceSupplier is null");
        io.reactivex.internal.functions.a.g(oVar, "sourceSupplier is null");
        io.reactivex.internal.functions.a.g(gVar, "disposer is null");
        return io.reactivex.plugins.a.R(new ObservableUsing(callable, oVar, gVar, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T> z<T> wrap(e0<T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "source is null");
        return e0Var instanceof z ? io.reactivex.plugins.a.R((z) e0Var) : io.reactivex.plugins.a.R(new o0(e0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, e0<? extends T6> e0Var6, e0<? extends T7> e0Var7, e0<? extends T8> e0Var8, e0<? extends T9> e0Var9, n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        io.reactivex.internal.functions.a.g(e0Var6, "source6 is null");
        io.reactivex.internal.functions.a.g(e0Var7, "source7 is null");
        io.reactivex.internal.functions.a.g(e0Var8, "source8 is null");
        io.reactivex.internal.functions.a.g(e0Var9, "source9 is null");
        return zipArray(Functions.E(nVar), false, bufferSize(), e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6, e0Var7, e0Var8, e0Var9);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, e0<? extends T6> e0Var6, e0<? extends T7> e0Var7, e0<? extends T8> e0Var8, m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        io.reactivex.internal.functions.a.g(e0Var6, "source6 is null");
        io.reactivex.internal.functions.a.g(e0Var7, "source7 is null");
        io.reactivex.internal.functions.a.g(e0Var8, "source8 is null");
        return zipArray(Functions.D(mVar), false, bufferSize(), e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6, e0Var7, e0Var8);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, e0<? extends T6> e0Var6, e0<? extends T7> e0Var7, l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        io.reactivex.internal.functions.a.g(e0Var6, "source6 is null");
        io.reactivex.internal.functions.a.g(e0Var7, "source7 is null");
        return zipArray(Functions.C(lVar), false, bufferSize(), e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6, e0Var7);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, T6, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, e0<? extends T6> e0Var6, k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        io.reactivex.internal.functions.a.g(e0Var6, "source6 is null");
        return zipArray(Functions.B(kVar), false, bufferSize(), e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, T5, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, e0<? extends T5> e0Var5, j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        io.reactivex.internal.functions.a.g(e0Var5, "source5 is null");
        return zipArray(Functions.A(jVar), false, bufferSize(), e0Var, e0Var2, e0Var3, e0Var4, e0Var5);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, T3, T4, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, e0<? extends T4> e0Var4, i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "source4 is null");
        return zipArray(Functions.z(iVar), false, bufferSize(), e0Var, e0Var2, e0Var3, e0Var4);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, T3, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, e0<? extends T3> e0Var3, h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "source3 is null");
        return zipArray(Functions.y(hVar), false, bufferSize(), e0Var, e0Var2, e0Var3);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        return zipArray(Functions.x(cVar), false, bufferSize(), e0Var, e0Var2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, c<? super T1, ? super T2, ? extends R> cVar, boolean z10) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        return zipArray(Functions.x(cVar), z10, bufferSize(), e0Var, e0Var2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T1, T2, R> z<R> zip(e0<? extends T1> e0Var, e0<? extends T2> e0Var2, c<? super T1, ? super T2, ? extends R> cVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "source1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "source2 is null");
        return zipArray(Functions.x(cVar), z10, i10, e0Var, e0Var2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> zip(e0<? extends e0<? extends T>> e0Var, o<? super Object[], ? extends R> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "zipper is null");
        io.reactivex.internal.functions.a.g(e0Var, "sources is null");
        return io.reactivex.plugins.a.R(new v1(e0Var, 16).flatMap(ObservableInternalHelper.n(oVar)));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> zip(Iterable<? extends e0<? extends T>> iterable, o<? super Object[], ? extends R> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "zipper is null");
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        return io.reactivex.plugins.a.R(new ObservableZip((e0<? extends T>[]) null, iterable, oVar, bufferSize(), false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> zipArray(o<? super Object[], ? extends R> oVar, boolean z10, int i10, e0<? extends T>... e0VarArr) {
        if (e0VarArr.length == 0) {
            return empty();
        }
        io.reactivex.internal.functions.a.g(oVar, "zipper is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableZip(e0VarArr, (Iterable) null, oVar, i10, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static <T, R> z<R> zipIterable(Iterable<? extends e0<? extends T>> iterable, o<? super Object[], ? extends R> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "zipper is null");
        io.reactivex.internal.functions.a.g(iterable, "sources is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableZip((e0<? extends T>[]) null, iterable, oVar, i10, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<Boolean> all(r<? super T> rVar) {
        io.reactivex.internal.functions.a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.S(new f(this, rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> ambWith(e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return ambArray(this, e0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<Boolean> any(r<? super T> rVar) {
        io.reactivex.internal.functions.a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.observable.h(this, rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R as(@NonNull a0<T, ? extends R> a0Var) {
        return ((a0) io.reactivex.internal.functions.a.g(a0Var, "converter is null")).a(this);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T blockingFirst() {
        io.reactivex.internal.observers.d dVar = new io.reactivex.internal.observers.d();
        subscribe(dVar);
        T a10 = dVar.a();
        if (a10 != null) {
            return a10;
        }
        throw new NoSuchElementException();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T blockingFirst(T t10) {
        io.reactivex.internal.observers.d dVar = new io.reactivex.internal.observers.d();
        subscribe(dVar);
        T a10 = dVar.a();
        return a10 != null ? a10 : t10;
    }

    @SchedulerSupport("none")
    public final void blockingForEach(g<? super T> gVar) {
        Iterator it2 = blockingIterable().iterator();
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
    @SchedulerSupport("none")
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Iterable<T> blockingIterable(int i10) {
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return new BlockingObservableIterable(this, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T blockingLast() {
        e eVar = new e();
        subscribe(eVar);
        T a10 = eVar.a();
        if (a10 != null) {
            return a10;
        }
        throw new NoSuchElementException();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T blockingLast(T t10) {
        e eVar = new e();
        subscribe(eVar);
        T a10 = eVar.a();
        return a10 != null ? a10 : t10;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Iterable<T> blockingLatest() {
        return new io.reactivex.internal.operators.observable.b(this);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Iterable<T> blockingMostRecent(T t10) {
        return new io.reactivex.internal.operators.observable.c(this, t10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Iterable<T> blockingNext() {
        return new io.reactivex.internal.operators.observable.d(this);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T blockingSingle() {
        T i10 = singleElement().i();
        if (i10 != null) {
            return i10;
        }
        throw new NoSuchElementException();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final T blockingSingle(T t10) {
        return single(t10).i();
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe() {
        io.reactivex.internal.operators.observable.j.a(this);
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(g0<? super T> g0Var) {
        io.reactivex.internal.operators.observable.j.b(this, g0Var);
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(g<? super T> gVar) {
        io.reactivex.internal.operators.observable.j.c(this, gVar, Functions.f87964f, Functions.f87961c);
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(g<? super T> gVar, g<? super Throwable> gVar2) {
        io.reactivex.internal.operators.observable.j.c(this, gVar, gVar2, Functions.f87961c);
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar) {
        io.reactivex.internal.operators.observable.j.c(this, gVar, gVar2, aVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<List<T>> buffer(int i10) {
        return buffer(i10, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<List<T>> buffer(int i10, int i11) {
        return buffer(i10, i11, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U extends Collection<? super T>> z<U> buffer(int i10, int i11, Callable<U> callable) {
        io.reactivex.internal.functions.a.h(i10, "count");
        io.reactivex.internal.functions.a.h(i11, ParentalControlsAnalysis.LABEL_SKIP);
        io.reactivex.internal.functions.a.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.R(new ObservableBuffer(this, i10, i11, callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U extends Collection<? super T>> z<U> buffer(int i10, Callable<U> callable) {
        return buffer(i10, i10, callable);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<List<T>> buffer(long j10, long j11, TimeUnit timeUnit) {
        return buffer(j10, j11, timeUnit, io.reactivex.schedulers.b.a(), ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<List<T>> buffer(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        return buffer(j10, j11, timeUnit, h0Var, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final <U extends Collection<? super T>> z<U> buffer(long j10, long j11, TimeUnit timeUnit, h0 h0Var, Callable<U> callable) {
        TimeUnit timeUnit2 = timeUnit;
        io.reactivex.internal.functions.a.g(timeUnit2, "unit is null");
        h0 h0Var2 = h0Var;
        io.reactivex.internal.functions.a.g(h0Var2, "scheduler is null");
        Callable<U> callable2 = callable;
        io.reactivex.internal.functions.a.g(callable2, "bufferSupplier is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.observable.m(this, j10, j11, timeUnit2, h0Var2, callable2, Integer.MAX_VALUE, false));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<List<T>> buffer(long j10, TimeUnit timeUnit) {
        return buffer(j10, timeUnit, io.reactivex.schedulers.b.a(), Integer.MAX_VALUE);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<List<T>> buffer(long j10, TimeUnit timeUnit, int i10) {
        return buffer(j10, timeUnit, io.reactivex.schedulers.b.a(), i10);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<List<T>> buffer(long j10, TimeUnit timeUnit, h0 h0Var) {
        return buffer(j10, timeUnit, h0Var, Integer.MAX_VALUE, ArrayListSupplier.asCallable(), false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<List<T>> buffer(long j10, TimeUnit timeUnit, h0 h0Var, int i10) {
        return buffer(j10, timeUnit, h0Var, i10, ArrayListSupplier.asCallable(), false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final <U extends Collection<? super T>> z<U> buffer(long j10, TimeUnit timeUnit, h0 h0Var, int i10, Callable<U> callable, boolean z10) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        h0 h0Var2 = h0Var;
        io.reactivex.internal.functions.a.g(h0Var2, "scheduler is null");
        Callable<U> callable2 = callable;
        io.reactivex.internal.functions.a.g(callable2, "bufferSupplier is null");
        int i11 = i10;
        io.reactivex.internal.functions.a.h(i11, "count");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.observable.m(this, j10, j10, timeUnit, h0Var2, callable2, i11, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B> z<List<T>> buffer(e0<B> e0Var) {
        return buffer(e0Var, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B> z<List<T>> buffer(e0<B> e0Var, int i10) {
        io.reactivex.internal.functions.a.h(i10, "initialCapacity");
        return buffer(e0Var, Functions.f(i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B, U extends Collection<? super T>> z<U> buffer(e0<B> e0Var, Callable<U> callable) {
        io.reactivex.internal.functions.a.g(e0Var, "boundary is null");
        io.reactivex.internal.functions.a.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.observable.l(this, e0Var, callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <TOpening, TClosing> z<List<T>> buffer(e0<? extends TOpening> e0Var, o<? super TOpening, ? extends e0<? extends TClosing>> oVar) {
        return buffer(e0Var, oVar, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <TOpening, TClosing, U extends Collection<? super T>> z<U> buffer(e0<? extends TOpening> e0Var, o<? super TOpening, ? extends e0<? extends TClosing>> oVar, Callable<U> callable) {
        io.reactivex.internal.functions.a.g(e0Var, "openingIndicator is null");
        io.reactivex.internal.functions.a.g(oVar, "closingIndicator is null");
        io.reactivex.internal.functions.a.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.R(new ObservableBufferBoundary(this, e0Var, oVar, callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B> z<List<T>> buffer(Callable<? extends e0<B>> callable) {
        return buffer(callable, ArrayListSupplier.asCallable());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B, U extends Collection<? super T>> z<U> buffer(Callable<? extends e0<B>> callable, Callable<U> callable2) {
        io.reactivex.internal.functions.a.g(callable, "boundarySupplier is null");
        io.reactivex.internal.functions.a.g(callable2, "bufferSupplier is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.observable.k(this, callable, callable2));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> cacheWithInitialCapacity(int i10) {
        io.reactivex.internal.functions.a.h(i10, "initialCapacity");
        return io.reactivex.plugins.a.R(new ObservableCache(this, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<U> cast(Class<U> cls) {
        io.reactivex.internal.functions.a.g(cls, "clazz is null");
        return map(Functions.e(cls));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> i0<U> collect(Callable<? extends U> callable, b<? super U, ? super T> bVar) {
        io.reactivex.internal.functions.a.g(callable, "initialValueSupplier is null");
        io.reactivex.internal.functions.a.g(bVar, "collector is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.observable.o(this, callable, bVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> i0<U> collectInto(U u10, b<? super U, ? super T> bVar) {
        io.reactivex.internal.functions.a.g(u10, "initialValue is null");
        return collect(Functions.m(u10), bVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> compose(f0<? super T, ? extends R> f0Var) {
        return wrap(((f0) io.reactivex.internal.functions.a.g(f0Var, "composer is null")).a(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMap(o<? super T, ? extends e0<? extends R>> oVar) {
        return concatMap(oVar, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMap(o<? super T, ? extends e0<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        if (!(this instanceof pl.m)) {
            return io.reactivex.plugins.a.R(new ObservableConcatMap(this, oVar, i10, ErrorMode.IMMEDIATE));
        }
        Object call = ((pl.m) this).call();
        return call == null ? empty() : ObservableScalarXMap.a(call, oVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a concatMapCompletable(o<? super T, ? extends g> oVar) {
        return concatMapCompletable(oVar, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a concatMapCompletable(o<? super T, ? extends g> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "capacityHint");
        return io.reactivex.plugins.a.O(new ObservableConcatMapCompletable(this, oVar, ErrorMode.IMMEDIATE, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a concatMapCompletableDelayError(o<? super T, ? extends g> oVar) {
        return concatMapCompletableDelayError(oVar, true, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a concatMapCompletableDelayError(o<? super T, ? extends g> oVar, boolean z10) {
        return concatMapCompletableDelayError(oVar, z10, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a concatMapCompletableDelayError(o<? super T, ? extends g> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.O(new ObservableConcatMapCompletable(this, oVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapDelayError(o<? super T, ? extends e0<? extends R>> oVar) {
        return concatMapDelayError(oVar, bufferSize(), true);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapDelayError(o<? super T, ? extends e0<? extends R>> oVar, int i10, boolean z10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        if (this instanceof pl.m) {
            Object call = ((pl.m) this).call();
            return call == null ? empty() : ObservableScalarXMap.a(call, oVar);
        }
        return io.reactivex.plugins.a.R(new ObservableConcatMap(this, oVar, i10, z10 ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapEager(o<? super T, ? extends e0<? extends R>> oVar) {
        return concatMapEager(oVar, Integer.MAX_VALUE, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapEager(o<? super T, ? extends e0<? extends R>> oVar, int i10, int i11) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.a.h(i11, "prefetch");
        return io.reactivex.plugins.a.R(new ObservableConcatMapEager(this, oVar, ErrorMode.IMMEDIATE, i10, i11));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapEagerDelayError(o<? super T, ? extends e0<? extends R>> oVar, int i10, int i11, boolean z10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.a.h(i11, "prefetch");
        return io.reactivex.plugins.a.R(new ObservableConcatMapEager(this, oVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10, i11));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapEagerDelayError(o<? super T, ? extends e0<? extends R>> oVar, boolean z10) {
        return concatMapEagerDelayError(oVar, Integer.MAX_VALUE, bufferSize(), z10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<U> concatMapIterable(o<? super T, ? extends Iterable<? extends U>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new i0(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<U> concatMapIterable(o<? super T, ? extends Iterable<? extends U>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return concatMap(ObservableInternalHelper.a(oVar), i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapMaybe(o<? super T, ? extends w<? extends R>> oVar) {
        return concatMapMaybe(oVar, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapMaybe(o<? super T, ? extends w<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.R(new ObservableConcatMapMaybe(this, oVar, ErrorMode.IMMEDIATE, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapMaybeDelayError(o<? super T, ? extends w<? extends R>> oVar) {
        return concatMapMaybeDelayError(oVar, true, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapMaybeDelayError(o<? super T, ? extends w<? extends R>> oVar, boolean z10) {
        return concatMapMaybeDelayError(oVar, z10, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapMaybeDelayError(o<? super T, ? extends w<? extends R>> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.R(new ObservableConcatMapMaybe(this, oVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapSingle(o<? super T, ? extends o0<? extends R>> oVar) {
        return concatMapSingle(oVar, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapSingle(o<? super T, ? extends o0<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.R(new ObservableConcatMapSingle(this, oVar, ErrorMode.IMMEDIATE, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapSingleDelayError(o<? super T, ? extends o0<? extends R>> oVar) {
        return concatMapSingleDelayError(oVar, true, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapSingleDelayError(o<? super T, ? extends o0<? extends R>> oVar, boolean z10) {
        return concatMapSingleDelayError(oVar, z10, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> concatMapSingleDelayError(o<? super T, ? extends o0<? extends R>> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.R(new ObservableConcatMapSingle(this, oVar, z10 ? ErrorMode.END : ErrorMode.BOUNDARY, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> concatWith(e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return concat(this, (z) e0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> concatWith(@NonNull g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return io.reactivex.plugins.a.R(new ObservableConcatWithCompletable(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> concatWith(@NonNull o0<? extends T> o0Var) {
        io.reactivex.internal.functions.a.g(o0Var, "other is null");
        return io.reactivex.plugins.a.R(new ObservableConcatWithSingle(this, o0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> concatWith(@NonNull w<? extends T> wVar) {
        io.reactivex.internal.functions.a.g(wVar, "other is null");
        return io.reactivex.plugins.a.R(new ObservableConcatWithMaybe(this, wVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<Boolean> contains(Object obj) {
        io.reactivex.internal.functions.a.g(obj, "element is null");
        return any(Functions.i(obj));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<Long> count() {
        return io.reactivex.plugins.a.S(new q(this));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> debounce(long j10, TimeUnit timeUnit) {
        return debounce(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> debounce(long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableDebounceTimed(this, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<T> debounce(o<? super T, ? extends e0<U>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "debounceSelector is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.observable.r(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> defaultIfEmpty(T t10) {
        io.reactivex.internal.functions.a.g(t10, "defaultItem is null");
        return switchIfEmpty(just(t10));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> delay(long j10, TimeUnit timeUnit) {
        return delay(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> delay(long j10, TimeUnit timeUnit, h0 h0Var) {
        return delay(j10, timeUnit, h0Var, false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> delay(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new t(this, j10, timeUnit, h0Var, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> delay(long j10, TimeUnit timeUnit, boolean z10) {
        return delay(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [ol.o<? super T, ? extends io.reactivex.e0<V>>, ol.o] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @io.reactivex.annotations.CheckReturnValue
    @io.reactivex.annotations.SchedulerSupport("none")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <U, V> io.reactivex.z<T> delay(io.reactivex.e0<U> r1, ol.o<? super T, ? extends io.reactivex.e0<V>> r2) {
        /*
            r0 = this;
            io.reactivex.z r1 = r0.delaySubscription(r1)
            io.reactivex.z r1 = r1.delay(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.z.delay(io.reactivex.e0, ol.o):io.reactivex.z");
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<T> delay(o<? super T, ? extends e0<U>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "itemDelay is null");
        return flatMap(ObservableInternalHelper.c(oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> delaySubscription(long j10, TimeUnit timeUnit) {
        return delaySubscription(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> delaySubscription(long j10, TimeUnit timeUnit, h0 h0Var) {
        return delaySubscription(timer(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<T> delaySubscription(e0<U> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return io.reactivex.plugins.a.R(new u(this, e0Var));
    }

    @CheckReturnValue
    @Deprecated
    @SchedulerSupport("none")
    public final <T2> z<T2> dematerialize() {
        return io.reactivex.plugins.a.R(new v(this, Functions.k()));
    }

    @CheckReturnValue
    @Experimental
    @SchedulerSupport("none")
    public final <R> z<R> dematerialize(o<? super T, y<R>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "selector is null");
        return io.reactivex.plugins.a.R(new v(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> distinct() {
        return distinct(Functions.k(), Functions.g());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K> z<T> distinct(o<? super T, K> oVar) {
        return distinct(oVar, Functions.g());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K> z<T> distinct(o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        io.reactivex.internal.functions.a.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.a.g(callable, "collectionSupplier is null");
        return io.reactivex.plugins.a.R(new x(this, oVar, callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> distinctUntilChanged() {
        return distinctUntilChanged(Functions.k());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> distinctUntilChanged(d<? super T, ? super T> dVar) {
        io.reactivex.internal.functions.a.g(dVar, "comparer is null");
        return io.reactivex.plugins.a.R(new y(this, Functions.k(), dVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K> z<T> distinctUntilChanged(o<? super T, K> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "keySelector is null");
        return io.reactivex.plugins.a.R(new y(this, oVar, io.reactivex.internal.functions.a.d()));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doAfterNext(g<? super T> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "onAfterNext is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.observable.z(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doAfterTerminate(ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "onFinally is null");
        return doOnEach(Functions.h(), Functions.h(), Functions.f87961c, aVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doFinally(ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.R(new ObservableDoFinally(this, aVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnComplete(ol.a aVar) {
        return doOnEach(Functions.h(), Functions.h(), aVar, Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnDispose(ol.a aVar) {
        return doOnLifecycle(Functions.h(), aVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnEach(g0<? super T> g0Var) {
        io.reactivex.internal.functions.a.g(g0Var, "observer is null");
        return doOnEach(ObservableInternalHelper.f(g0Var), ObservableInternalHelper.e(g0Var), ObservableInternalHelper.d(g0Var), Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnEach(g<? super y<T>> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "onNotification is null");
        return doOnEach(Functions.t(gVar), Functions.s(gVar), Functions.r(gVar), Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnError(g<? super Throwable> gVar) {
        g h10 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return doOnEach(h10, gVar, aVar, aVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnLifecycle(g<? super io.reactivex.disposables.b> gVar, ol.a aVar) {
        io.reactivex.internal.functions.a.g(gVar, "onSubscribe is null");
        io.reactivex.internal.functions.a.g(aVar, "onDispose is null");
        return io.reactivex.plugins.a.R(new b0(this, gVar, aVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnNext(g<? super T> gVar) {
        g h10 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return doOnEach(gVar, h10, aVar, aVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnSubscribe(g<? super io.reactivex.disposables.b> gVar) {
        return doOnLifecycle(gVar, Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> doOnTerminate(ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "onTerminate is null");
        return doOnEach(Functions.h(), Functions.a(aVar), aVar, Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> elementAt(long j10, T t10) {
        if (j10 >= 0) {
            io.reactivex.internal.functions.a.g(t10, "defaultItem is null");
            return io.reactivex.plugins.a.S(new e0(this, j10, t10));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> elementAt(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.Q(new d0(this, j10));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> elementAtOrError(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.S(new e0(this, j10, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> filter(r<? super T> rVar) {
        io.reactivex.internal.functions.a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.R(new h0(this, rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> first(T t10) {
        return elementAt(0, t10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> firstElement() {
        return elementAt(0);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> firstOrError() {
        return elementAtOrError(0);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMap(o<? super T, ? extends e0<? extends R>> oVar) {
        return flatMap(oVar, false);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMap(o<? super T, ? extends e0<? extends R>> oVar, int i10) {
        return flatMap(oVar, false, i10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> flatMap(o<? super T, ? extends e0<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar) {
        return flatMap(oVar, cVar, false, bufferSize(), bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> flatMap(o<? super T, ? extends e0<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar, int i10) {
        return flatMap(oVar, cVar, false, i10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> flatMap(o<? super T, ? extends e0<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar, boolean z10) {
        return flatMap(oVar, cVar, z10, bufferSize(), bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> flatMap(o<? super T, ? extends e0<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10) {
        return flatMap(oVar, cVar, z10, i10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> flatMap(o<? super T, ? extends e0<? extends U>> oVar, c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10, int i11) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.g(cVar, "combiner is null");
        return flatMap(ObservableInternalHelper.b(oVar, cVar), z10, i10, i11);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMap(o<? super T, ? extends e0<? extends R>> oVar, o<? super Throwable, ? extends e0<? extends R>> oVar2, Callable<? extends e0<? extends R>> callable) {
        io.reactivex.internal.functions.a.g(oVar, "onNextMapper is null");
        io.reactivex.internal.functions.a.g(oVar2, "onErrorMapper is null");
        io.reactivex.internal.functions.a.g(callable, "onCompleteSupplier is null");
        return merge(new y0(this, oVar, oVar2, callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMap(o<? super T, ? extends e0<? extends R>> oVar, o<Throwable, ? extends e0<? extends R>> oVar2, Callable<? extends e0<? extends R>> callable, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "onNextMapper is null");
        io.reactivex.internal.functions.a.g(oVar2, "onErrorMapper is null");
        io.reactivex.internal.functions.a.g(callable, "onCompleteSupplier is null");
        return merge(new y0(this, oVar, oVar2, callable), i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMap(o<? super T, ? extends e0<? extends R>> oVar, boolean z10) {
        return flatMap(oVar, z10, Integer.MAX_VALUE);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMap(o<? super T, ? extends e0<? extends R>> oVar, boolean z10, int i10) {
        return flatMap(oVar, z10, i10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMap(o<? super T, ? extends e0<? extends R>> oVar, boolean z10, int i10, int i11) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.a.h(i11, "bufferSize");
        if (!(this instanceof pl.m)) {
            return io.reactivex.plugins.a.R(new ObservableFlatMap(this, oVar, z10, i10, i11));
        }
        Object call = ((pl.m) this).call();
        return call == null ? empty() : ObservableScalarXMap.a(call, oVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a flatMapCompletable(o<? super T, ? extends g> oVar) {
        return flatMapCompletable(oVar, false);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a flatMapCompletable(o<? super T, ? extends g> oVar, boolean z10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new ObservableFlatMapCompletableCompletable(this, oVar, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<U> flatMapIterable(o<? super T, ? extends Iterable<? extends U>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new i0(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, V> z<V> flatMapIterable(o<? super T, ? extends Iterable<? extends U>> oVar, c<? super T, ? super U, ? extends V> cVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.g(cVar, "resultSelector is null");
        return flatMap(ObservableInternalHelper.a(oVar), cVar, false, bufferSize(), bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMapMaybe(o<? super T, ? extends w<? extends R>> oVar) {
        return flatMapMaybe(oVar, false);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMapMaybe(o<? super T, ? extends w<? extends R>> oVar, boolean z10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new ObservableFlatMapMaybe(this, oVar, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMapSingle(o<? super T, ? extends o0<? extends R>> oVar) {
        return flatMapSingle(oVar, false);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> flatMapSingle(o<? super T, ? extends o0<? extends R>> oVar, boolean z10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new ObservableFlatMapSingle(this, oVar, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b forEach(g<? super T> gVar) {
        return subscribe(gVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b forEachWhile(r<? super T> rVar) {
        return forEachWhile(rVar, Functions.f87964f, Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b forEachWhile(r<? super T> rVar, g<? super Throwable> gVar) {
        return forEachWhile(rVar, gVar, Functions.f87961c);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b forEachWhile(r<? super T> rVar, g<? super Throwable> gVar, ol.a aVar) {
        io.reactivex.internal.functions.a.g(rVar, "onNext is null");
        io.reactivex.internal.functions.a.g(gVar, "onError is null");
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        ForEachWhileObserver forEachWhileObserver = new ForEachWhileObserver(rVar, gVar, aVar);
        subscribe(forEachWhileObserver);
        return forEachWhileObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K> z<io.reactivex.observables.b<K, T>> groupBy(o<? super T, ? extends K> oVar) {
        return groupBy(oVar, Functions.k(), false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K, V> z<io.reactivex.observables.b<K, V>> groupBy(o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2) {
        return groupBy(oVar, oVar2, false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K, V> z<io.reactivex.observables.b<K, V>> groupBy(o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, boolean z10) {
        return groupBy(oVar, oVar2, z10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K, V> z<io.reactivex.observables.b<K, V>> groupBy(o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.a.g(oVar2, "valueSelector is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableGroupBy(this, oVar, oVar2, i10, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K> z<io.reactivex.observables.b<K, T>> groupBy(o<? super T, ? extends K> oVar, boolean z10) {
        return groupBy(oVar, Functions.k(), z10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <TRight, TLeftEnd, TRightEnd, R> z<R> groupJoin(e0<? extends TRight> e0Var, o<? super T, ? extends e0<TLeftEnd>> oVar, o<? super TRight, ? extends e0<TRightEnd>> oVar2, c<? super T, ? super z<TRight>, ? extends R> cVar) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        io.reactivex.internal.functions.a.g(oVar, "leftEnd is null");
        io.reactivex.internal.functions.a.g(oVar2, "rightEnd is null");
        io.reactivex.internal.functions.a.g(cVar, "resultSelector is null");
        return io.reactivex.plugins.a.R(new ObservableGroupJoin(this, e0Var, oVar, oVar2, cVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> hide() {
        return io.reactivex.plugins.a.R(new q0(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a ignoreElements() {
        return io.reactivex.plugins.a.O(new s0(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<Boolean> isEmpty() {
        return all(Functions.b());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <TRight, TLeftEnd, TRightEnd, R> z<R> join(e0<? extends TRight> e0Var, o<? super T, ? extends e0<TLeftEnd>> oVar, o<? super TRight, ? extends e0<TRightEnd>> oVar2, c<? super T, ? super TRight, ? extends R> cVar) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        io.reactivex.internal.functions.a.g(oVar, "leftEnd is null");
        io.reactivex.internal.functions.a.g(oVar2, "rightEnd is null");
        io.reactivex.internal.functions.a.g(cVar, "resultSelector is null");
        return io.reactivex.plugins.a.R(new ObservableJoin(this, e0Var, oVar, oVar2, cVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> last(T t10) {
        io.reactivex.internal.functions.a.g(t10, "defaultItem is null");
        return io.reactivex.plugins.a.S(new v0(this, t10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> lastElement() {
        return io.reactivex.plugins.a.Q(new u0(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> lastOrError() {
        return io.reactivex.plugins.a.S(new v0(this, null));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> lift(d0<? extends R, ? super T> d0Var) {
        io.reactivex.internal.functions.a.g(d0Var, "lifter is null");
        return io.reactivex.plugins.a.R(new w0(this, d0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> map(o<? super T, ? extends R> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new x0(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<y<T>> materialize() {
        return io.reactivex.plugins.a.R(new z0(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> mergeWith(e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return merge(this, (z) e0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> mergeWith(@NonNull g gVar) {
        io.reactivex.internal.functions.a.g(gVar, "other is null");
        return io.reactivex.plugins.a.R(new ObservableMergeWithCompletable(this, gVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> mergeWith(@NonNull o0<? extends T> o0Var) {
        io.reactivex.internal.functions.a.g(o0Var, "other is null");
        return io.reactivex.plugins.a.R(new ObservableMergeWithSingle(this, o0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> mergeWith(@NonNull w<? extends T> wVar) {
        io.reactivex.internal.functions.a.g(wVar, "other is null");
        return io.reactivex.plugins.a.R(new ObservableMergeWithMaybe(this, wVar));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> observeOn(h0 h0Var) {
        return observeOn(h0Var, false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> observeOn(h0 h0Var, boolean z10) {
        return observeOn(h0Var, z10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> observeOn(h0 h0Var, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableObserveOn(this, h0Var, z10, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<U> ofType(Class<U> cls) {
        io.reactivex.internal.functions.a.g(cls, "clazz is null");
        return filter(Functions.l(cls)).cast(cls);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> onErrorResumeNext(e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "next is null");
        return onErrorResumeNext(Functions.n(e0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> onErrorResumeNext(o<? super Throwable, ? extends e0<? extends T>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "resumeFunction is null");
        return io.reactivex.plugins.a.R(new b1(this, oVar, false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> onErrorReturn(o<? super Throwable, ? extends T> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "valueSupplier is null");
        return io.reactivex.plugins.a.R(new c1(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> onErrorReturnItem(T t10) {
        io.reactivex.internal.functions.a.g(t10, "item is null");
        return onErrorReturn(Functions.n(t10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> onExceptionResumeNext(e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "next is null");
        return io.reactivex.plugins.a.R(new b1(this, Functions.n(e0Var), true));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> onTerminateDetach() {
        return io.reactivex.plugins.a.R(new w(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.observables.a<T> publish() {
        return ObservablePublish.r(this);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> publish(o<? super z<T>, ? extends e0<R>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "selector is null");
        return io.reactivex.plugins.a.R(new ObservablePublishSelector(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> i0<R> reduce(R r10, c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.g(r10, "seed is null");
        io.reactivex.internal.functions.a.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.S(new f1(this, r10, cVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> reduce(c<T, T, T> cVar) {
        io.reactivex.internal.functions.a.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.Q(new e1(this, cVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> i0<R> reduceWith(Callable<R> callable, c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.g(callable, "seedSupplier is null");
        io.reactivex.internal.functions.a.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.S(new g1(this, callable, cVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> repeat(long j10) {
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 >= 0) {
            return i10 == 0 ? empty() : io.reactivex.plugins.a.R(new ObservableRepeat(this, j10));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> repeatUntil(ol.e eVar) {
        io.reactivex.internal.functions.a.g(eVar, "stop is null");
        return io.reactivex.plugins.a.R(new ObservableRepeatUntil(this, eVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> repeatWhen(o<? super z<Object>, ? extends e0<?>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "handler is null");
        return io.reactivex.plugins.a.R(new ObservableRepeatWhen(this, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.observables.a<T> replay() {
        return ObservableReplay.v(this);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.observables.a<T> replay(int i10) {
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return ObservableReplay.r(this, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final io.reactivex.observables.a<T> replay(int i10, long j10, TimeUnit timeUnit) {
        return replay(i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final io.reactivex.observables.a<T> replay(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return ObservableReplay.t(this, j10, timeUnit, h0Var, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final io.reactivex.observables.a<T> replay(int i10, h0 h0Var) {
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return ObservableReplay.x(replay(i10), h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final io.reactivex.observables.a<T> replay(long j10, TimeUnit timeUnit) {
        return replay(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final io.reactivex.observables.a<T> replay(long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return ObservableReplay.s(this, j10, timeUnit, h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final io.reactivex.observables.a<T> replay(h0 h0Var) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return ObservableReplay.x(replay(), h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> replay(o<? super z<T>, ? extends e0<R>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "selector is null");
        return ObservableReplay.w(ObservableInternalHelper.g(this), oVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> replay(o<? super z<T>, ? extends e0<R>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "selector is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return ObservableReplay.w(ObservableInternalHelper.h(this, i10), oVar);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final <R> z<R> replay(o<? super z<T>, ? extends e0<R>> oVar, int i10, long j10, TimeUnit timeUnit) {
        return replay(oVar, i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final <R> z<R> replay(o<? super z<T>, ? extends e0<R>> oVar, int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(oVar, "selector is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return ObservableReplay.w(ObservableInternalHelper.i(this, i10, j10, timeUnit, h0Var), oVar);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final <R> z<R> replay(o<? super z<T>, ? extends e0<R>> oVar, int i10, h0 h0Var) {
        io.reactivex.internal.functions.a.g(oVar, "selector is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return ObservableReplay.w(ObservableInternalHelper.h(this, i10), ObservableInternalHelper.k(oVar, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final <R> z<R> replay(o<? super z<T>, ? extends e0<R>> oVar, long j10, TimeUnit timeUnit) {
        return replay(oVar, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final <R> z<R> replay(o<? super z<T>, ? extends e0<R>> oVar, long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(oVar, "selector is null");
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return ObservableReplay.w(ObservableInternalHelper.j(this, j10, timeUnit, h0Var), oVar);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final <R> z<R> replay(o<? super z<T>, ? extends e0<R>> oVar, h0 h0Var) {
        io.reactivex.internal.functions.a.g(oVar, "selector is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return ObservableReplay.w(ObservableInternalHelper.g(this), ObservableInternalHelper.k(oVar, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> retry() {
        return retry(Long.MAX_VALUE, Functions.c());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> retry(long j10) {
        return retry(j10, Functions.c());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> retry(long j10, r<? super Throwable> rVar) {
        if (j10 >= 0) {
            io.reactivex.internal.functions.a.g(rVar, "predicate is null");
            return io.reactivex.plugins.a.R(new ObservableRetryPredicate(this, j10, rVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> retry(d<? super Integer, ? super Throwable> dVar) {
        io.reactivex.internal.functions.a.g(dVar, "predicate is null");
        return io.reactivex.plugins.a.R(new ObservableRetryBiPredicate(this, dVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> retry(r<? super Throwable> rVar) {
        return retry(Long.MAX_VALUE, rVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> retryUntil(ol.e eVar) {
        io.reactivex.internal.functions.a.g(eVar, "stop is null");
        return retry(Long.MAX_VALUE, Functions.v(eVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> retryWhen(o<? super z<Throwable>, ? extends e0<?>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "handler is null");
        return io.reactivex.plugins.a.R(new ObservableRetryWhen(this, oVar));
    }

    @SchedulerSupport("none")
    public final void safeSubscribe(g0<? super T> g0Var) {
        io.reactivex.internal.functions.a.g(g0Var, "observer is null");
        if (g0Var instanceof io.reactivex.observers.k) {
            subscribe(g0Var);
        } else {
            subscribe(new io.reactivex.observers.k(g0Var));
        }
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> sample(long j10, TimeUnit timeUnit) {
        return sample(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> sample(long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableSampleTimed(this, j10, timeUnit, h0Var, false));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> sample(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableSampleTimed(this, j10, timeUnit, h0Var, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> sample(long j10, TimeUnit timeUnit, boolean z10) {
        return sample(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<T> sample(e0<U> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "sampler is null");
        return io.reactivex.plugins.a.R(new ObservableSampleWithObservable(this, e0Var, false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<T> sample(e0<U> e0Var, boolean z10) {
        io.reactivex.internal.functions.a.g(e0Var, "sampler is null");
        return io.reactivex.plugins.a.R(new ObservableSampleWithObservable(this, e0Var, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> scan(R r10, c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.g(r10, "initialValue is null");
        return scanWith(Functions.m(r10), cVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> scan(c<T, T, T> cVar) {
        io.reactivex.internal.functions.a.g(cVar, "accumulator is null");
        return io.reactivex.plugins.a.R(new h1(this, cVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> scanWith(Callable<R> callable, c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.g(callable, "seedSupplier is null");
        io.reactivex.internal.functions.a.g(cVar, "accumulator is null");
        return io.reactivex.plugins.a.R(new i1(this, callable, cVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> serialize() {
        return io.reactivex.plugins.a.R(new j1(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> share() {
        return publish().l();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> single(T t10) {
        io.reactivex.internal.functions.a.g(t10, "defaultItem is null");
        return io.reactivex.plugins.a.S(new l1(this, t10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final q<T> singleElement() {
        return io.reactivex.plugins.a.Q(new k1(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<T> singleOrError() {
        return io.reactivex.plugins.a.S(new l1(this, null));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> skip(long j10) {
        return j10 <= 0 ? io.reactivex.plugins.a.R(this) : io.reactivex.plugins.a.R(new m1(this, j10));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> skip(long j10, TimeUnit timeUnit) {
        return skipUntil(timer(j10, timeUnit));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> skip(long j10, TimeUnit timeUnit, h0 h0Var) {
        return skipUntil(timer(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> skipLast(int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? io.reactivex.plugins.a.R(this) : io.reactivex.plugins.a.R(new ObservableSkipLast(this, i10));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i10);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    public final z<T> skipLast(long j10, TimeUnit timeUnit) {
        return skipLast(j10, timeUnit, io.reactivex.schedulers.b.i(), false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> skipLast(long j10, TimeUnit timeUnit, h0 h0Var) {
        return skipLast(j10, timeUnit, h0Var, false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> skipLast(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        return skipLast(j10, timeUnit, h0Var, z10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> skipLast(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableSkipLastTimed(this, j10, timeUnit, h0Var, i10 << 1, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    public final z<T> skipLast(long j10, TimeUnit timeUnit, boolean z10) {
        return skipLast(j10, timeUnit, io.reactivex.schedulers.b.i(), z10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<T> skipUntil(e0<U> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return io.reactivex.plugins.a.R(new n1(this, e0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> skipWhile(r<? super T> rVar) {
        io.reactivex.internal.functions.a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.R(new o1(this, rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> sorted() {
        return toList().v1().map(Functions.o(Functions.p())).flatMapIterable(Functions.k());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> sorted(Comparator<? super T> comparator) {
        io.reactivex.internal.functions.a.g(comparator, "sortFunction is null");
        return toList().v1().map(Functions.o(comparator)).flatMapIterable(Functions.k());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> startWith(e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return concatArray(e0Var, this);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> startWith(T t10) {
        io.reactivex.internal.functions.a.g(t10, "item is null");
        return concatArray(just(t10), this);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> startWithArray(T... tArr) {
        z fromArray = fromArray(tArr);
        if (fromArray == empty()) {
            return io.reactivex.plugins.a.R(this);
        }
        return concatArray(fromArray, this);
    }

    @SchedulerSupport("none")
    public final io.reactivex.disposables.b subscribe() {
        return subscribe(Functions.h(), Functions.f87964f, Functions.f87961c, Functions.h());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b subscribe(g<? super T> gVar) {
        return subscribe(gVar, Functions.f87964f, Functions.f87961c, Functions.h());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b subscribe(g<? super T> gVar, g<? super Throwable> gVar2) {
        return subscribe(gVar, gVar2, Functions.f87961c, Functions.h());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b subscribe(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar) {
        return subscribe(gVar, gVar2, aVar, Functions.h());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final io.reactivex.disposables.b subscribe(g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, g<? super io.reactivex.disposables.b> gVar3) {
        io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        io.reactivex.internal.functions.a.g(gVar2, "onError is null");
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        io.reactivex.internal.functions.a.g(gVar3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(gVar, gVar2, aVar, gVar3);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    @SchedulerSupport("none")
    public final void subscribe(g0<? super T> g0Var) {
        io.reactivex.internal.functions.a.g(g0Var, "observer is null");
        try {
            g0<? super Object> f02 = io.reactivex.plugins.a.f0(this, g0Var);
            io.reactivex.internal.functions.a.g(f02, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(f02);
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

    /* access modifiers changed from: protected */
    public abstract void subscribeActual(g0<? super T> g0Var);

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> subscribeOn(h0 h0Var) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableSubscribeOn(this, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <E extends g0<? super T>> E subscribeWith(E e10) {
        subscribe(e10);
        return e10;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> switchIfEmpty(e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return io.reactivex.plugins.a.R(new p1(this, e0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> switchMap(o<? super T, ? extends e0<? extends R>> oVar) {
        return switchMap(oVar, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> switchMap(o<? super T, ? extends e0<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        if (!(this instanceof pl.m)) {
            return io.reactivex.plugins.a.R(new ObservableSwitchMap(this, oVar, i10, false));
        }
        Object call = ((pl.m) this).call();
        return call == null ? empty() : ObservableScalarXMap.a(call, oVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a switchMapCompletable(@NonNull o<? super T, ? extends g> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new ObservableSwitchMapCompletable(this, oVar, false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final a switchMapCompletableDelayError(@NonNull o<? super T, ? extends g> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new ObservableSwitchMapCompletable(this, oVar, true));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> switchMapDelayError(o<? super T, ? extends e0<? extends R>> oVar) {
        return switchMapDelayError(oVar, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> switchMapDelayError(o<? super T, ? extends e0<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        if (!(this instanceof pl.m)) {
            return io.reactivex.plugins.a.R(new ObservableSwitchMap(this, oVar, i10, true));
        }
        Object call = ((pl.m) this).call();
        return call == null ? empty() : ObservableScalarXMap.a(call, oVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> switchMapMaybe(@NonNull o<? super T, ? extends w<? extends R>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new ObservableSwitchMapMaybe(this, oVar, false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> switchMapMaybeDelayError(@NonNull o<? super T, ? extends w<? extends R>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new ObservableSwitchMapMaybe(this, oVar, true));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> z<R> switchMapSingle(@NonNull o<? super T, ? extends o0<? extends R>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new ObservableSwitchMapSingle(this, oVar, false));
    }

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public final <R> z<R> switchMapSingleDelayError(@NonNull o<? super T, ? extends o0<? extends R>> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new ObservableSwitchMapSingle(this, oVar, true));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> take(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.R(new q1(this, j10));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> take(long j10, TimeUnit timeUnit) {
        return takeUntil(timer(j10, timeUnit));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> take(long j10, TimeUnit timeUnit, h0 h0Var) {
        return takeUntil(timer(j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> takeLast(int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? io.reactivex.plugins.a.R(new r0(this)) : i10 == 1 ? io.reactivex.plugins.a.R(new r1(this)) : io.reactivex.plugins.a.R(new ObservableTakeLast(this, i10));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i10);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    public final z<T> takeLast(long j10, long j11, TimeUnit timeUnit) {
        return takeLast(j10, j11, timeUnit, io.reactivex.schedulers.b.i(), false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> takeLast(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        return takeLast(j10, j11, timeUnit, h0Var, false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> takeLast(long j10, long j11, TimeUnit timeUnit, h0 h0Var, boolean z10, int i10) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        if (j10 >= 0) {
            return io.reactivex.plugins.a.R(new ObservableTakeLastTimed(this, j10, j11, timeUnit, h0Var, i10, z10));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j10);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    public final z<T> takeLast(long j10, TimeUnit timeUnit) {
        return takeLast(j10, timeUnit, io.reactivex.schedulers.b.i(), false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> takeLast(long j10, TimeUnit timeUnit, h0 h0Var) {
        return takeLast(j10, timeUnit, h0Var, false, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> takeLast(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        return takeLast(j10, timeUnit, h0Var, z10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> takeLast(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10, int i10) {
        return takeLast(Long.MAX_VALUE, j10, timeUnit, h0Var, z10, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    public final z<T> takeLast(long j10, TimeUnit timeUnit, boolean z10) {
        return takeLast(j10, timeUnit, io.reactivex.schedulers.b.i(), z10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U> z<T> takeUntil(e0<U> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return io.reactivex.plugins.a.R(new ObservableTakeUntil(this, e0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> takeUntil(r<? super T> rVar) {
        io.reactivex.internal.functions.a.g(rVar, "stopPredicate is null");
        return io.reactivex.plugins.a.R(new s1(this, rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> takeWhile(r<? super T> rVar) {
        io.reactivex.internal.functions.a.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.R(new t1(this, rVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final TestObserver<T> test() {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final TestObserver<T> test(boolean z10) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z10) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> throttleFirst(long j10, TimeUnit timeUnit) {
        return throttleFirst(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> throttleFirst(long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableThrottleFirstTimed(this, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> throttleLast(long j10, TimeUnit timeUnit) {
        return sample(j10, timeUnit);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> throttleLast(long j10, TimeUnit timeUnit, h0 h0Var) {
        return sample(j10, timeUnit, h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> throttleLatest(long j10, TimeUnit timeUnit) {
        return throttleLatest(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> throttleLatest(long j10, TimeUnit timeUnit, h0 h0Var) {
        return throttleLatest(j10, timeUnit, h0Var, false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> throttleLatest(long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableThrottleLatest(this, j10, timeUnit, h0Var, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> throttleLatest(long j10, TimeUnit timeUnit, boolean z10) {
        return throttleLatest(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> throttleWithTimeout(long j10, TimeUnit timeUnit) {
        return debounce(j10, timeUnit);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> throttleWithTimeout(long j10, TimeUnit timeUnit, h0 h0Var) {
        return debounce(j10, timeUnit, h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<io.reactivex.schedulers.d<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<io.reactivex.schedulers.d<T>> timeInterval(h0 h0Var) {
        return timeInterval(TimeUnit.MILLISECONDS, h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<io.reactivex.schedulers.d<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<io.reactivex.schedulers.d<T>> timeInterval(TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new u1(this, timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> timeout(long j10, TimeUnit timeUnit) {
        return timeout0(j10, timeUnit, (e0) null, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> timeout(long j10, TimeUnit timeUnit, e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return timeout0(j10, timeUnit, e0Var, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> timeout(long j10, TimeUnit timeUnit, h0 h0Var) {
        return timeout0(j10, timeUnit, (e0) null, h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> timeout(long j10, TimeUnit timeUnit, h0 h0Var, e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return timeout0(j10, timeUnit, e0Var, h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, V> z<T> timeout(e0<U> e0Var, o<? super T, ? extends e0<V>> oVar) {
        io.reactivex.internal.functions.a.g(e0Var, "firstTimeoutIndicator is null");
        return timeout0(e0Var, oVar, (e0) null);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, V> z<T> timeout(e0<U> e0Var, o<? super T, ? extends e0<V>> oVar, e0<? extends T> e0Var2) {
        io.reactivex.internal.functions.a.g(e0Var, "firstTimeoutIndicator is null");
        io.reactivex.internal.functions.a.g(e0Var2, "other is null");
        return timeout0(e0Var, oVar, e0Var2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <V> z<T> timeout(o<? super T, ? extends e0<V>> oVar) {
        return timeout0((e0) null, oVar, (e0) null);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <V> z<T> timeout(o<? super T, ? extends e0<V>> oVar, e0<? extends T> e0Var) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return timeout0((e0) null, oVar, e0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<io.reactivex.schedulers.d<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<io.reactivex.schedulers.d<T>> timestamp(h0 h0Var) {
        return timestamp(TimeUnit.MILLISECONDS, h0Var);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<io.reactivex.schedulers.d<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<io.reactivex.schedulers.d<T>> timestamp(TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return map(Functions.w(timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R to(o<? super z<T>, R> oVar) {
        try {
            return ((o) io.reactivex.internal.functions.a.g(oVar, "converter is null")).apply(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            throw ExceptionHelper.f(th2);
        }
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final j<T> toFlowable(BackpressureStrategy backpressureStrategy) {
        io.reactivex.internal.operators.flowable.g0 g0Var = new io.reactivex.internal.operators.flowable.g0(this);
        int i10 = a.f90604a[backpressureStrategy.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? g0Var.q4() : io.reactivex.plugins.a.P(new FlowableOnBackpressureError(g0Var)) : g0Var : g0Var.A4() : g0Var.y4();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new io.reactivex.internal.observers.h());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<List<T>> toList() {
        return toList(16);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<List<T>> toList(int i10) {
        io.reactivex.internal.functions.a.h(i10, "capacityHint");
        return io.reactivex.plugins.a.S(new w1(this, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U extends Collection<? super T>> i0<U> toList(Callable<U> callable) {
        io.reactivex.internal.functions.a.g(callable, "collectionSupplier is null");
        return io.reactivex.plugins.a.S(new w1(this, callable));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K> i0<Map<K, T>> toMap(o<? super T, ? extends K> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "keySelector is null");
        return collect(HashMapSupplier.asCallable(), Functions.F(oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, V>> toMap(o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2) {
        io.reactivex.internal.functions.a.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.a.g(oVar2, "valueSelector is null");
        return collect(HashMapSupplier.asCallable(), Functions.G(oVar, oVar2));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, V>> toMap(o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, Callable<? extends Map<K, V>> callable) {
        io.reactivex.internal.functions.a.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.a.g(oVar2, "valueSelector is null");
        io.reactivex.internal.functions.a.g(callable, "mapSupplier is null");
        return collect(callable, Functions.G(oVar, oVar2));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K> i0<Map<K, Collection<T>>> toMultimap(o<? super T, ? extends K> oVar) {
        return toMultimap(oVar, Functions.k(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, Collection<V>>> toMultimap(o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2) {
        return toMultimap(oVar, oVar2, HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, Collection<V>>> toMultimap(o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(oVar, oVar2, callable, ArrayListSupplier.asFunction());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <K, V> i0<Map<K, Collection<V>>> toMultimap(o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, Callable<? extends Map<K, Collection<V>>> callable, o<? super K, ? extends Collection<? super V>> oVar3) {
        io.reactivex.internal.functions.a.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.a.g(oVar2, "valueSelector is null");
        io.reactivex.internal.functions.a.g(callable, "mapSupplier is null");
        io.reactivex.internal.functions.a.g(oVar3, "collectionFactory is null");
        return collect(callable, Functions.H(oVar, oVar2, oVar3));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<List<T>> toSortedList() {
        return toSortedList(Functions.q());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<List<T>> toSortedList(int i10) {
        return toSortedList(Functions.q(), i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<List<T>> toSortedList(Comparator<? super T> comparator) {
        io.reactivex.internal.functions.a.g(comparator, "comparator is null");
        return toList().s0(Functions.o(comparator));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final i0<List<T>> toSortedList(Comparator<? super T> comparator, int i10) {
        io.reactivex.internal.functions.a.g(comparator, "comparator is null");
        return toList(i10).s0(Functions.o(comparator));
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> unsubscribeOn(h0 h0Var) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableUnsubscribeOn(this, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<z<T>> window(long j10) {
        return window(j10, j10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<z<T>> window(long j10, long j11) {
        return window(j10, j11, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<z<T>> window(long j10, long j11, int i10) {
        io.reactivex.internal.functions.a.i(j10, "count");
        io.reactivex.internal.functions.a.i(j11, ParentalControlsAnalysis.LABEL_SKIP);
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableWindow(this, j10, j11, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<z<T>> window(long j10, long j11, TimeUnit timeUnit) {
        return window(j10, j11, timeUnit, io.reactivex.schedulers.b.a(), bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<z<T>> window(long j10, long j11, TimeUnit timeUnit, h0 h0Var) {
        return window(j10, j11, timeUnit, h0Var, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<z<T>> window(long j10, long j11, TimeUnit timeUnit, h0 h0Var, int i10) {
        io.reactivex.internal.functions.a.i(j10, "timespan");
        long j12 = j11;
        io.reactivex.internal.functions.a.i(j12, "timeskip");
        int i11 = i10;
        io.reactivex.internal.functions.a.h(i11, "bufferSize");
        h0 h0Var2 = h0Var;
        io.reactivex.internal.functions.a.g(h0Var2, "scheduler is null");
        TimeUnit timeUnit2 = timeUnit;
        io.reactivex.internal.functions.a.g(timeUnit2, "unit is null");
        return io.reactivex.plugins.a.R(new y1(this, j10, j12, timeUnit2, h0Var2, Long.MAX_VALUE, i11, false));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<z<T>> window(long j10, TimeUnit timeUnit) {
        return window(j10, timeUnit, io.reactivex.schedulers.b.a(), Long.MAX_VALUE, false);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<z<T>> window(long j10, TimeUnit timeUnit, long j11) {
        return window(j10, timeUnit, io.reactivex.schedulers.b.a(), j11, false);
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<z<T>> window(long j10, TimeUnit timeUnit, long j11, boolean z10) {
        return window(j10, timeUnit, io.reactivex.schedulers.b.a(), j11, z10);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<z<T>> window(long j10, TimeUnit timeUnit, h0 h0Var) {
        return window(j10, timeUnit, h0Var, Long.MAX_VALUE, false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<z<T>> window(long j10, TimeUnit timeUnit, h0 h0Var, long j11) {
        return window(j10, timeUnit, h0Var, j11, false);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<z<T>> window(long j10, TimeUnit timeUnit, h0 h0Var, long j11, boolean z10) {
        return window(j10, timeUnit, h0Var, j11, z10, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<z<T>> window(long j10, TimeUnit timeUnit, h0 h0Var, long j11, boolean z10, int i10) {
        int i11 = i10;
        io.reactivex.internal.functions.a.h(i11, "bufferSize");
        h0 h0Var2 = h0Var;
        io.reactivex.internal.functions.a.g(h0Var2, "scheduler is null");
        TimeUnit timeUnit2 = timeUnit;
        io.reactivex.internal.functions.a.g(timeUnit2, "unit is null");
        long j12 = j11;
        io.reactivex.internal.functions.a.i(j12, "count");
        return io.reactivex.plugins.a.R(new y1(this, j10, j10, timeUnit2, h0Var2, j12, i11, z10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B> z<z<T>> window(e0<B> e0Var) {
        return window(e0Var, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B> z<z<T>> window(e0<B> e0Var, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "boundary is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableWindowBoundary(this, e0Var, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, V> z<z<T>> window(e0<U> e0Var, o<? super U, ? extends e0<V>> oVar) {
        return window(e0Var, oVar, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, V> z<z<T>> window(e0<U> e0Var, o<? super U, ? extends e0<V>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(e0Var, "openingIndicator is null");
        io.reactivex.internal.functions.a.g(oVar, "closingIndicator is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new x1(this, e0Var, oVar, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B> z<z<T>> window(Callable<? extends e0<B>> callable) {
        return window(callable, bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <B> z<z<T>> window(Callable<? extends e0<B>> callable, int i10) {
        io.reactivex.internal.functions.a.g(callable, "boundary is null");
        io.reactivex.internal.functions.a.h(i10, "bufferSize");
        return io.reactivex.plugins.a.R(new ObservableWindowBoundarySupplier(this, callable, i10));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <T1, T2, T3, T4, R> z<R> withLatestFrom(e0<T1> e0Var, e0<T2> e0Var2, e0<T3> e0Var3, e0<T4> e0Var4, j<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> jVar) {
        io.reactivex.internal.functions.a.g(e0Var, "o1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "o2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "o3 is null");
        io.reactivex.internal.functions.a.g(e0Var4, "o4 is null");
        io.reactivex.internal.functions.a.g(jVar, "combiner is null");
        return withLatestFrom((e0<?>[]) new e0[]{e0Var, e0Var2, e0Var3, e0Var4}, Functions.A(jVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <T1, T2, T3, R> z<R> withLatestFrom(e0<T1> e0Var, e0<T2> e0Var2, e0<T3> e0Var3, i<? super T, ? super T1, ? super T2, ? super T3, R> iVar) {
        io.reactivex.internal.functions.a.g(e0Var, "o1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "o2 is null");
        io.reactivex.internal.functions.a.g(e0Var3, "o3 is null");
        io.reactivex.internal.functions.a.g(iVar, "combiner is null");
        return withLatestFrom((e0<?>[]) new e0[]{e0Var, e0Var2, e0Var3}, Functions.z(iVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <T1, T2, R> z<R> withLatestFrom(e0<T1> e0Var, e0<T2> e0Var2, h<? super T, ? super T1, ? super T2, R> hVar) {
        io.reactivex.internal.functions.a.g(e0Var, "o1 is null");
        io.reactivex.internal.functions.a.g(e0Var2, "o2 is null");
        io.reactivex.internal.functions.a.g(hVar, "combiner is null");
        return withLatestFrom((e0<?>[]) new e0[]{e0Var, e0Var2}, Functions.y(hVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> withLatestFrom(e0<? extends U> e0Var, c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        io.reactivex.internal.functions.a.g(cVar, "combiner is null");
        return io.reactivex.plugins.a.R(new ObservableWithLatestFrom(this, cVar, e0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> withLatestFrom(Iterable<? extends e0<?>> iterable, o<? super Object[], R> oVar) {
        io.reactivex.internal.functions.a.g(iterable, "others is null");
        io.reactivex.internal.functions.a.g(oVar, "combiner is null");
        return io.reactivex.plugins.a.R(new ObservableWithLatestFromMany(this, iterable, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> z<R> withLatestFrom(e0<?>[] e0VarArr, o<? super Object[], R> oVar) {
        io.reactivex.internal.functions.a.g(e0VarArr, "others is null");
        io.reactivex.internal.functions.a.g(oVar, "combiner is null");
        return io.reactivex.plugins.a.R(new ObservableWithLatestFromMany(this, e0VarArr, oVar));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> zipWith(e0<? extends U> e0Var, c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.a.g(e0Var, "other is null");
        return zip(this, e0Var, cVar);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> zipWith(e0<? extends U> e0Var, c<? super T, ? super U, ? extends R> cVar, boolean z10) {
        return zip(this, e0Var, cVar, z10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> zipWith(e0<? extends U> e0Var, c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10) {
        return zip(this, e0Var, cVar, z10, i10);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final <U, R> z<R> zipWith(Iterable<U> iterable, c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.a.g(iterable, "other is null");
        io.reactivex.internal.functions.a.g(cVar, "zipper is null");
        return io.reactivex.plugins.a.R(new z1(this, iterable, cVar));
    }
}
