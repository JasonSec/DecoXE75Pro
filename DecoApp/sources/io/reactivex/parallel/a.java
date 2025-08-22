package io.reactivex.parallel;

import com.google.firebase.messaging.Constants;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.h0;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.parallel.ParallelCollect;
import io.reactivex.internal.operators.parallel.ParallelFromPublisher;
import io.reactivex.internal.operators.parallel.ParallelJoin;
import io.reactivex.internal.operators.parallel.ParallelReduce;
import io.reactivex.internal.operators.parallel.ParallelReduceFull;
import io.reactivex.internal.operators.parallel.ParallelRunOn;
import io.reactivex.internal.operators.parallel.ParallelSortedJoin;
import io.reactivex.internal.operators.parallel.d;
import io.reactivex.internal.operators.parallel.e;
import io.reactivex.internal.operators.parallel.f;
import io.reactivex.internal.operators.parallel.g;
import io.reactivex.internal.operators.parallel.h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.ListAddBiConsumer;
import io.reactivex.internal.util.i;
import io.reactivex.j;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import ol.b;
import ol.c;
import ol.q;
import ol.r;
import org.reactivestreams.o;
import org.reactivestreams.p;

public abstract class a<T> {
    @CheckReturnValue
    @NonNull
    public static <T> a<T> A(@NonNull o<? extends T> oVar, int i10, int i11) {
        io.reactivex.internal.functions.a.g(oVar, Constants.ScionAnalytics.PARAM_SOURCE);
        io.reactivex.internal.functions.a.h(i10, "parallelism");
        io.reactivex.internal.functions.a.h(i11, "prefetch");
        return io.reactivex.plugins.a.V(new ParallelFromPublisher(oVar, i10, i11));
    }

    @CheckReturnValue
    @NonNull
    public static <T> a<T> B(@NonNull o<T>... oVarArr) {
        if (oVarArr.length != 0) {
            return io.reactivex.plugins.a.V(new f(oVarArr));
        }
        throw new IllegalArgumentException("Zero publishers not supported");
    }

    @CheckReturnValue
    public static <T> a<T> y(@NonNull o<? extends T> oVar) {
        return A(oVar, Runtime.getRuntime().availableProcessors(), j.Y());
    }

    @CheckReturnValue
    public static <T> a<T> z(@NonNull o<? extends T> oVar, int i10) {
        return A(oVar, i10, j.Y());
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> C(@NonNull ol.o<? super T, ? extends R> oVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper");
        return io.reactivex.plugins.a.V(new g(this, oVar));
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> D(@NonNull ol.o<? super T, ? extends R> oVar, @NonNull ParallelFailureHandling parallelFailureHandling) {
        io.reactivex.internal.functions.a.g(oVar, "mapper");
        io.reactivex.internal.functions.a.g(parallelFailureHandling, "errorHandler is null");
        return io.reactivex.plugins.a.V(new h(this, oVar, parallelFailureHandling));
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> E(@NonNull ol.o<? super T, ? extends R> oVar, @NonNull c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        io.reactivex.internal.functions.a.g(oVar, "mapper");
        io.reactivex.internal.functions.a.g(cVar, "errorHandler is null");
        return io.reactivex.plugins.a.V(new h(this, oVar, cVar));
    }

    public abstract int F();

    @CheckReturnValue
    @NonNull
    public final j<T> G(@NonNull c<T, T, T> cVar) {
        io.reactivex.internal.functions.a.g(cVar, "reducer");
        return io.reactivex.plugins.a.P(new ParallelReduceFull(this, cVar));
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> H(@NonNull Callable<R> callable, @NonNull c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.a.g(callable, "initialSupplier");
        io.reactivex.internal.functions.a.g(cVar, "reducer");
        return io.reactivex.plugins.a.V(new ParallelReduce(this, callable, cVar));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> I(@NonNull h0 h0Var) {
        return J(h0Var, j.Y());
    }

    @CheckReturnValue
    @NonNull
    public final a<T> J(@NonNull h0 h0Var, int i10) {
        io.reactivex.internal.functions.a.g(h0Var, "scheduler");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.V(new ParallelRunOn(this, h0Var, i10));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final j<T> K() {
        return L(j.Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> L(int i10) {
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new ParallelJoin(this, i10, false));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> M() {
        return N(j.Y());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    @SchedulerSupport("none")
    public final j<T> N(int i10) {
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new ParallelJoin(this, i10, true));
    }

    @CheckReturnValue
    @NonNull
    public final j<T> O(@NonNull Comparator<? super T> comparator) {
        return P(comparator, 16);
    }

    @CheckReturnValue
    @NonNull
    public final j<T> P(@NonNull Comparator<? super T> comparator, int i10) {
        io.reactivex.internal.functions.a.g(comparator, "comparator is null");
        io.reactivex.internal.functions.a.h(i10, "capacityHint");
        return io.reactivex.plugins.a.P(new ParallelSortedJoin(H(Functions.f((i10 / F()) + 1), ListAddBiConsumer.instance()).C(new io.reactivex.internal.util.o(comparator)), comparator));
    }

    public abstract void Q(@NonNull p<? super T>[] pVarArr);

    @CheckReturnValue
    @NonNull
    public final <U> U R(@NonNull ol.o<? super a<T>, U> oVar) {
        try {
            return ((ol.o) io.reactivex.internal.functions.a.g(oVar, "converter is null")).apply(this);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            throw ExceptionHelper.f(th2);
        }
    }

    @CheckReturnValue
    @NonNull
    public final j<List<T>> S(@NonNull Comparator<? super T> comparator) {
        return T(comparator, 16);
    }

    @CheckReturnValue
    @NonNull
    public final j<List<T>> T(@NonNull Comparator<? super T> comparator, int i10) {
        io.reactivex.internal.functions.a.g(comparator, "comparator is null");
        io.reactivex.internal.functions.a.h(i10, "capacityHint");
        return io.reactivex.plugins.a.P(H(Functions.f((i10 / F()) + 1), ListAddBiConsumer.instance()).C(new io.reactivex.internal.util.o(comparator)).G(new i(comparator)));
    }

    /* access modifiers changed from: protected */
    public final boolean U(@NonNull p<?>[] pVarArr) {
        int F = F();
        if (pVarArr.length == F) {
            return true;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("parallelism = " + F + ", subscribers = " + pVarArr.length);
        int length = pVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            EmptySubscription.error(illegalArgumentException, pVarArr[i10]);
        }
        return false;
    }

    @CheckReturnValue
    @NonNull
    public final <R> R a(@NonNull b<T, R> bVar) {
        return ((b) io.reactivex.internal.functions.a.g(bVar, "converter is null")).a(this);
    }

    @CheckReturnValue
    @NonNull
    public final <C> a<C> b(@NonNull Callable<? extends C> callable, @NonNull b<? super C, ? super T> bVar) {
        io.reactivex.internal.functions.a.g(callable, "collectionSupplier is null");
        io.reactivex.internal.functions.a.g(bVar, "collector is null");
        return io.reactivex.plugins.a.V(new ParallelCollect(this, callable, bVar));
    }

    @CheckReturnValue
    @NonNull
    public final <U> a<U> c(@NonNull c<T, U> cVar) {
        return io.reactivex.plugins.a.V(((c) io.reactivex.internal.functions.a.g(cVar, "composer is null")).a(this));
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> d(@NonNull ol.o<? super T, ? extends o<? extends R>> oVar) {
        return e(oVar, 2);
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> e(@NonNull ol.o<? super T, ? extends o<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.a(this, oVar, i10, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> f(@NonNull ol.o<? super T, ? extends o<? extends R>> oVar, int i10, boolean z10) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "prefetch");
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.a(this, oVar, i10, z10 ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> g(@NonNull ol.o<? super T, ? extends o<? extends R>> oVar, boolean z10) {
        return f(oVar, 2, z10);
    }

    @CheckReturnValue
    @NonNull
    public final a<T> h(@NonNull ol.g<? super T> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "onAfterNext is null");
        ol.g h10 = Functions.h();
        ol.g h11 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.i(this, h10, gVar, h11, aVar, aVar, Functions.h(), Functions.f87965g, aVar));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> i(@NonNull ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "onAfterTerminate is null");
        ol.g h10 = Functions.h();
        ol.g h11 = Functions.h();
        ol.g h12 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.i(this, h10, h11, h12, aVar2, aVar, Functions.h(), Functions.f87965g, aVar2));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> j(@NonNull ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "onCancel is null");
        ol.g h10 = Functions.h();
        ol.g h11 = Functions.h();
        ol.g h12 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.i(this, h10, h11, h12, aVar2, aVar2, Functions.h(), Functions.f87965g, aVar));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> k(@NonNull ol.a aVar) {
        io.reactivex.internal.functions.a.g(aVar, "onComplete is null");
        ol.g h10 = Functions.h();
        ol.g h11 = Functions.h();
        ol.g h12 = Functions.h();
        ol.a aVar2 = Functions.f87961c;
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.i(this, h10, h11, h12, aVar, aVar2, Functions.h(), Functions.f87965g, aVar2));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> l(@NonNull ol.g<Throwable> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "onError is null");
        ol.g h10 = Functions.h();
        ol.g h11 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.i(this, h10, h11, gVar, aVar, aVar, Functions.h(), Functions.f87965g, aVar));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> m(@NonNull ol.g<? super T> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        ol.g h10 = Functions.h();
        ol.g h11 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.i(this, gVar, h10, h11, aVar, aVar, Functions.h(), Functions.f87965g, aVar));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> n(@NonNull ol.g<? super T> gVar, @NonNull ParallelFailureHandling parallelFailureHandling) {
        io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        io.reactivex.internal.functions.a.g(parallelFailureHandling, "errorHandler is null");
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.b(this, gVar, parallelFailureHandling));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> o(@NonNull ol.g<? super T> gVar, @NonNull c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        io.reactivex.internal.functions.a.g(gVar, "onNext is null");
        io.reactivex.internal.functions.a.g(cVar, "errorHandler is null");
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.b(this, gVar, cVar));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> p(@NonNull q qVar) {
        io.reactivex.internal.functions.a.g(qVar, "onRequest is null");
        ol.g h10 = Functions.h();
        ol.g h11 = Functions.h();
        ol.g h12 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.i(this, h10, h11, h12, aVar, aVar, Functions.h(), qVar, aVar));
    }

    @CheckReturnValue
    @NonNull
    public final a<T> q(@NonNull ol.g<? super org.reactivestreams.q> gVar) {
        io.reactivex.internal.functions.a.g(gVar, "onSubscribe is null");
        ol.g h10 = Functions.h();
        ol.g h11 = Functions.h();
        ol.g h12 = Functions.h();
        ol.a aVar = Functions.f87961c;
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.i(this, h10, h11, h12, aVar, aVar, gVar, Functions.f87965g, aVar));
    }

    @CheckReturnValue
    public final a<T> r(@NonNull r<? super T> rVar) {
        io.reactivex.internal.functions.a.g(rVar, "predicate");
        return io.reactivex.plugins.a.V(new io.reactivex.internal.operators.parallel.c(this, rVar));
    }

    @CheckReturnValue
    public final a<T> s(@NonNull r<? super T> rVar, @NonNull ParallelFailureHandling parallelFailureHandling) {
        io.reactivex.internal.functions.a.g(rVar, "predicate");
        io.reactivex.internal.functions.a.g(parallelFailureHandling, "errorHandler is null");
        return io.reactivex.plugins.a.V(new d(this, rVar, parallelFailureHandling));
    }

    @CheckReturnValue
    public final a<T> t(@NonNull r<? super T> rVar, @NonNull c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        io.reactivex.internal.functions.a.g(rVar, "predicate");
        io.reactivex.internal.functions.a.g(cVar, "errorHandler is null");
        return io.reactivex.plugins.a.V(new d(this, rVar, cVar));
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> u(@NonNull ol.o<? super T, ? extends o<? extends R>> oVar) {
        return x(oVar, false, Integer.MAX_VALUE, j.Y());
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> v(@NonNull ol.o<? super T, ? extends o<? extends R>> oVar, boolean z10) {
        return x(oVar, z10, Integer.MAX_VALUE, j.Y());
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> w(@NonNull ol.o<? super T, ? extends o<? extends R>> oVar, boolean z10, int i10) {
        return x(oVar, z10, i10, j.Y());
    }

    @CheckReturnValue
    @NonNull
    public final <R> a<R> x(@NonNull ol.o<? super T, ? extends o<? extends R>> oVar, boolean z10, int i10, int i11) {
        io.reactivex.internal.functions.a.g(oVar, "mapper is null");
        io.reactivex.internal.functions.a.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.a.h(i11, "prefetch");
        return io.reactivex.plugins.a.V(new e(this, oVar, z10, i10, i11));
    }
}
