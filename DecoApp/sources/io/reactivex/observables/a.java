package io.reactivex.observables;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservablePublishAlt;
import io.reactivex.internal.operators.observable.ObservableRefCount;
import io.reactivex.internal.operators.observable.d1;
import io.reactivex.internal.operators.observable.i;
import io.reactivex.internal.util.e;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import ol.g;

public abstract class a<T> extends z<T> {
    private a<T> k() {
        return this instanceof d1 ? io.reactivex.plugins.a.U(new ObservablePublishAlt(((d1) this).a())) : this;
    }

    @NonNull
    public z<T> f() {
        return g(1);
    }

    @NonNull
    public z<T> g(int i10) {
        return h(i10, Functions.h());
    }

    @NonNull
    public z<T> h(int i10, @NonNull g<? super b> gVar) {
        if (i10 > 0) {
            return io.reactivex.plugins.a.R(new i(this, i10, gVar));
        }
        j(gVar);
        return io.reactivex.plugins.a.U(this);
    }

    public final b i() {
        e eVar = new e();
        j(eVar);
        return eVar.f90342a;
    }

    public abstract void j(@NonNull g<? super b> gVar);

    @CheckReturnValue
    @NonNull
    @SchedulerSupport("none")
    public z<T> l() {
        return io.reactivex.plugins.a.R(new ObservableRefCount(k()));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final z<T> m(int i10) {
        return o(i10, 0, TimeUnit.NANOSECONDS, io.reactivex.schedulers.b.i());
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> n(int i10, long j10, TimeUnit timeUnit) {
        return o(i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> o(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.h(i10, "subscriberCount");
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.R(new ObservableRefCount(k(), i10, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final z<T> p(long j10, TimeUnit timeUnit) {
        return o(1, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final z<T> q(long j10, TimeUnit timeUnit, h0 h0Var) {
        return o(1, j10, timeUnit, h0Var);
    }
}
